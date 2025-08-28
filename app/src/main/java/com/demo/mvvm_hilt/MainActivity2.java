package com.demo.mvvm_hilt;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;

import com.demo.mvvm_hilt.databinding.ActivityMain2Binding;
import com.demo.mvvm_hilt.databinding.ActivityMainBinding;
import com.demo.mvvm_hilt.repository.OrderRepository;
import com.demo.mvvm_hilt.viewmodel.MainViewModel;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity2 extends AppCompatActivity {
    private ActivityMain2Binding binding;
    private MainViewModel viewModel;

    @Inject
    OrderRepository orderRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        OrderRepository.OrderHeader header = orderRepository.getCurrentHeader();
        if (header != null) {
            Log.e("OrderHeader",header.getOrderNo());
        }
    }
}