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
    /**
     * Creates the context menu with four basic math operations when the user
     * long-presses the result TextView.
     *
     * @param menu     The context menu being built.
     * @param v        The view that was long-pressed.
     * @param menuInfo Extra information about the item for which the menu is shown.
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Math Operations");
        menu.add("sum");
        menu.add("difference");
        menu.add("multiplication");
        menu.add("division");
    }

    /**
     * Handles the user's selection from the context menu, validates inputs,
     * and displays the result or an error message.
     *
     * @param item The menu item that was selected.
     * @return true if the menu selection was handled successfully.
     */
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        String s1 = etNum1.getText().toString().trim();
        String s2 = etNum2.getText().toString().trim();

        if (!isValidNumber(s1) || !isValidNumber(s2)) {
            tvResult.setText("Error: Please enter two valid numbers");
            return true;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);
        String oper = item.getTitle().toString();
        double result;

        if (oper.equals("sum")) {
            result = num1 + num2;
            tvResult.setText(num1 + " + " + num2 + " = " + result);
            return true;
        } else if (oper.equals("difference")) {
            result = num1 - num2;
            tvResult.setText(num1 + " - " + num2 + " = " + result);
            return true;
        } else if (oper.equals("multiplication")) {
            result = num1 * num2;
            tvResult.setText(num1 + " * " + num2 + " = " + result);
            return true;
        } else if (oper.equals("division")) {
            if (num2 == 0) {
                tvResult.setText("Error: Cannot divide by zero");
            } else {
                result = num1 / num2;
                tvResult.setText(num1 + " / " + num2 + " = " + result);
            }
            return true;
        }

        return super.onContextItemSelected(item);
    }