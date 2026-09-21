package com.indianlawguide.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import com.indianlawguide.R;
import com.indianlawguide.database.entities.LawEntity;
import com.indianlawguide.models.CategoryModel;
import com.indianlawguide.repository.LawRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HomeViewModel extends AndroidViewModel {

    private final LawRepository lawRepository;
    private final LiveData<LawEntity> randomDailyLaw;
    private final MediatorLiveData<List<CategoryModel>> categoriesLiveData = new MediatorLiveData<>();
    private final MutableLiveData<Integer> totalLawsCount = new MutableLiveData<>(0);

    public HomeViewModel(@NonNull Application application) {
        super(application);
        lawRepository = new LawRepository(application);
        randomDailyLaw = lawRepository.getRandomLawLive();

        // Initial default structure with baseline counts
        categoriesLiveData.setValue(buildDefaultCategories(new HashMap<>()));

        // Observe live laws to dynamically calculate exact real-time topic counts
        categoriesLiveData.addSource(lawRepository.getAllLaws(), laws -> {
            Map<String, Integer> countMap = new HashMap<>();
            if (laws != null && !laws.isEmpty()) {
                totalLawsCount.setValue(laws.size());
                for (LawEntity law : laws) {
                    if (law.getCategory() != null) {
                        countMap.put(law.getCategory(), countMap.getOrDefault(law.getCategory(), 0) + 1);
                    }
                }
            }
            categoriesLiveData.setValue(buildDefaultCategories(countMap));
        });
    }

    public LiveData<LawEntity> getRandomDailyLaw() {
        return randomDailyLaw;
    }

    public LiveData<List<CategoryModel>> getCategories() {
        return categoriesLiveData;
    }

    public LiveData<Integer> getTotalLawsCount() {
        return totalLawsCount;
    }

    private List<CategoryModel> buildDefaultCategories(Map<String, Integer> countMap) {
        List<CategoryModel> list = new ArrayList<>();
        Set<String> addedCategories = new HashSet<>();

        // Helper to add standard categories
        addCategory(list, addedCategories, "Supreme Court Rules", "सर्वोच्च न्यायालय नियम व प्रक्रिया", "⚖", R.color.cat_bns, countMap);
        addCategory(list, addedCategories, "Constitution", "भारतीय संविधान", "📜", R.color.cat_constitution, countMap);
        addCategory(list, addedCategories, "Bharatiya Nyaya Sanhita", "भारतीय न्याय संहिता (BNS)", "⚖", R.color.cat_bns, countMap);
        addCategory(list, addedCategories, "Bharatiya Nagarik Suraksha Sanhita", "भारतीय नागरिक सुरक्षा संहिता (BNSS)", "📄", R.color.cat_bnss, countMap);
        addCategory(list, addedCategories, "Bharatiya Sakshya Adhiniyam", "भारतीय साक्ष्य अधिनियम (BSA)", "📖", R.color.cat_bsa, countMap);
        addCategory(list, addedCategories, "Police Rights", "पुलिस अधिकार", "👮", R.color.cat_police, countMap);
        addCategory(list, addedCategories, "Traffic Laws", "यातायात कानून", "🚗", R.color.cat_traffic, countMap);
        addCategory(list, addedCategories, "Women Rights", "महिला अधिकार", "👩", R.color.cat_women, countMap);
        addCategory(list, addedCategories, "Child Rights", "बाल अधिकार", "👶", R.color.cat_child, countMap);
        addCategory(list, addedCategories, "Property Laws", "संपत्ति कानून", "🏠", R.color.cat_property, countMap);
        addCategory(list, addedCategories, "Tenant Rights", "किरायेदार अधिकार", "🏢", R.color.cat_tenant, countMap);
        addCategory(list, addedCategories, "Employment Laws", "रोजगार व श्रम कानून", "💼", R.color.cat_employment, countMap);
        addCategory(list, addedCategories, "Consumer Rights", "उपभोक्ता अधिकार", "🛒", R.color.cat_consumer, countMap);
        addCategory(list, addedCategories, "Cyber Crime", "साइबर अपराध व डेटा", "💳", R.color.cat_cyber, countMap);
        addCategory(list, addedCategories, "Medical Rights", "चिकित्सा अधिकार", "🏥", R.color.cat_medical, countMap);
        addCategory(list, addedCategories, "Banking Rights", "बैंकिंग अधिकार", "🏦", R.color.cat_banking, countMap);
        addCategory(list, addedCategories, "Bar Council & AIBE", "बार काउंसिल व वकालत", "🎓", R.color.cat_property, countMap);

        // Dynamically append any other category in the database not yet listed
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            if (!addedCategories.contains(entry.getKey())) {
                list.add(new CategoryModel(entry.getKey(), entry.getKey(), "⚖", R.color.cat_bns, entry.getValue()));
                addedCategories.add(entry.getKey());
            }
        }

        return list;
    }

    private void addCategory(List<CategoryModel> list, Set<String> set, String enName, String hiName,
                             String emoji, int colorRes, Map<String, Integer> countMap) {
        int count = countMap.getOrDefault(enName, 0);
        list.add(new CategoryModel(enName, hiName, emoji, colorRes, count));
        set.add(enName);
    }
}
