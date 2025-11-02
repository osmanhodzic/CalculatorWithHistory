package com.example.projekat1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button korijenButton;
    Button kvadratButton;
    Button kubButton;
    Button sinusStepenButton, sinusRadijanButton, kosinusStepenButton, kosinusRadijanButton;
    private TextView resultText;
    private String currentInput = "";
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewOperation = true;
    private List<History> historyList = new ArrayList<>();
    private RecyclerView historyRecyclerView;
    private HistoryAdapter historyAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultText = findViewById(R.id.resultText);
        historyRecyclerView = findViewById(R.id.historyRecyclerView);
        Button showHistoryButton = findViewById(R.id.showHistoryButton);

        historyAdapter = new HistoryAdapter(historyList, new HistoryAdapter.OnHistoryItemClickListener() {
            @Override
            public void onHistoryItemClick(String clickedItem, History history) {
                if (clickedItem.equals("operation")) {
                    currentInput = history.getOperation();
                    resultText.setText(currentInput);
                } else if (clickedItem.equals("result")) {
                    resultText.setText(history.getResult());
                    currentInput = history.getResult();
                    isNewOperation = false;
                }
            }
        });

        historyRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        historyRecyclerView.setAdapter(historyAdapter);
        historyRecyclerView.setVisibility(View.GONE);

        showHistoryButton.setOnClickListener(v -> {
            if (historyRecyclerView.getVisibility() == View.VISIBLE) {
                historyRecyclerView.setVisibility(View.GONE);
                showHistoryButton.setText("Prikazi historiju unosa");
            } else {
                historyRecyclerView.setVisibility(View.VISIBLE);
                showHistoryButton.setText("Sakrij historiju unosa");
            }
        });

        setNumberButtonListeners();
        setOperatorButtonListeners();

        kvadratButton = findViewById(R.id.kvadratButton);
        korijenButton = findViewById(R.id.korijenButton);
        kubButton = findViewById(R.id.kubButton);
        sinusStepenButton = findViewById(R.id.sinusStepenButton);
        sinusRadijanButton = findViewById(R.id.sinusRadijanButton);
        kosinusStepenButton = findViewById(R.id.kosinusStepenButton);
        kosinusRadijanButton = findViewById(R.id.kosinusRadijanButton);

        kubButton.setOnClickListener(v -> {
            String value = resultText.getText().toString();
            if (!value.isEmpty()) {
                try {
                    double broj = Double.parseDouble(value);
                    double kub = Math.pow(broj, 3);
                    resultText.setText(String.valueOf(kub));
                    saveToHistory(value + " ^3", String.valueOf(kub));
                } catch (NumberFormatException e) {
                    resultText.setText("Error");
                }
            }
        });

        sinusStepenButton.setOnClickListener(v -> calculateSinusInDegrees());
        sinusRadijanButton.setOnClickListener(v -> calculateSinusInRadians());
        kosinusStepenButton.setOnClickListener(v -> calculateCosinusInDegrees());
        kosinusRadijanButton.setOnClickListener(v -> calculateCosinusInRadians());

        korijenButton.setOnClickListener(v -> {
            String value = resultText.getText().toString();
            if (!value.isEmpty()) {
                try {
                    double broj = Double.parseDouble(value);
                    if (broj >= 0) {
                        double korijen = Math.sqrt(broj);
                        resultText.setText(String.valueOf(korijen));
                        saveToHistory("√" + value, String.valueOf(korijen));
                    } else {
                        resultText.setText("Error");
                    }
                } catch (NumberFormatException e) {
                    resultText.setText("Error");
                }
            }
        });

        kvadratButton.setOnClickListener(v -> {
            String value = resultText.getText().toString();
            if (!value.isEmpty()) {
                try {
                    double broj = Double.parseDouble(value);
                    double kvadrat = broj * broj;
                    resultText.setText(String.valueOf(kvadrat));
                    saveToHistory(value + " ^2", String.valueOf(kvadrat));
                } catch (NumberFormatException e) {
                    resultText.setText("Error");
                }
            }
        });
    }

    private void saveToHistory(String operation, String result) {
        History history = new History(operation, result);
        historyList.add(0, history);
        historyAdapter.notifyItemInserted(0);
        historyRecyclerView.scrollToPosition(0);
    }

    private void calculateSinusInDegrees() {
        try {
            double number = Double.parseDouble(resultText.getText().toString());
            double result = Math.sin(Math.toRadians(number));
            resultText.setText(String.valueOf(result));
            saveToHistory("sin(" + number + "°)", String.valueOf(result));
        } catch (NumberFormatException e) {
            resultText.setText("Error");
        }
    }

    private void calculateSinusInRadians() {
        try {
            double number = Double.parseDouble(resultText.getText().toString());
            double result = Math.sin(number);
            resultText.setText(String.valueOf(result));
            saveToHistory("sin(" + number + " rad)", String.valueOf(result));
        } catch (NumberFormatException e) {
            resultText.setText("Error");
        }
    }

    private void calculateCosinusInDegrees() {
        try {
            double number = Double.parseDouble(resultText.getText().toString());
            double result = Math.cos(Math.toRadians(number));
            resultText.setText(String.valueOf(result));
            saveToHistory("cos(" + number + "°)", String.valueOf(result));
        } catch (NumberFormatException e) {
            resultText.setText("Error");
        }
    }

    private void calculateCosinusInRadians() {
        try {
            double number = Double.parseDouble(resultText.getText().toString());
            double result = Math.cos(number);
            resultText.setText(String.valueOf(result));
            saveToHistory("cos(" + number + " rad)", String.valueOf(result));
        } catch (NumberFormatException e) {
            resultText.setText("Error");
        }
    }

    private void setNumberButtonListeners() {
        int[] numberIds = {R.id.jedanButton, R.id.dvaButton, R.id.triButton, R.id.cetiriButton, R.id.petButton,
                R.id.sestButton, R.id.sedamButton, R.id.osamButton, R.id.devetButton, R.id.nulaButton};

        View.OnClickListener listener = v -> {
            Button b = (Button) v;

            if (isNewOperation) {
                currentInput = b.getText().toString();
                isNewOperation = false;
            } else {
                currentInput += b.getText().toString();
            }
            resultText.setText(currentInput);
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperatorButtonListeners() {
        findViewById(R.id.saberiButton).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.oduzmiButton).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.mnoziButton).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.dijeliButton).setOnClickListener(v -> setOperator("/"));
        findViewById(R.id.jednakoButton).setOnClickListener(v -> calculateResult());
        findViewById(R.id.clearButton).setOnClickListener(v -> clear());
    }

    private void setOperator(String op) {
        if (currentInput.isEmpty()) {
            return;
        }

        currentInput += " " + op + " ";
        resultText.setText(currentInput);
        isNewOperation = false;
    }

    private void calculateResult() {
        try {
            String input = currentInput.replaceAll("\\s+", "");
            String[] operations = input.split("(?=[-+*/])|(?<=[-+*/])");

            double result = performMultiplicationDivision(operations);
            result = performAdditionSubtraction(operations, result);
            String operationWithResult = currentInput + " = " + result;
            resultText.setText(operationWithResult);
            saveToHistory(operationWithResult, String.valueOf(result));
            isNewOperation = true;
        } catch (Exception e) {
            resultText.setText("Error");
        }
    }


    private double performMultiplicationDivision(String[] operations) {
        double result = Double.parseDouble(operations[0]);

        for (int i = 1; i < operations.length; i += 2) {
            String operator = operations[i];
            double number = Double.parseDouble(operations[i + 1]);

            if (operator.equals("*")) {
                result *= number;
            } else if (operator.equals("/")) {
                if (number != 0) {
                    result /= number;
                } else {
                    resultText.setText("Error");
                    return 0;
                }
            }
        }

        return result;
    }

    private double performAdditionSubtraction(String[] operations, double result) {
        for (int i = 1; i < operations.length; i += 2) {
            String operator = operations[i];
            double number = Double.parseDouble(operations[i + 1]);

            if (operator.equals("+")) {
                result += number;
            } else if (operator.equals("-")) {
                result -= number;
            }
        }
        return result;
    }

    private void clear() {
        currentInput = "";
        firstNumber = 0;
        operator = "";
        resultText.setText("0");
        isNewOperation = true;
    }
}
