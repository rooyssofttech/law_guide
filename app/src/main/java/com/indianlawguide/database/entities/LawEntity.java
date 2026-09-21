package com.indianlawguide.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "laws")
public class LawEntity implements Serializable {

    @PrimaryKey
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "category")
    private String category;

    @ColumnInfo(name = "summary")
    private String summary;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "rights")
    private String rights;

    @ColumnInfo(name = "dos")
    private String dos;

    @ColumnInfo(name = "donts")
    private String donts;

    @ColumnInfo(name = "law_name")
    private String lawName;

    @ColumnInfo(name = "section")
    private String section;

    @ColumnInfo(name = "punishment")
    private String punishment;

    @ColumnInfo(name = "helpline")
    private String helpline;

    @ColumnInfo(name = "emergency_number")
    private String emergencyNumber;

    @ColumnInfo(name = "keywords")
    private String keywords;

    @ColumnInfo(name = "related_topics")
    private String relatedTopics;

    @ColumnInfo(name = "last_updated")
    private String lastUpdated;

    // Bilingual Hindi Support
    @com.google.gson.annotations.SerializedName("title_hi")
    @ColumnInfo(name = "title_hi")
    private String titleHi;

    @com.google.gson.annotations.SerializedName("category_hi")
    @ColumnInfo(name = "category_hi")
    private String categoryHi;

    @com.google.gson.annotations.SerializedName("summary_hi")
    @ColumnInfo(name = "summary_hi")
    private String summaryHi;

    @com.google.gson.annotations.SerializedName("description_hi")
    @ColumnInfo(name = "description_hi")
    private String descriptionHi;

    @com.google.gson.annotations.SerializedName("rights_hi")
    @ColumnInfo(name = "rights_hi")
    private String rightsHi;

    @com.google.gson.annotations.SerializedName("dos_hi")
    @ColumnInfo(name = "dos_hi")
    private String dosHi;

    @com.google.gson.annotations.SerializedName("donts_hi")
    @ColumnInfo(name = "donts_hi")
    private String dontsHi;

    @com.google.gson.annotations.SerializedName("law_name_hi")
    @ColumnInfo(name = "law_name_hi")
    private String lawNameHi;

    @com.google.gson.annotations.SerializedName("punishment_hi")
    @ColumnInfo(name = "punishment_hi")
    private String punishmentHi;

    public LawEntity() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRights() {
        return rights;
    }

    public void setRights(String rights) {
        this.rights = rights;
    }

    public String getDos() {
        return dos;
    }

    public void setDos(String dos) {
        this.dos = dos;
    }

    public String getDonts() {
        return donts;
    }

    public void setDonts(String donts) {
        this.donts = donts;
    }

    public String getLawName() {
        return lawName;
    }

    public void setLawName(String lawName) {
        this.lawName = lawName;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getPunishment() {
        return punishment;
    }

    public void setPunishment(String punishment) {
        this.punishment = punishment;
    }

    public String getHelpline() {
        return helpline;
    }

    public void setHelpline(String helpline) {
        this.helpline = helpline;
    }

    public String getEmergencyNumber() {
        return emergencyNumber;
    }

    public void setEmergencyNumber(String emergencyNumber) {
        this.emergencyNumber = emergencyNumber;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getRelatedTopics() {
        return relatedTopics;
    }

    public void setRelatedTopics(String relatedTopics) {
        this.relatedTopics = relatedTopics;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    // Bilingual Hindi Getters & Setters
    public String getTitleHi() {
        return titleHi;
    }

    public void setTitleHi(String titleHi) {
        this.titleHi = titleHi;
    }

    public String getCategoryHi() {
        return categoryHi;
    }

    public void setCategoryHi(String categoryHi) {
        this.categoryHi = categoryHi;
    }

    public String getSummaryHi() {
        return summaryHi;
    }

    public void setSummaryHi(String summaryHi) {
        this.summaryHi = summaryHi;
    }

    public String getDescriptionHi() {
        return descriptionHi;
    }

    public void setDescriptionHi(String descriptionHi) {
        this.descriptionHi = descriptionHi;
    }

    public String getRightsHi() {
        return rightsHi;
    }

    public void setRightsHi(String rightsHi) {
        this.rightsHi = rightsHi;
    }

    public String getDosHi() {
        return dosHi;
    }

    public void setDosHi(String dosHi) {
        this.dosHi = dosHi;
    }

    public String getDontsHi() {
        return dontsHi;
    }

    public void setDontsHi(String dontsHi) {
        this.dontsHi = dontsHi;
    }

    public String getLawNameHi() {
        return lawNameHi;
    }

    public void setLawNameHi(String lawNameHi) {
        this.lawNameHi = lawNameHi;
    }

    public String getPunishmentHi() {
        return punishmentHi;
    }

    public void setPunishmentHi(String punishmentHi) {
        this.punishmentHi = punishmentHi;
    }

    // Context-Aware Bilingual Methods (Auto-selects Hindi if app language is Hindi)
    public String getTitle(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && titleHi != null && !titleHi.trim().isEmpty()) {
            return titleHi;
        }
        return title != null ? title : "";
    }

    public String getCategory(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && categoryHi != null && !categoryHi.trim().isEmpty()) {
            return categoryHi;
        }
        return category != null ? category : "";
    }

    public String getSummary(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && summaryHi != null && !summaryHi.trim().isEmpty()) {
            return summaryHi;
        }
        return summary != null ? summary : "";
    }

    public String getDescription(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && descriptionHi != null && !descriptionHi.trim().isEmpty()) {
            return descriptionHi;
        }
        return description != null ? description : "";
    }

    public String getRights(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && rightsHi != null && !rightsHi.trim().isEmpty()) {
            return rightsHi;
        }
        return rights != null ? rights : "";
    }

    public String getDos(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && dosHi != null && !dosHi.trim().isEmpty()) {
            return dosHi;
        }
        return dos != null ? dos : "";
    }

    public String getDonts(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && dontsHi != null && !dontsHi.trim().isEmpty()) {
            return dontsHi;
        }
        return donts != null ? donts : "";
    }

    public String getLawName(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && lawNameHi != null && !lawNameHi.trim().isEmpty()) {
            return lawNameHi;
        }
        return lawName != null ? lawName : "";
    }

    public String getPunishment(android.content.Context context) {
        if (context != null && com.indianlawguide.utils.LocaleHelper.isHindi(context) && punishmentHi != null && !punishmentHi.trim().isEmpty()) {
            return punishmentHi;
        }
        return punishment != null ? punishment : "";
    }
}
