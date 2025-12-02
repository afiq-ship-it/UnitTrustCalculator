package com.example.unittrustcalculator;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // This line loads your XML layout file (activity_about.xml)
        setContentView(R.layout.activity_about);

        // This block adds a title to the action bar and displays the back arrow
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    // This method is called when the user presses the back arrow in the action bar.
    // It closes the current activity (AboutActivity) and returns to the previous one (MainActivity).
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
