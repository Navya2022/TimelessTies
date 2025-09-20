package com.example.timeless_ties;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class signup extends AppCompatActivity {

    private static final String TAG = "SignupActivity";
    private EditText name , phn,emi,username,password;
    private Button submit;
    public FirebaseAuth mAuth;
    public FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

         //Initialize FirebaseApp
        FirebaseApp.initializeApp(this);
        FirebaseFirestore.setLoggingEnabled(true);

        firestore = FirebaseFirestore.getInstance();
        try {
            mAuth = FirebaseAuth.getInstance();
        } catch (Exception e) {
            Log.e("FirebaseAuth", "Error initializing FirebaseAuth: " + e.getMessage());
        }

        name = findViewById(R.id.et1);
        emi = findViewById(R.id.et2);
        phn = findViewById(R.id.et3);
        username = findViewById(R.id.et4);
        password = findViewById(R.id.et5);
        submit = findViewById(R.id.bt);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "Submit button clicked");

                String email = username.getText().toString().trim();
                email = email +"@gmail.com";
                String passwords = password.getText().toString().trim();
                String phone = phn.getText().toString().trim();
                String em = emi.getText().toString().trim();
                String Name = name.getText().toString().trim();

                if (!email.isEmpty() && !passwords.isEmpty()) {
                    Log.d(TAG, "Email and password are not empty");
                    registerUser(email, passwords,phone,em,Name);
                } else {
                    Toast.makeText(signup.this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                }

                Intent intent = new Intent(signup.this,login.class) ;
                startActivity(intent);
            }
        });

    }

    private void registerUser(String email, String passwords,String phone,String em,String Name ) {
        mAuth.createUserWithEmailAndPassword(email, passwords)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "Registration successful");
                            // Registration success
                            Toast.makeText(signup.this, "Registration successful.", Toast.LENGTH_SHORT).show();
                            // You can navigate to another activity or perform actions after successful registration.
                            storeUserDataInFirestore(email,phone , em ,passwords,Name);
                        } else {
                            // If registration fails, display a message to the user.
                            Toast.makeText(signup.this, "Registration failed." + task.getException(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void storeUserDataInFirestore(String email,String phone,String em,String password,String Name) {
        // Create a new user document in Firestore with the user's email as the document ID
        Map<String, Object> userData = new HashMap<>();
        userData.put("username", email);
        userData.put("Name", Name);
        userData.put("phoneNo", phone);
        userData.put("email", em);
        userData.put("password", password);


        // Replace "users" with your desired collection name
        firestore.collection("users")
                .document(email)
                .set(userData)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(signup.this, "Registration successful.", Toast.LENGTH_SHORT).show();
                            // User data stored in Firestore
                        } else {
                            Toast.makeText(signup.this, "Error storing user data in Firestore.", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

}
