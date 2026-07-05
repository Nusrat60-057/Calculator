package com.example.calculator2023_3_60_057;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Immediately start the Calculator activity
        Intent intent = new Intent(this, CalculatorFrontViewActivity.class);
        startActivity(intent);
        finish();
    }
}