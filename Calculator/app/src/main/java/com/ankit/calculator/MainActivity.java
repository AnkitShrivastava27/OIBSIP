package com.ankit.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] numBtns = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        View.OnClickListener numListener = v -> {
            Button b = (Button) v;
            currentInput += b.getText().toString();
            tvDisplay.setText(currentInput);
        };

        for (int id : numBtns) {
            findViewById(id).setOnClickListener(numListener);
        }

        int[] opBtns = {
                R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide
        };

        View.OnClickListener opListener = v -> {
            Button b = (Button) v;
            if (!currentInput.isEmpty() && !endsWithOperator()) {
                currentInput += " " + b.getText().toString() + " ";
                tvDisplay.setText(currentInput);
            }
        };

        for (int id : opBtns) {
            findViewById(id).setOnClickListener(opListener);
        }

        findViewById(R.id.btnAC).setOnClickListener(v -> {
            currentInput = "";
            tvDisplay.setText("");
        });

        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.trim();
                if (currentInput.endsWith(" ")) {
                    currentInput = currentInput.substring(0, currentInput.length() - 3);
                } else {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                }
                tvDisplay.setText(currentInput);
            }
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            try {
                double result = evaluate(currentInput);
                tvDisplay.setText(String.valueOf(result));
                currentInput = String.valueOf(result);
            } catch (Exception e) {
                tvDisplay.setText("Error");
                currentInput = "";
            }
        });
    }

    private boolean endsWithOperator() {
        return currentInput.endsWith("+") || currentInput.endsWith("-") ||
                currentInput.endsWith("×") || currentInput.endsWith("÷");
    }

    private double evaluate(String expr) {
        expr = expr.replace("×", "*").replace("÷", "/");
        String[] tokens = expr.trim().split(" ");
        if (tokens.length % 2 == 0) throw new IllegalArgumentException("Invalid expression");

        double result = Double.parseDouble(tokens[0]);
        for (int i = 1; i < tokens.length; i += 2) {
            String op = tokens[i];
            double val = Double.parseDouble(tokens[i + 1]);
            switch (op) {
                case "+": result += val; break;
                case "-": result -= val; break;
                case "*": result *= val; break;
                case "/": result /= val; break;
            }
        }
        return result;
    }
}