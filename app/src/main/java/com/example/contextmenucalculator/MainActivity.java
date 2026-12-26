package com.example.contextmenucalculator; // השאירי את שם החבילה של הפרויקט שלך

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Main activity for a simple calculator app using a Context Menu.
 * Allows entering two numbers, validates the input manually, and performs
 * basic math operations via a long press on the result TextView.
 *
 * @author Hila Zohar
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity implements View.OnCreateContextMenuListener {

    private static final String KEY_RESULT_TEXT = "result_text";

    private EditText etNum1;
    private EditText etNum2;
    private TextView tvResult;

    /**
     * Initializes the activity, links UI components, and sets the context menu
     * listener on the result TextView.
     *
     * @param savedInstanceState Saved state bundle used to restore data after rotation.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);

        tvResult.setOnCreateContextMenuListener(this);

        if (savedInstanceState != null) {
            String savedText = savedInstanceState.getString(KEY_RESULT_TEXT);
            if (savedText != null) {
                tvResult.setText(savedText);
            }
        }
    }

    /**
     * Saves the current result text so it stays visible after screen rotation.
     *
     * @param outState Bundle to save the current state into.
     */
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_RESULT_TEXT, tvResult.getText().toString());
    }

