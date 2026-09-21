package com.indianlawguide.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.chip.Chip;
import com.indianlawguide.R;
import com.indianlawguide.adapters.LawCardAdapter;
import com.indianlawguide.adapters.OnlineSearchAdapter;
import com.indianlawguide.adapters.SupremeCourtCardAdapter;
import com.indianlawguide.constants.AppConstants;
import com.indianlawguide.database.entities.LawEntity;
import com.indianlawguide.databinding.FragmentSearchBinding;
import com.indianlawguide.utils.LocaleHelper;
import com.indianlawguide.utils.OnlineLegalSearchHelper;
import com.indianlawguide.utils.OpenNyAiSearchHelper;
import com.indianlawguide.utils.SupremeCourtApiService;
import com.indianlawguide.viewmodel.SearchViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;
    private SearchViewModel viewModel;
    private LawCardAdapter offlineAdapter;
    private SupremeCourtCardAdapter sciAdapter;
    private OnlineSearchAdapter onlineAdapter;

    private final ActivityResultLauncher<Intent> voiceLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                ArrayList<String> matches = result.getData().getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                if (matches != null && !matches.isEmpty()) {
                    String spokenText = matches.get(0);
                    binding.etSearchInput.setText(spokenText);
                    binding.etSearchInput.setSelection(spokenText.length());
                }
            }
        }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);

        setupTopBarLanguageSwitcher();
        setupRecyclerViews();
        setupSearchInput();
        setupRecentSearches();
        setupObservers();

        if (getArguments() != null && getArguments().getBoolean("startVoice", false)) {
            startVoiceRecognition();
        }
    }

    private void setupTopBarLanguageSwitcher() {
        boolean isHindi = LocaleHelper.isHindi(requireContext());
        binding.btnToggleSearchLanguage.setText(isHindi ? "🇬🇧 English" : "🇮🇳 हिन्दी");
        binding.btnToggleSearchLanguage.setOnClickListener(v -> {
            String targetLang = LocaleHelper.isHindi(requireContext()) ? "en" : "hi";
            LocaleHelper.setLocale(requireActivity(), targetLang);
        });
    }

    private void setupRecyclerViews() {
        // 1. Offline Verified Recycler
        offlineAdapter = new LawCardAdapter(this::onLawClicked);
        binding.rvOfflineResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvOfflineResults.setAdapter(offlineAdapter);

        // 2. Supreme Court of India API Recycler
        sciAdapter = new SupremeCourtCardAdapter();
        binding.rvSupremeCourtResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvSupremeCourtResults.setAdapter(sciAdapter);

        // 3. Online Web Search Recycler
        onlineAdapter = new OnlineSearchAdapter();
        binding.rvOnlineResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvOnlineResults.setAdapter(onlineAdapter);
    }

    private void setupSearchInput() {
        binding.etSearchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim();
                binding.btnClearSearch.setVisibility(query.isEmpty() ? View.GONE : View.VISIBLE);
                offlineAdapter.setHighlightQuery(query);
                viewModel.setQuery(query);

                if (query.isEmpty()) {
                    hideAllResults();
                    loadRecentSearches();
                } else {
                    binding.layoutRecentSearches.setVisibility(View.GONE);
                    executeAiAndOnlineSearch(query);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.btnClearSearch.setOnClickListener(v -> binding.etSearchInput.setText(""));
        binding.btnVoiceSearch.setOnClickListener(v -> startVoiceRecognition());
    }

    private void hideAllResults() {
        binding.cardAiResponse.setVisibility(View.GONE);
        binding.layoutSupremeCourtSection.setVisibility(View.GONE);
        binding.layoutOfflineSection.setVisibility(View.GONE);
        binding.layoutOnlineSection.setVisibility(View.GONE);
        binding.layoutEmptyResults.setVisibility(View.GONE);
    }

    private void executeAiAndOnlineSearch(String query) {
        boolean isHindi = LocaleHelper.isHindi(requireContext());

        // 1. OpenNyAI Free & Token-Free Legal Analysis Engine
        OpenNyAiSearchHelper.searchAndAnalyze(requireContext(), query, new OpenNyAiSearchHelper.OpenNyAiCallback() {
            @Override
            public void onResult(OpenNyAiSearchHelper.OpenNyAiResult result) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (binding != null && !binding.etSearchInput.getText().toString().trim().isEmpty()) {
                            binding.cardAiResponse.setVisibility(View.VISIBLE);
                            binding.tvOpenNyAiBadge.setText(isHindi ? "⚡ OpenNyAI विधिक विश्लेषण" : "⚡ OpenNyAI Free Legal Engine");
                            binding.tvOpenNyAiTag.setText(isHindi ? "टोकन-मुक्त एआई" : "Token-Free AI Analysis");
                            binding.tvAiVerdict.setText(result.getCitizenRight());
                            binding.tvAiSection.setText((isHindi ? "• लागू अधिनियम व धारा: " : "• Statutory Basis: ") + result.getStatutoryBasis());
                            binding.tvAiPrecedent.setText((isHindi ? "• न्यायिक नज़ीर: " : "• Judicial Ratio: ") + result.getJudicialRatio());
                            binding.tvAiAdvice.setText(result.getActionableAdvice());
                            binding.tvAiPenalty.setText(result.getPenaltyOrHelpline());
                        }
                    });
                }
            }

            @Override
            public void onError(String message) {
                // Ignore gracefully
            }
        });

        // 2. Supreme Court of India Free API Rules & Orders Fetcher
        SupremeCourtApiService.fetchSupremeCourtRules(requireContext(), query, new SupremeCourtApiService.SupremeCourtCallback() {
            @Override
            public void onSuccess(List<SupremeCourtApiService.SupremeCourtItem> items) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (binding != null && !binding.etSearchInput.getText().toString().trim().isEmpty()) {
                            binding.layoutSupremeCourtSection.setVisibility(View.VISIBLE);
                            binding.tvSciStatusBadge.setText(isHindi ? "सुप्रीम कोर्ट नियम (" + items.size() + ")" : "SCI Free API (" + items.size() + ")");
                            binding.tvSciSectionTitle.setText(isHindi ? "🏛️ सर्वोच्च न्यायालय नियम व नज़ीर" : "🏛️ Supreme Court Rules & Precedents");
                            sciAdapter.setItems(items);
                        }
                    });
                }
            }

            @Override
            public void onOfflineFallback(List<SupremeCourtApiService.SupremeCourtItem> cachedItems) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (binding != null && !binding.etSearchInput.getText().toString().trim().isEmpty()) {
                            binding.layoutSupremeCourtSection.setVisibility(View.VISIBLE);
                            binding.tvSciStatusBadge.setText(isHindi ? "सुप्रीम कोर्ट ऑफ़लाइन नियम (" + cachedItems.size() + ")" : "SCI Curated Rules (" + cachedItems.size() + ")");
                            binding.tvSciSectionTitle.setText(isHindi ? "🏛️ सर्वोच्च न्यायालय नियम व नज़ीर" : "🏛️ Supreme Court Rules & Precedents");
                            sciAdapter.setItems(cachedItems);
                        }
                    });
                }
            }

            @Override
            public void onError(String error) {}
        });

        // 3. Online Live Search (IndiaCode / Gazette backup)
        OnlineLegalSearchHelper.searchOnline(requireContext(), query, new OnlineLegalSearchHelper.SearchCallback() {
            @Override
            public void onOnlineResults(List<OnlineLegalSearchHelper.OnlineLegalItem> results) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (binding != null && !binding.etSearchInput.getText().toString().trim().isEmpty()) {
                            binding.layoutOnlineSection.setVisibility(View.VISIBLE);
                            binding.tvOnlineStatusBadge.setText(isHindi ? "लाइव वेब (" + results.size() + ")" : "Live Web (" + results.size() + ")");
                            onlineAdapter.setItems(results);
                        }
                    });
                }
            }

            @Override
            public void onOfflineMode() {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        if (binding != null && !binding.etSearchInput.getText().toString().trim().isEmpty()) {
                            binding.layoutOnlineSection.setVisibility(View.VISIBLE);
                            binding.tvOnlineStatusBadge.setText(isHindi ? "ऑफ़लाइन मोड" : "Offline Mode");
                            List<OnlineLegalSearchHelper.OnlineLegalItem> offlineNotice = new ArrayList<>();
                            offlineNotice.add(new OnlineLegalSearchHelper.OnlineLegalItem(
                                isHindi ? "ऑफ़लाइन खोज सक्रिय" : "Offline Search Active",
                                isHindi ? "डिवाइस ऑफ़लाइन है। सभी मुख्य भारतीय कानून, धाराएं और नागरिक अधिकार स्थानीय डेटाबेस से पूरी तरह खोजने योग्य हैं।"
                                        : "Device is currently offline. All primary Indian laws, sections, and citizen rights are fully searchable from the local database.",
                                ""
                            ));
                            onlineAdapter.setItems(offlineNotice);
                        }
                    });
                }
            }

            @Override
            public void onError(String message) {}
        });
    }

    private void setupRecentSearches() {
        binding.btnClearRecent.setOnClickListener(v -> {
            viewModel.clearRecentSearches();
            loadRecentSearches();
        });
        loadRecentSearches();
    }

    private void loadRecentSearches() {
        binding.chipGroupRecent.removeAllViews();
        String recentStr = viewModel.getRecentSearches();
        if (recentStr.isEmpty()) {
            binding.layoutRecentSearches.setVisibility(View.GONE);
            return;
        }

        String[] queries = recentStr.split(",");
        boolean hasItems = false;
        for (String q : queries) {
            String trimmed = q.trim();
            if (!trimmed.isEmpty()) {
                hasItems = true;
                Chip chip = new Chip(requireContext());
                chip.setText(trimmed);
                chip.setCheckable(false);
                chip.setClickable(true);
                chip.setOnClickListener(v -> {
                    binding.etSearchInput.setText(trimmed);
                    binding.etSearchInput.setSelection(trimmed.length());
                });
                binding.chipGroupRecent.addView(chip);
            }
        }
        binding.layoutRecentSearches.setVisibility(hasItems ? View.VISIBLE : View.GONE);
    }

    private void setupObservers() {
        boolean isHindi = LocaleHelper.isHindi(requireContext());

        viewModel.getSearchResults().observe(getViewLifecycleOwner(), results -> {
            String query = binding.etSearchInput.getText().toString().trim();
            if (query.isEmpty()) {
                offlineAdapter.setLaws(new ArrayList<>());
                binding.layoutOfflineSection.setVisibility(View.GONE);
            } else if (results != null && !results.isEmpty()) {
                offlineAdapter.setLaws(results);
                binding.layoutOfflineSection.setVisibility(View.VISIBLE);
                String foundSuffix = isHindi ? " मिले" : " Found";
                binding.tvOfflineCountBadge.setText(results.size() + foundSuffix);
                binding.layoutEmptyResults.setVisibility(View.GONE);
                viewModel.saveRecentSearch(query);
            } else {
                offlineAdapter.setLaws(new ArrayList<>());
                binding.layoutOfflineSection.setVisibility(View.GONE);
            }
        });
    }

    private void startVoiceRecognition() {
        try {
            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, getString(R.string.voice_search_prompt));
            voiceLauncher.launch(intent);
        } catch (Exception ignored) {}
    }

    private void onLawClicked(LawEntity law) {
        Bundle args = new Bundle();
        args.putLong(AppConstants.ARG_LAW_ID, law.getId());
        Navigation.findNavController(binding.getRoot()).navigate(R.id.action_search_to_detail, args);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
