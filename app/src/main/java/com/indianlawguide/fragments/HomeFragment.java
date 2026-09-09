package com.indianlawguide.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;

import com.indianlawguide.R;
import com.indianlawguide.adapters.CategoryAdapter;
import com.indianlawguide.constants.AppConstants;
import com.indianlawguide.database.entities.LawEntity;
import com.indianlawguide.databinding.FragmentHomeBinding;
import com.indianlawguide.models.CategoryModel;
import com.indianlawguide.viewmodel.HomeViewModel;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel viewModel;
    private CategoryAdapter categoryAdapter;
    private LawEntity currentDailyLaw;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        setupRecyclerView();
        setupObservers();
        setupClickListeners();
    }

    private void setupRecyclerView() {
        categoryAdapter = new CategoryAdapter(this::onCategoryClicked);
        int spanCount = getResources().getConfiguration().screenWidthDp >= 600 ? 3 : 2;
        binding.rvCategories.setLayoutManager(new GridLayoutManager(requireContext(), spanCount));
        binding.rvCategories.setAdapter(categoryAdapter);
    }

    private void setupObservers() {
        viewModel.getRandomDailyLaw().observe(getViewLifecycleOwner(), law -> {
            if (law != null) {
                currentDailyLaw = law;
                binding.tvDailyLawTitle.setText(law.getTitle());
                binding.tvDailyLawSummary.setText(law.getSummary());
                binding.tvDailyLawCategory.setText(law.getCategory());
            }
        });

        viewModel.getCategories().observe(getViewLifecycleOwner(), categories -> {
            if (categories != null) {
                categoryAdapter.setCategories(categories);
            }
        });
    }

    private void setupClickListeners() {
        // Search bar & Voice trigger
        binding.searchBarTrigger.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_home_to_search);
        });

        binding.btnVoiceSearchTrigger.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putBoolean("startVoice", true);
            Navigation.findNavController(v).navigate(R.id.action_home_to_search, args);
        });

        // 1-Tap Language Toggle (English <-> Hindi)
        boolean isHindi = com.indianlawguide.utils.LocaleHelper.isHindi(requireContext());
        binding.btnToggleLanguage.setText(isHindi ? "English" : "हिन्दी");
        binding.btnToggleLanguage.setOnClickListener(v -> {
            String targetLang = com.indianlawguide.utils.LocaleHelper.isHindi(requireContext()) ? "en" : "hi";
            com.indianlawguide.utils.LocaleHelper.setLocale(requireActivity(), targetLang);
        });

        // 112 Quick Helpline
        binding.btnQuickEmergency.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:112"));
            startActivity(intent);
        });

        // Daily Law Card
        binding.cardDailyLaw.setOnClickListener(v -> {
            if (currentDailyLaw != null) {
                Bundle args = new Bundle();
                args.putLong(AppConstants.ARG_LAW_ID, currentDailyLaw.getId());
                Navigation.findNavController(v).navigate(R.id.action_home_to_detail, args);
            }
        });

        // 3-Dots Overflow Menu (Theme & About)
        binding.btnHomeMore.setOnClickListener(v -> {
            androidx.appcompat.widget.PopupMenu popup = new androidx.appcompat.widget.PopupMenu(requireContext(), binding.btnHomeMore);
            popup.getMenuInflater().inflate(R.menu.menu_home_overflow, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.action_toggle_theme) {
                    com.indianlawguide.utils.DataStoreManager prefs = com.indianlawguide.utils.DataStoreManager.getInstance(requireContext());
                    String current = prefs.getAppTheme();
                    String newTheme = "dark".equalsIgnoreCase(current) ? "light" : "dark";
                    prefs.setAppTheme(newTheme);
                    com.indianlawguide.theme.ThemeHelper.applyTheme(newTheme);
                    return true;
                } else if (itemId == R.id.action_about) {
                    Navigation.findNavController(v).navigate(R.id.nav_about);
                    return true;
                }
                return false;
            });
            popup.show();
        });

        // Quick Tool Buttons
        binding.btnQuickQuiz.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_home_to_quiz);
        });

        binding.btnQuickTranslator.setOnClickListener(v -> showTranslatorDialog());

        binding.btnQuickFaq.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_home_to_faq);
        });

        binding.btnQuickHistory.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_home_to_history);
        });
    }

    private void showTranslatorDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(requireContext());
        builder.setTitle("Legal Translator (English ⇄ हिन्दी)");

        android.widget.LinearLayout layout = new android.widget.LinearLayout(requireContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 20);

        android.widget.EditText input = new android.widget.EditText(requireContext());
        input.setHint("Enter legal term (e.g. FIR, Bail, Habeas Corpus, जमानत)");
        layout.addView(input);

        android.widget.TextView tvResult = new android.widget.TextView(requireContext());
        tvResult.setPadding(0, 30, 0, 10);
        tvResult.setTextSize(14f);
        tvResult.setText("Type a legal term or phrase above and tap Translate.");
        layout.addView(tvResult);

        builder.setView(layout);

        builder.setPositiveButton("Translate", null);
        builder.setNegativeButton("Close", (dialog, which) -> dialog.dismiss());

        android.app.AlertDialog dialog = builder.create();
        dialog.show();

        // Prevent auto-dismiss on Translate click so user can query multiple terms
        dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String query = input.getText().toString().trim();
            if (query.isEmpty()) {
                input.setError("Please enter a term to translate");
                return;
            }
            com.indianlawguide.utils.LegalTranslatorHelper.TranslationResult result =
                com.indianlawguide.utils.LegalTranslatorHelper.translate(query);

            String formatted = "• Translated:\n" + result.translated + "\n\n• Context: " + result.legalContext;
            tvResult.setText(formatted);
        });
    }

    private void onCategoryClicked(CategoryModel category) {
        Bundle args = new Bundle();
        args.putString(AppConstants.ARG_CATEGORY_NAME, category.getName());
        Navigation.findNavController(binding.getRoot()).navigate(R.id.action_home_to_category, args);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
