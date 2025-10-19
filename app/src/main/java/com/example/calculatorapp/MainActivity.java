package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText txtDisplay;
    private double firstNumber = 0, secondNumber = 0;
    private String operator = "";
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);
    }

    public void numberEvent(View view) {
        if (isNewOp)
            txtDisplay.setText("");
        isNewOp = false;

        String number = txtDisplay.getText().toString();
        Button btn = (Button) view;
        number += btn.getText().toString();
        txtDisplay.setText(number);
    }

    public void operatorEvent(View view) {
        Button btn = (Button) view;
        operator = btn.getText().toString();
        firstNumber = Double.parseDouble(txtDisplay.getText().toString());
        isNewOp = true;
    }

    public void equalEvent(View view) {
        secondNumber = Double.parseDouble(txtDisplay.getText().toString());
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/": result = secondNumber != 0 ? firstNumber / secondNumber : 0; break;
        }

        if (result == (long) result)
            txtDisplay.setText(String.valueOf((long) result));
        else
            txtDisplay.setText(String.valueOf(result));

        isNewOp = true;
    }

    public void sqrtEvent(View view) {
        double value = Double.parseDouble(txtDisplay.getText().toString());
        txtDisplay.setText(String.valueOf(Math.sqrt(value)));
        isNewOp = true;
    }

    public void clearEvent(View view) {
        txtDisplay.setText("0");
        firstNumber = 0;
        secondNumber = 0;
        isNewOp = true;
    }

    public void backEvent(View view) {
        String text = txtDisplay.getText().toString();
        if (text.length() > 0)
            txtDisplay.setText(text.substring(0, text.length() - 1));
    }

    public void signEvent(View view) {
        String text = txtDisplay.getText().toString();
        if (text.length() > 0 && !text.equals("0")) {
            if (text.startsWith("-"))
                txtDisplay.setText(text.substring(1));
            else
                txtDisplay.setText("-" + text);
        }
    }
}
