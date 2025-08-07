package com.example.my_homework_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Artūrs Petrivs

public class MainActivity extends AppCompatActivity {

    private TextView resultTextView;
    private StringBuilder currentInput = new StringBuilder();
    private double firstOperand = 0;
    private String currentOperator = "";
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);
        resultTextView.setText("0");

        // Pogu iestatīšana
        setupButtonListeners();
    }

    // Pogu iestatīšana
    private void setupButtonListeners() {
        findViewById(R.id.buttonZero).setOnClickListener(v -> onDigitClick("0"));
        findViewById(R.id.buttonOne).setOnClickListener(v -> onDigitClick("1"));
        findViewById(R.id.buttonTwo).setOnClickListener(v -> onDigitClick("2"));
        findViewById(R.id.buttonThree).setOnClickListener(v -> onDigitClick("3"));
        findViewById(R.id.buttonFour).setOnClickListener(v -> onDigitClick("4"));
        findViewById(R.id.buttonFive).setOnClickListener(v -> onDigitClick("5"));
        findViewById(R.id.buttonSix).setOnClickListener(v -> onDigitClick("6"));
        findViewById(R.id.buttonSeven).setOnClickListener(v -> onDigitClick("7"));
        findViewById(R.id.buttonEight).setOnClickListener(v -> onDigitClick("8"));
        findViewById(R.id.buttonNine).setOnClickListener(v -> onDigitClick("9"));

        findViewById(R.id.buttonDot).setOnClickListener(v -> onDotClick());

        findViewById(R.id.buttonPlus).setOnClickListener(v -> onOperatorClick("+"));
        findViewById(R.id.buttonMinus).setOnClickListener(v -> onOperatorClick("-"));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> onOperatorClick("*"));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> onOperatorClick("/"));

        findViewById(R.id.buttonEquals).setOnClickListener(v -> onEqualsClick());
        findViewById(R.id.buttonC).setOnClickListener(v -> onClearClick());
    }

    // Notīra iepriekšējo ievadi, ja sākas jauna operācija
    private void onDigitClick(String digit) {
        if (isNewOperation) {
            currentInput.setLength(0);
            isNewOperation = false;
        }
        if (currentInput.length() == 1 && currentInput.charAt(0) == '0' && !digit.equals(".")) {
            currentInput.setLength(0);
        }
        currentInput.append(digit);
        updateResultTextView();
    }

    // Apstrādā decimālo pogu klikšķus
    private void onDotClick() {
        if (isNewOperation) {
            currentInput.setLength(0);
            currentInput.append("0");
            isNewOperation = false;
        }
        if (!currentInput.toString().contains(".")) {
            currentInput.append(".");
        }
        updateResultTextView();
    }

    // Apstrādā operāciju pogu klikšķus
    private void onOperatorClick(String operator) {
        if (currentInput.length() == 0 && !isNewOperation) {
            currentOperator = operator;
            return;
        }
        if (currentInput.length() == 0 && isNewOperation) {
            return;
        }

        if (!currentOperator.isEmpty() && !isNewOperation) {
            onEqualsClick();
        }

        try {
            firstOperand = Double.parseDouble(currentInput.toString());
            currentOperator = operator;
            isNewOperation = true;
            updateResultTextView();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nepareiza ievade", Toast.LENGTH_SHORT).show();
            onClearClick();
        }
    }

    // Apstrādā = zīmes pogas klikšķi.
    private void onEqualsClick() {
        if (currentInput.length() == 0 || currentOperator.isEmpty()) {
            return;
        }

        try {
            double secondOperand = Double.parseDouble(currentInput.toString());
            double result = 0;

            switch (currentOperator) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "*":
                    result = firstOperand * secondOperand;
                    break;
                case "/":
                    if (secondOperand == 0) {
                        Toast.makeText(this, "Dalīšana ar nulli nav atļauta", Toast.LENGTH_LONG).show();
                        onClearClick();
                        return;
                    }
                    result = firstOperand / secondOperand;
                    break;
            }

            if (result == (long) result) {
                currentInput.setLength(0);
                currentInput.append((long) result);
            } else {
                currentInput.setLength(0);
                currentInput.append(result);
            }

            firstOperand = result;
            currentOperator = "";
            isNewOperation = true;
            updateResultTextView();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nepareiza ievade", Toast.LENGTH_SHORT).show();
            onClearClick();
        }
    }

    // Apstrādā "C" pogas klikšķi
    private void onClearClick() {
        currentInput.setLength(0);
        currentInput.append("0");
        firstOperand = 0;
        currentOperator = "";
        isNewOperation = true;
        updateResultTextView();
    }

    private void updateResultTextView() {
        resultTextView.setText(currentInput.toString());
    }
}
