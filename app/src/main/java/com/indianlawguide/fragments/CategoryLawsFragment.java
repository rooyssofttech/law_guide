package com.indianlawguide.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.indianlawguide.R;
import com.indianlawguide.adapters.LawCardAdapter;
import com.indianlawguide.constants.AppConstants;
import com.indianlawguide.database.entities.LawEntity;
import com.indianlawguide.databinding.FragmentCategoryLawsBinding;
import com.indianlawguide.repository.LawRepository;
import com.indianlawguide.utils.LocaleHelper;

import java.util.HashMap;
import java.util.Map;

public class CategoryLawsFragment extends Fragment {

    private FragmentCategoryLawsBinding binding;
    private LawCardAdapter adapter;
    private String categoryName = "";

    private static final Map<String, String> CATEGORY_HI_MAP = new HashMap<>();
    static {
        CATEGORY_HI_MAP.put("Police Rights", "पुलिस अधिकार");
        CATEGORY_HI_MAP.put("Traffic Laws", "यातायात कानून");
        CATEGORY_HI_MAP.put("Supreme Court Rules", "सर्वोच्च न्यायालय नियम व प्रक्रिया");
        CATEGORY_HI_MAP.put("Women Rights", "महिला अधिकार");
        CATEGORY_HI_MAP.put("Child Rights", "बाल अधिकार");
        CATEGORY_HI_MAP.put("Property Laws", "संपत्ति कानून");
        CATEGORY_HI_MAP.put("Tenant Rights", "किरायेदार अधिकार");
        CATEGORY_HI_MAP.put("Employment Laws", "रोजगार व श्रम कानून");
        CATEGORY_HI_MAP.put("Consumer Rights", "उपभोक्ता अधिकार");
        CATEGORY_HI_MAP.put("Cyber Crime", "साइबर अपराध व डेटा");
        CATEGORY_HI_MAP.put("Medical Rights", "चिकित्सा अधिकार");
        CATEGORY_HI_MAP.put("Banking Rights", "बैंकिंग अधिकार");
        CATEGORY_HI_MAP.put("Constitution", "भारतीय संविधान");
        CATEGORY_HI_MAP.put("Bar Council & AIBE", "बार काउंसिल व वकालत");
        CATEGORY_HI_MAP.put("Bharatiya Nyaya Sanhita", "भारतीय न्याय संहिता (BNS)");
        CATEGORY_HI_MAP.put("Bharatiya Nagarik Suraksha Sanhita", "भारतीय नागरिक सुरक्षा संहिता (BNSS)");
        CATEGORY_HI_MAP.put("Bharatiya Sakshya Adhiniyam", "भारतीय साक्ष्य अधिनियम (BSA)");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCategoryLawsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            categoryName = getArguments().getString(AppConstants.ARG_CATEGORY_NAME, "Category Laws");
        }

        boolean isHindi = LocaleHelper.isHindi(requireContext());
        String displayCategory = isHindi && CATEGORY_HI_MAP.containsKey(categoryName)
                ? CATEGORY_HI_MAP.get(categoryName)
                : categoryName;

        binding.toolbarCategory.setTitle(displayCategory);
        binding.toolbarCategory.setNavigationOnClickListener(v -> Navigation.findNavController(v).navigateUp());

        adapter = new LawCardAdapter(this::onLawClicked);
        binding.rvCategoryLaws.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvCategoryLaws.setAdapter(adapter);

        LawRepository repository = new LawRepository(requireActivity().getApplication());
        repository.getLawsByCategory(categoryName).observe(getViewLifecycleOwner(), laws -> {
            if (laws != null && !laws.isEmpty()) {
                adapter.setLaws(laws);
                binding.tvEmptyState.setVisibility(View.GONE);
                binding.rvCategoryLaws.setVisibility(View.VISIBLE);

                String countText = isHindi
                        ? laws.size() + " कानूनी नियम व धाराएं उपलब्ध"
                        : laws.size() + " Verified Legal Provisions";
                binding.toolbarCategory.setSubtitle(countText);
            } else {
                binding.tvEmptyState.setVisibility(View.VISIBLE);
                binding.rvCategoryLaws.setVisibility(View.GONE);
                binding.toolbarCategory.setSubtitle(isHindi ? "0 कानूनी प्रावधान" : "0 Provisions Available");
            }
        });
    }

    private void onLawClicked(LawEntity law) {
        Bundle args = new Bundle();
        args.putLong(AppConstants.ARG_LAW_ID, law.getId());
        Navigation.findNavController(binding.getRoot()).navigate(R.id.action_category_to_detail, args);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
