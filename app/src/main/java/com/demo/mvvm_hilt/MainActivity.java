package com.demo.mvvm_hilt;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import com.demo.mvvm_hilt.databinding.ActivityMainBinding;
import com.demo.mvvm_hilt.repository.OrderRepository;
import com.demo.mvvm_hilt.viewmodel.MainViewModel;

import javax.inject.Inject;
import javax.inject.Named;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Inject
    OrderRepository orderRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        viewModel.logPath();

        OrderRepository.OrderHeader header = new OrderRepository.OrderHeader("A12345", "小明");
        orderRepository.setCurrentHeader(header);

        findViewById(R.id.btn_next).setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity2.class));
        });

    }
}