package com.demo.mvvm_hilt.base;

import android.app.Application;

import dagger.hilt.android.HiltAndroidApp;

/**
 * author: Denny
 * created on: 2025/8/26 上午 10:53
 */
@HiltAndroidApp
public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
    }
}
