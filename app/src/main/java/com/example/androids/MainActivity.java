package com.example.androids; // <-- change if your folder path is com/example/lab2

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Choose any ONE layout here for the screenshot/run:
        // setContentView(R.layout.activity_main_linear);
        // setContentView(R.layout.activity_main_grid);
        setContentView(R.layout.activity_main_constraint);

        TextView label = findViewById(R.id.label);
        Button pressMe = findViewById(R.id.pressMe);
        EditText editField = findViewById(R.id.editField);
        CheckBox checkBox = findViewById(R.id.checkBox);

        // Button: copy EditText -> TextView + Toast
        pressMe.setOnClickListener(v -> {
            CharSequence text = editField.getText();
            label.setText(text == null ? "" : text.toString());
            Toast.makeText(this, getString(R.string.toast_message), Toast.LENGTH_SHORT).show();
        });

        // CheckBox: Snackbar with Undo
        checkBox.setOnCheckedChangeListener((cb, isChecked) -> {
            String state = getString(isChecked ? R.string.on_word : R.string.off_word);
            String msg = getString(R.string.snackbar_prefix) + " " + state;

            Snackbar.make(findViewById(android.R.id.content), msg, Snackbar.LENGTH_LONG)
                    .setAction(getString(R.string.undo), a -> cb.setChecked(!isChecked))
                    .show();
        });
    }
}
