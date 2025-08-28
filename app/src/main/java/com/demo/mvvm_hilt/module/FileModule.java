package com.demo.mvvm_hilt.module;

import android.content.Context;

import javax.inject.Named;
import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

/**
 * author: Denny
 * created on: 2025/8/26 上午 11:09
 */
@Module
@InstallIn(SingletonComponent.class)
public class FileModule {
    @Provides
    @Singleton
    @Named("signPngPath")
    public String provideSignPngPath(@ApplicationContext Context context) {
        // 這裡可以根據需要定義路徑
        return context.getExternalFilesDir("SIGNPNG").getAbsolutePath();
    }
}
