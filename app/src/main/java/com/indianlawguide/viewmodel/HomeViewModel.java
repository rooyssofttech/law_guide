package com.indianlawguide.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import com.indianlawguide.R;
import com.indianlawguide.database.entities.LawEntity;
import com.indianlawguide.models.CategoryModel;
import com.indianlawguide.repository.LawRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeViewModel extends AndroidViewModel {

    private final LawRepository lawRepository;
    private final LiveData<LawEntity> randomDailyLaw;
    private final MediatorLiveData<List<CategoryModel>> categoriesLiveData = new MediatorLiveData<>();

    public HomeViewModel(@NonNull Application application) {
        super(application);
        lawRepository = new LawRepository(application);
        randomDailyLaw = lawRepository.getRandomLawLive();

        // Initial default structure
        categoriesLiveData.setValue(buildDefaultCategories(new HashMap<>()));

        // Observe live laws to dynamically update topic counts
        categoriesLiveData.addSource(lawRepository.getAllLaws(), laws -> {
            Map<String, Integer> countMap = new HashMap<>();
            if (laws != null) {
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

    private List<CategoryModel> buildDefaultCategories(Map<String, Integer> countMap) {
        List<CategoryModel> list = new ArrayList<>();
        list.add(new CategoryModel("Police Rights", "👮", R.color.cat_police, countMap.getOrDefault("Police Rights", 0)));
        list.add(new CategoryModel("Traffic Laws", "🚗", R.color.cat_traffic, countMap.getOrDefault("Traffic Laws", 0)));
        list.add(new CategoryModel("Women Rights", "👩", R.color.cat_women, countMap.getOrDefault("Women Rights", 0)));
        list.add(new CategoryModel("Child Rights", "👶", R.color.cat_child, countMap.getOrDefault("Child Rights", 0)));
        list.add(new CategoryModel("Property Laws", "🏠", R.color.cat_property, countMap.getOrDefault("Property Laws", 0)));
        list.add(new CategoryModel("Tenant Rights", "🏢", R.color.cat_tenant, countMap.getOrDefault("Tenant Rights", 0)));
        list.add(new CategoryModel("Employment Laws", "💼", R.color.cat_employment, countMap.getOrDefault("Employment Laws", 0)));
        list.add(new CategoryModel("Consumer Rights", "🛒", R.color.cat_consumer, countMap.getOrDefault("Consumer Rights", 0)));
        list.add(new CategoryModel("Cyber Crime", "💳", R.color.cat_cyber, countMap.getOrDefault("Cyber Crime", 0)));
        list.add(new CategoryModel("Medical Rights", "🏥", R.color.cat_medical, countMap.getOrDefault("Medical Rights", 0)));
        list.add(new CategoryModel("Banking Rights", "🏦", R.color.cat_banking, countMap.getOrDefault("Banking Rights", 0)));
        list.add(new CategoryModel("Constitution", "📜", R.color.cat_constitution, countMap.getOrDefault("Constitution", 0)));
        list.add(new CategoryModel("Bar Council & AIBE", "🎓", R.color.cat_property, countMap.getOrDefault("Bar Council & AIBE", 0)));
        list.add(new CategoryModel("Bharatiya Nyaya Sanhita", "⚖", R.color.cat_bns, countMap.getOrDefault("Bharatiya Nyaya Sanhita", 0)));
        list.add(new CategoryModel("Bharatiya Nagarik Suraksha Sanhita", "📄", R.color.cat_bnss, countMap.getOrDefault("Bharatiya Nagarik Suraksha Sanhita", 0)));
        list.add(new CategoryModel("Bharatiya Sakshya Adhiniyam", "📖", R.color.cat_bsa, countMap.getOrDefault("Bharatiya Sakshya Adhiniyam", 0)));
        return list;
    }
}
