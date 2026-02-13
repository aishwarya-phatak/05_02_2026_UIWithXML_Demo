package com.example.a05_02_2026_uiwithxml_demo;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Resources resources;
    int oneValue,blueValue;
    int [] rollNumbers;
    String username, city;
    String [] studentNames, colours;

    TextView txtWelcome, txtMessage;
    EditText edtUsername, edtCity;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        resources = getResources();

        oneValue = resources.getInteger(R.integer.one);
        rollNumbers = resources.getIntArray(R.array.roll_numbers);
        username = resources.getString(R.string.username);
        city = resources.getString(R.string.city);
        studentNames = resources.getStringArray(R.array.student_names);
        blueValue = resources.getColor(R.color.blue);
        colours = resources.getStringArray(R.array.colors);

        for(int i = 0; i < rollNumbers.length-1; i++) {
            Log.e("Roll numbers : ",(String.valueOf(rollNumbers[i])));
        }

        //for each loop
        for(String name : studentNames){
            Log.e("student name : ", name);
        }

        //for each loop
        for(String eachColor : colours){
            Log.e("each colour : ", eachColor);
        }

        Log.e("oneValue :", " " + oneValue);
        Log.e("username :"," "+username);
        Log.e("city : "," " + city);
        Log.e("blueValue : ", " " + blueValue);

        setContentView(R.layout.activity_main);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtMessage = findViewById(R.id.txtMessage);
        edtUsername = findViewById(R.id.edtUsername);
        edtCity = findViewById(R.id.edtCity);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(new BtnSubmitClicked());
    }

    public class BtnSubmitClicked implements View.OnClickListener{
        @Override
        public void onClick(View v) {
//            Log.e("city name : ", "" + edtCity.getText());
//            Log.e("onClick method : ","" + v);
              txtWelcome.setText("Welcome  " + edtUsername.getText().toString());
        }
    }
}