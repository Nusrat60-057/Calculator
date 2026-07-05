package com.example.calculator2023_3_60_057;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorFrontViewActivity extends AppCompatActivity {

    private TextView tvDisplay, tvSecondaryDisplay;
    private StringBuilder currentInput = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator_front_view);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvDisplay = findViewById(R.id.tvDisplay);
        tvSecondaryDisplay = findViewById(R.id.tvSecondaryDisplay);

        int[] numericButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            currentInput.append(b.getText().toString());
            tvDisplay.setText(currentInput.toString());
        };

        for (int id : numericButtons) {
            findViewById(id).setOnClickListener(listener);
        }

        int[] operatorButtons = {R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide};
        for (int id : operatorButtons) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                String op = b.getText().toString();
                if (op.equals("X")) op = "*";
                if (op.equals("÷")) op = "/";
                currentInput.append(op);
                tvDisplay.setText(currentInput.toString());
            });
        }

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput.deleteCharAt(currentInput.length() - 1);
                tvDisplay.setText(currentInput.length() > 0 ? currentInput.toString() : "0");
                tvSecondaryDisplay.setText(""); // Clear result on delete
            }
        });

        findViewById(R.id.btnEquals).setOnClickListener(v -> {
            try {
                String result = evaluate(currentInput.toString());
                tvSecondaryDisplay.setText(result); // Result goes into the blue box
                // Keep the expression on top, or you can update currentInput
            } catch (Exception e) {
                tvSecondaryDisplay.setText("Error");
            }
        });
    }

    private String evaluate(String expression) {
        try {
            if (expression.isEmpty()) return "0";
            
            // Basic support for one operation
            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                return String.valueOf(Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]));
            } else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                return String.valueOf(Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]));
            } else if (expression.contains("*")) {
                String[] parts = expression.split("\\*");
                return String.valueOf(Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]));
            } else if (expression.contains("/")) {
                String[] parts = expression.split("/");
                return String.valueOf(Double.parseDouble(parts[0]) / Double.parseDouble(parts[1]));
            }
            return expression;
        } catch (Exception e) {
            return "Error";
        }
    }
}
