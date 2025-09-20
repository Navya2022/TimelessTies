package com.example.timeless_ties;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class login extends AppCompatActivity {

    private EditText username, password;

    private static final int INTERNET_PERMISSION_REQUEST_CODE = 1003;

    private Button loginb;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        FirebaseApp.initializeApp(this);

        mAuth = FirebaseAuth.getInstance();

        username = findViewById(R.id.eT1);
        password = findViewById(R.id.eT2);
        loginb = findViewById(R.id.button);



        loginb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = username.getText().toString().trim();
                email = email+"@gmail.com";
                String passwords = password.getText().toString().trim();

                if (!email.isEmpty() && !passwords.isEmpty()) {
                    signIn(email, passwords);
                } else {
                    Toast.makeText(login.this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                }

            }

        });

    }

    private void signIn(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success
                            Toast.makeText(login.this, "Authentication successful.", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(login.this,home_screen.class);
                            startActivity(intent);
                            // You can navigate to another activity or perform actions after successful login.
                        } else {
                            // If sign in fails, display a message to the user.
                            Toast.makeText(login.this, "Authentication failed." + task.getException(),
                                    Toast.LENGTH_SHORT).show();
                            Intent inten= new Intent(login.this,MainActivity.class);
                            startActivity(inten);
                        }
                    }
                });
    }
}


