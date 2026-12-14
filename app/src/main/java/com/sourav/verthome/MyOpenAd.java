package com.sourav.verthome;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.appopen.AppOpenAd;

import java.util.Date;

public class MyOpenAd extends Application implements Application.ActivityLifecycleCallbacks {

    private AppOpenAdManager appOpenAdManager;
    private Activity currentActivity;

    @Override
    public void onCreate() {
        super.onCreate();

        // Initialize AdMob SDK on a background thread
        new Thread(() -> MobileAds.initialize(this, initializationStatus -> {})).start();

        appOpenAdManager = new AppOpenAdManager();
        registerActivityLifecycleCallbacks(this);
    }

    @Override public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {}
    @Override public void onActivityStarted(@NonNull Activity activity) {
        currentActivity = activity;
    }
    @Override public void onActivityResumed(@NonNull Activity activity) {}
    @Override public void onActivityPaused(@NonNull Activity activity) {}
    @Override public void onActivityStopped(@NonNull Activity activity) {}
    @Override public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {}
    @Override public void onActivityDestroyed(@NonNull Activity activity) {}

    public void showAdIfAvailable(Activity activity, OnShowAdCompleteListener listener) {
        appOpenAdManager.showAdIfAvailable(activity, listener);
    }

    public interface OnShowAdCompleteListener {
        void onShowAdComplete();
    }

    private class AppOpenAdManager  {
        private static final String LOG_TAG = "AppOpenAdManager";
        private static final String AD_UNIT_ID = "ca-app-pub-9627213745473270/3931162600"; // Test ad unit

        private AppOpenAd appOpenAd = null;
        private boolean isLoadingAd = false;
        private long loadTime = 0;
        private boolean isShowingAd = false;

        private void loadAd(Context context) {
            if (isLoadingAd || isAdAvailable()) return;

            isLoadingAd = true;
            AdRequest request = new AdRequest.Builder().build();

            AppOpenAd.load(
                    context,
                    AD_UNIT_ID,
                    request,

                    new AppOpenAd.AppOpenAdLoadCallback() {
                        @Override
                        public void onAdLoaded(@NonNull AppOpenAd ad) {
                            Log.d(LOG_TAG, "App Open Ad Loaded");
                            appOpenAd = ad;
                            isLoadingAd = false;
                            loadTime = new Date().getTime();
                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError error) {
                            Log.e(LOG_TAG, "Failed to load App Open Ad: " + error.getMessage());
                            isLoadingAd = false;
                        }
                    }
            );
        }

        private boolean wasLoadTimeLessThanNHoursAgo(long numHours) {
            long diff = new Date().getTime() - loadTime;
            return diff < (3600000L * numHours);
        }

        private boolean isAdAvailable() {
            return appOpenAd != null && wasLoadTimeLessThanNHoursAgo(4);
        }

        public void showAdIfAvailable(@NonNull final Activity activity, @NonNull OnShowAdCompleteListener listener) {
            if (isShowingAd) {
                Log.d(LOG_TAG, "Ad is already showing");
                return;
            }

            if (!isAdAvailable()) {
                Log.d(LOG_TAG, "Ad is not available yet");
                listener.onShowAdComplete();
                loadAd(activity);
                return;
            }

            appOpenAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    Log.d(LOG_TAG, "Ad dismissed");
                    appOpenAd = null;
                    isShowingAd = false;
                    listener.onShowAdComplete();
                    loadAd(activity);
                }

                @Override
                public void onAdFailedToShowFullScreenContent(AdError adError) {
                    Log.e(LOG_TAG, "Ad failed to show: " + adError.getMessage());
                    appOpenAd = null;
                    isShowingAd = false;
                    listener.onShowAdComplete();
                    loadAd(activity);
                }

                @Override
                public void onAdShowedFullScreenContent() {
                    Log.d(LOG_TAG, "Ad showed full screen");
                    isShowingAd = true;
                }
            });

            isShowingAd = true;
            appOpenAd.show(activity);
        }
    }
}
