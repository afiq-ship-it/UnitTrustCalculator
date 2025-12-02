package com.example.unittrustcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etFundAmount, etRate, etMonths;
    private TextView tvResult;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etFundAmount = findViewById(R.id.etFundAmount);
        etRate = findViewById(R.id.etRate);
        etMonths = findViewById(R.id.etMonths);
        tvResult = findViewById(R.id.tvResult);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Set Click Listener for the calculate button
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDividend();
            }
        });
    }

    private void calculateDividend() {
        String fundStr = etFundAmount.getText().toString();
        String rateStr = etRate.getText().toString();
        String monthsStr = etMonths.getText().toString();

        if (fundStr.isEmpty() || rateStr.isEmpty() || monthsStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fund = Double.parseDouble(fundStr);
            double rate = Double.parseDouble(rateStr);
            int months = Integer.parseInt(monthsStr);

            if (months > 12 || months < 1) {
                etMonths.setError("Months must be between 1 and 12");
                return;
            }

            double monthlyDividend = (rate / 100 / 12) * fund;
            double totalDividend = monthlyDividend * months;

            String resultText = String.format(Locale.getDefault(),
                    "Monthly Dividend: RM %.2f\nTotal Dividend: RM %.2f",
                    monthlyDividend, totalDividend);

            tvResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input format", Toast.LENGTH_SHORT).show();
        }
    }

    // --- ADD THESE TWO METHODS FOR MENU NAVIGATION ---

    // This method creates the 3-dot options menu in the app bar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // This method handles what happens when a menu item is clicked
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_home) {
            // Already on Home, so just show a message
            Toast.makeText(this, "You are on the Home page", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            // This is the code that takes you to the About page
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
