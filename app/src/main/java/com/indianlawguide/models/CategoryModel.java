package com.indianlawguide.models;

import android.content.Context;
import com.indianlawguide.utils.LocaleHelper;
import java.io.Serializable;

public class CategoryModel implements Serializable {

    private String name;
    private String nameHi;
    private String iconEmoji;
    private int iconColorRes;
    private int lawCount;

    public CategoryModel(String name, String nameHi, String iconEmoji, int iconColorRes, int lawCount) {
        this.name = name;
        this.nameHi = nameHi;
        this.iconEmoji = iconEmoji;
        this.iconColorRes = iconColorRes;
        this.lawCount = lawCount;
    }

    public CategoryModel(String name, String iconEmoji, int iconColorRes, int lawCount) {
        this(name, name, iconEmoji, iconColorRes, lawCount);
    }

    public String getName() {
        return name;
    }

    public String getName(Context context) {
        if (context != null && LocaleHelper.isHindi(context) && nameHi != null && !nameHi.isEmpty()) {
            return nameHi;
        }
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameHi() {
        return nameHi;
    }

    public void setNameHi(String nameHi) {
        this.nameHi = nameHi;
    }

    public String getIconEmoji() {
        return iconEmoji;
    }

    public void setIconEmoji(String iconEmoji) {
        this.iconEmoji = iconEmoji;
    }

    public int getIconColorRes() {
        return iconColorRes;
    }

    public void setIconColorRes(int iconColorRes) {
        this.iconColorRes = iconColorRes;
    }

    public int getLawCount() {
        return lawCount;
    }

    public void setLawCount(int lawCount) {
        this.lawCount = lawCount;
    }
}
