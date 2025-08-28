package com.demo.mvvm_hilt.viewmodel;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import javax.inject.Inject;
import javax.inject.Named;

import dagger.hilt.android.lifecycle.HiltViewModel;

/**
 * author: Denny
 * created on: 2025/8/26 上午 10:49
 */

@HiltViewModel
public class MainViewModel extends AndroidViewModel {

    @Inject
    @Named("signPngPath") // 如果你有多個 String，建議用 Named
    String signPngPath;

    @Inject
    public MainViewModel(@NonNull Application application) {
        super(application);
    }

    public void logPath(){
        Log.e("logPath",signPngPath);
    }
}
