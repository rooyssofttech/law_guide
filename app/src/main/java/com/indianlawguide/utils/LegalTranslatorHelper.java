package com.indianlawguide.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class LegalTranslatorHelper {

    public static class TranslationResult {
        public final String original;
        public final String translated;
        public final String legalContext;

        public TranslationResult(String original, String translated, String legalContext) {
            this.original = original;
            this.translated = translated;
            this.legalContext = legalContext;
        }
    }

    private static final Map<String, String> enToHi = new LinkedHashMap<>();
    private static final Map<String, String> hiToEn = new LinkedHashMap<>();

    static {
        addTerm("FIR", "प्रथम सूचना रिपोर्ट (FIR)", "Section 173 BNSS / 154 CrPC");
        addTerm("Zero FIR", "जीरो एफआईआर (किसी भी थाने में दर्ज)", "Section 173(1) BNSS");
        addTerm("Bail", "जमानत", "Section 478/480 BNSS / 436/437 CrPC");
        addTerm("Anticipatory Bail", "अग्रिम जमानत", "Section 482 BNSS / 438 CrPC");
        addTerm("Default Bail", "डिफ़ॉल्ट / वैधानिक जमानत (60/90 दिन)", "Section 187 BNSS / 167(2) CrPC");
        addTerm("Arrest", "गिरफ्तारी", "Section 35, 43 BNSS / 41 CrPC");
        addTerm("Arrest Memo", "गिरफ्तारी ज्ञापन (Arrest Memo)", "D.K. Basu Guidelines & BNSS Sec 36");
        addTerm("Warrant", "वारंट (न्यायालयी अधिपत्र)", "BNSS Chapter VI");
        addTerm("Search Warrant", "तलाशी वारंट", "Section 96 BNSS / 93 CrPC");
        addTerm("Summons", "समन (बुलावा पत्र)", "BNSS Chapter VI");
        addTerm("Magistrate", "दंडाधिकारी / मजिस्ट्रेट", "Judicial Officer");
        addTerm("Court of Session", "सत्र न्यायालय", "District Criminal Court");
        addTerm("High Court", "उच्च न्यायालय", "Article 214-227 Constitution");
        addTerm("Supreme Court", "सर्वोच्च न्यायालय / उच्चतम न्यायालय", "Article 124-147 Constitution");
        addTerm("Constitution of India", "भारत का संविधान", "Supreme Law of India");
        addTerm("Fundamental Rights", "नागरिकों के मौलिक अधिकार", "Part III (Articles 12-35)");
        addTerm("Right to Equality", "समानता का अधिकार", "Articles 14-18 Constitution");
        addTerm("Right to Freedom", "स्वतंत्रता का अधिकार", "Articles 19-22 Constitution");
        addTerm("Right to Life", "प्राण एवं दैहिक स्वतंत्रता का अधिकार", "Article 21 Constitution");
        addTerm("Right to Privacy", "निजता का अधिकार", "Puttaswamy Judgment & Article 21");
        addTerm("Constitutional Remedies", "संवैधानिक उपचारों का अधिकार (रिट)", "Article 32 & 226 Constitution");
        addTerm("Habeas Corpus", "बंदी प्रत्यक्षीकरण रिट (अवैध हिरासत से मुक्ति)", "Article 32 / 226 Writ");
        addTerm("Mandamus", "परमादेश रिट (कर्तव्य पालन आदेश)", "Article 32 / 226 Writ");
        addTerm("Certiorari", "उत्प्रेषण रिट (निचली अदालत का फैसला रद्द करना)", "Article 32 / 226 Writ");
        addTerm("Quo Warranto", "अधिकार पृच्छा रिट (पद की वैधता की जांच)", "Article 32 / 226 Writ");
        addTerm("Prohibition", "प्रतिषेध रिट (क्षेत्राधिकार से बाहर जाने पर रोक)", "Article 32 / 226 Writ");
        addTerm("Murder", "हत्या", "Section 101/103 BNS / 300/302 IPC");
        addTerm("Culpable Homicide", "आपराधिक मानव वध", "Section 100/105 BNS / 299/304 IPC");
        addTerm("Grievous Hurt", "घोर उपहति / गंभीर चोट", "Section 116/117 BNS / 320/325 IPC");
        addTerm("Kidnapping", "व्यपहरण (अपहरण)", "Section 137 BNS / 359 IPC");
        addTerm("Theft", "चोरी", "Section 303 BNS / 378 IPC");
        addTerm("Extortion", "उद्यापन (जबरन वसूली)", "Section 308 BNS / 383 IPC");
        addTerm("Robbery", "लूट", "Section 309 BNS / 390 IPC");
        addTerm("Dacoity", "डकैती (5 या अधिक व्यक्तियों द्वारा)", "Section 310 BNS / 391 IPC");
        addTerm("Cheating", "छल / धोखाधड़ी", "Section 318 BNS / 415/420 IPC");
        addTerm("Criminal Breach of Trust", "आपराधिक विश्वासघात", "Section 316 BNS / 405/406 IPC");
        addTerm("Forgery", "कूटरचना / फर्जी दस्तावेज बनाना", "Section 336 BNS / 463/465 IPC");
        addTerm("Defamation", "मानहानि", "Section 356 BNS / 499/500 IPC");
        addTerm("Private Defence", "निजी प्रतिरक्षा का अधिकार (आत्मरक्षा)", "Section 34-44 BNS / 96-106 IPC");
        addTerm("Cognizable Offence", "संज्ञेय अपराध (बिना वारंट गिरफ्तारी)", "BNSS Section 2(g)");
        addTerm("Non-Cognizable Offence", "असंज्ञेय अपराध (वारंट आवश्यक)", "BNSS Section 2(o)");
        addTerm("Charge Sheet", "आरोप पत्र / चालान", "Section 193 BNSS / 173(2) CrPC");
        addTerm("Res Judicata", "प्राङ्न्याय का सिद्धांत (दोहरा वाद वर्जित)", "Section 11 Code of Civil Procedure");
        addTerm("Injunction", "व्यादेश / स्थगनादेश (Stay Order)", "Order 39 Rules 1 & 2 CPC");
        addTerm("Rejection of Plaint", "वादपत्र का नामंजूर किया जाना", "Order 7 Rule 11 CPC");
        addTerm("Plaintiff", "वादी (मुकदमा दायर करने वाला)", "Civil Suit Initiator");
        addTerm("Defendant", "प्रतिवादी (जिसके विरुद्ध मुकदमा हो)", "Civil Suit Respondent");
        addTerm("Decree", "डिक्री / आज्ञप्ति", "Section 2(2) CPC");
        addTerm("Judgment", "निर्णय / फैसला", "Section 2(9) CPC");
        addTerm("Maintenance", "भरण-पोषण भत्ता", "Section 144 BNSS / 125 CrPC");
        addTerm("Advocate", "अधिवक्ता / वकील", "Advocates Act 1961");
        addTerm("Bar Council of India", "भारतीय विधिज्ञ परिषद (BCI)", "Statutory Regulatory Body");
        addTerm("All India Bar Examination", "अखिल भारतीय बार परीक्षा (AIBE)", "Bar Council COP Qualification");
        addTerm("Professional Misconduct", "व्यावसायिक कदाचार", "Section 35 Advocates Act");
        addTerm("Free Legal Aid", "निःशुल्क विधिक सहायता", "Article 39A & NALSA Act");
        addTerm("Lok Adalat", "लोक अदालत (सुलह मंच)", "Legal Services Authorities Act 1987");
        addTerm("Consumer Rights", "उपभोक्ता अधिकार", "Consumer Protection Act 2019");
        addTerm("Cyber Crime", "साइबर अपराध", "Information Technology Act 2000");
    }

    private static void addTerm(String en, String hi, String context) {
        enToHi.put(en.toLowerCase(), hi + " [" + context + "]");
        hiToEn.put(hi.toLowerCase(), en + " [" + context + "]");
    }

    public static TranslationResult translate(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new TranslationResult(query, "", "");
        }

        String lower = query.trim().toLowerCase();

        // 1. Direct dictionary match
        for (Map.Entry<String, String> entry : enToHi.entrySet()) {
            if (lower.equals(entry.getKey()) || lower.contains(entry.getKey())) {
                return new TranslationResult(query, entry.getValue(), "English to Hindi Legal Term");
            }
        }

        for (Map.Entry<String, String> entry : hiToEn.entrySet()) {
            if (lower.contains(entry.getKey()) || entry.getKey().contains(lower)) {
                return new TranslationResult(query, entry.getValue(), "Hindi to English Legal Term");
            }
        }

        // 2. Word-by-word substitution fallback
        String translated = query;
        for (Map.Entry<String, String> entry : enToHi.entrySet()) {
            String key = entry.getKey();
            if (translated.toLowerCase().contains(key)) {
                String cleanHi = entry.getValue().split("\\[")[0].trim();
                translated = translated.replaceAll("(?i)\\b" + key + "\\b", cleanHi);
            }
        }

        return new TranslationResult(query, translated, "Bilingual Legal Translation");
    }
}
