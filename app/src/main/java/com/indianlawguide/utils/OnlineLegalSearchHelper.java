package com.indianlawguide.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OnlineLegalSearchHelper {

    private static final String TAG = "OnlineLegalSearchHelper";

    public static class OnlineLegalItem {
        private final String title;
        private final String snippet;
        private final String sourceUrl;

        public OnlineLegalItem(String title, String snippet, String sourceUrl) {
            this.title = title;
            this.snippet = snippet;
            this.sourceUrl = sourceUrl;
        }

        public String getTitle() {
            return title;
        }

        public String getSnippet() {
            return snippet;
        }

        public String getSourceUrl() {
            return sourceUrl;
        }
    }

    public interface SearchCallback {
        void onOnlineResults(List<OnlineLegalItem> results);
        void onOfflineMode();
        void onError(String message);
    }

    public static boolean isNetworkAvailable(Context context) {
        if (context == null) return false;
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        }
        return false;
    }

    public static void searchOnline(Context context, String query, SearchCallback callback) {
        // 100% On-Device Legal AI Search (zero third-party APIs / no external data disclosure)
        new Thread(() -> {
            AiLegalEngine.AiResponse ai = AiLegalEngine.generateLegalAdvice(query);
            if (ai != null) {
                List<OnlineLegalItem> results = new ArrayList<>();
                results.add(new OnlineLegalItem(
                        ai.getLegalSection(),
                        ai.getVerdict() + "\n" + ai.getActionableAdvice(),
                        "on-device://law-guide"
                ));
                callback.onOnlineResults(results);
            } else {
                callback.onOfflineMode();
            }
        }).start();
    }
}
