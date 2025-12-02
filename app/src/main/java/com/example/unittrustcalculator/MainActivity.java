package com.example.unittrustcalculator; // IMPORTANT: Keep your own package name here!

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare variables for UI components
    EditText etFundAmount, etRate, etMonths;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Link variables to the IDs in your XML file
        etFundAmount = findViewById(R.id.etFundAmount);
        etRate = findViewById(R.id.etRate);
        etMonths = findViewById(R.id.etMonths);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        // 2. Set the "Click" listener for the Calculate button
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDividend();
            }
        });
    }

    // --- CALCULATOR LOGIC ---
    private void calculateDividend() {
        // Get text from inputs
        String sAmount = etFundAmount.getText().toString();
        String sRate = etRate.getText().toString();
        String sMonths = etMonths.getText().toString();

        // Validation: Check if any field is empty
        if (sAmount.isEmpty() || sRate.isEmpty() || sMonths.isEmpty()) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Convert strings to numbers
            double amount = Double.parseDouble(sAmount);
            double rate = Double.parseDouble(sRate);
            int months = Integer.parseInt(sMonths);

            // Validation: Check Max 12 months requirement [cite: 7]
            if (months > 12) {
                etMonths.setError("Max 12 months allowed");
                Toast.makeText(this, "Maximum investment duration is 12 months", Toast.LENGTH_SHORT).show();
                return;
            }

            // CALCULATION [cite: 9, 10]
            // 1. Monthly Dividend = (Rate / 12) * Invested Fund
            // Note: We divide rate by 100 to convert percentage (e.g., 5.0 becomes 0.05)
            double monthlyDividend = ((rate / 100) / 12) * amount;

            // 2. Total Dividend = Monthly Dividend * Number of Months
            double totalDividend = monthlyDividend * months;

            // 3. Display Result with 2 decimal places [cite: 11]
            String resultText = String.format("Monthly Dividend: RM %.2f\nTotal Dividend: RM %.2f",
                    monthlyDividend, totalDividend);

            tvResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input. Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    // --- NAVIGATION MENU LOGIC  ---

    // This method makes the menu (3 dots) visible
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflates the 'nav_menu.xml' file you created earlier
        getMenuInflater().inflate(R.menu.nav_menu, menu);
        return true;
    }

    // This method handles clicks on the menu items
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        // If "About" is clicked, go to AboutActivity
        if (id == R.id.menu_about) {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }
        // If "Home" is clicked, do nothing (we are already here)
        else if (id == R.id.menu_home) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}