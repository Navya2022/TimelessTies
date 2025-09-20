package com.example.timeless_ties;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
public class knitting extends AppCompatActivity {

    private ArrayList<String> dataArray = new ArrayList<>();

    // UI elements
    private TextView dataTextView;
    private EditText newDataEditText;
    private Button sendButton;
    String email,username;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knitting);

        // Initialize UI elements
        dataTextView = findViewById(R.id.dataTextView);
        newDataEditText = findViewById(R.id.newDataEditText);
        sendButton = findViewById(R.id.sendButton);

        // Set initial data
        dataArray.add("Raj : Hello i just finished knittin a new sweater ");
        dataArray.add("Latha : Wow ! Thats wonderful");
        dataArray.add("Veer : Great! Even i have started with a beanie");

        // Display initial data
        updateDataTextView();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            // Name, email address, and profile photo Url
           email = user.getEmail();
           username = email.split("@")[0];

        }


        // Set onClickListener for the "Send" button
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get new data from the EditText
                String newData = newDataEditText.getText().toString();
                newData = username+" : "+newData;
                // Add new data to the array
                dataArray.add(newData);

                // Display updated data
                updateDataTextView();

                // Clear the EditText for the next input
                newDataEditText.getText().clear();
            }
        });
    }

    // Update the TextView to display the current data in the array
    private void updateDataTextView() {
        StringBuilder dataStringBuilder = new StringBuilder();

        for (String data : dataArray) {
            dataStringBuilder.append(data).append("\n");
        }

        dataTextView.setText(dataStringBuilder.toString());
    }
}