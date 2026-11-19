package com.example.fitnessappv2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class LoginActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "login_prefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember_me";

    private EditText etEmail, etPassword;
    private CheckBox cbRememberMe;
    private Button btnLogin;
    private TextView tvSignUp;

    private SharedPreferences prefs;

    private String registeredUsername = "";
    private String registeredPassword = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // טעינת פרטים שמורים
        loadSavedCredentials();

        // מאזין לשינויים ב-CheckBox (זיהוי ביטול סימון)
        cbRememberMe.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // אם המשתמש לחץ פיזית על התיבה (isPressed) כדי לבטל סימון, ויש פרטים שמורים
                if (!isChecked && buttonView.isPressed() && prefs.getBoolean(KEY_REMEMBER, false)) {
                    showUndoSnackbar();
                }
            }
        });

        // קריאת הפרטים שהגיעו מ-RegisterActivity
        Intent intent = getIntent();
        if (intent != null) {
            String userExtra = intent.getStringExtra("username");
            String passExtra = intent.getStringExtra("password");

            if (userExtra != null && !userExtra.isEmpty()) {
                registeredUsername = userExtra;
            }
            if (passExtra != null && !passExtra.isEmpty()) {
                registeredPassword = passExtra;
            }
        }

        // לחיצה על כפתור ההתחברות
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputEmail = etEmail.getText().toString().trim();
                String inputPassword = etPassword.getText().toString().trim();

                if (inputEmail.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please enter your username/email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (inputPassword.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please enter your password", Toast.LENGTH_SHORT).show();
                    return;
                }

                String validEmail = registeredUsername.isEmpty() ? prefs.getString(KEY_EMAIL, "") : registeredUsername;
                String validPassword = registeredPassword.isEmpty() ? prefs.getString(KEY_PASSWORD, "") : registeredPassword;

                if (validEmail.isEmpty() || validPassword.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "No registered account found. Please sign up first.", Toast.LENGTH_LONG).show();
                    return;
                }

                if (inputEmail.equals(validEmail) && inputPassword.equals(validPassword)) {
                    if (cbRememberMe.isChecked()) {
                        saveCredentials(inputEmail, inputPassword);
                    } else {
                        clearCredentials();
                    }

                    Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
                // מעבר למסך הראשי
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // סוגר את מסך ההתחברות כדי שלחיצה על "חזור" לא תחזיר אליו
            }

        });

        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentSignUp = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intentSignUp);
                finish();
            }
        });
    }

    // הפונקציה שמציגה את ההודעה בתחתית המסך ומוחקת רק אם המשתמש לא לחץ Undo
    private void showUndoSnackbar() {
        View rootView = findViewById(android.R.id.content);
        Snackbar snackbar = Snackbar.make(rootView, "Saved credentials will be removed", Snackbar.LENGTH_LONG);

        snackbar.setAction("UNDO", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // המשתמש התחרט - מחזירים את הסימון ולא מוחקים כלום
                cbRememberMe.setChecked(true);
            }
        });

        snackbar.addCallback(new Snackbar.Callback() {
            @Override
            public void onDismissed(Snackbar transientBottomBar, int event) {
                // מוחקים את הפרטים רק אם ה-Snackbar נסגר בלי שלחצו על כפתור ה-UNDO
                if (event != DISMISS_EVENT_ACTION) {
                    clearCredentials();
                }
            }
        });

        snackbar.show();
    }

    private void saveCredentials(String email, String password) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PASSWORD, password);
        editor.putBoolean(KEY_REMEMBER, true);
        editor.apply();
    }

    private void loadSavedCredentials() {
        boolean isRemembered = prefs.getBoolean(KEY_REMEMBER, false);
        if (isRemembered) {
            String savedEmail = prefs.getString(KEY_EMAIL, "");
            String savedPassword = prefs.getString(KEY_PASSWORD, "");

            etEmail.setText(savedEmail);
            etPassword.setText(savedPassword);
            cbRememberMe.setChecked(true);
        }
    }

    private void clearCredentials() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();
    }
}