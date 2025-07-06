package com.example.megaproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

public class Activity2 extends AppCompatActivity {

    private Button button2,button3;

    public static  final  String SHARED_PREF = "sharedPrefs";


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        button2 = (Button) findViewById(R.id.button2);
        button3 = (Button) findViewById(R.id.button3);

        checkLogin();

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Activity2.this, com.example.megaproject.Doctlogin.class);
                startActivity(intent);
                finish();
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Activity2.this, com.example.megaproject.patnlogin1.class);
                startActivity(intent);
                finish();
            }
        });
    }

    public void checkLogin () {
        SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREF, MODE_PRIVATE);
        String check = sharedPreferences.getString("name", "");
        String username = sharedPreferences.getString("username", "");
        String patname = sharedPreferences.getString("patname", "");
        String cat = sharedPreferences.getString("category","");
        Log.d("Myatg", username);
        if (check.equals("true") && cat.equals("doctor")) {
            Intent intent = new Intent(Activity2.this, doctdashboard.class);
            intent.putExtra("username", username);
            startActivity(intent);
            finish();
        } else if (check.equals("true") && cat.equals("patient")) {
            Intent intent = new Intent(Activity2.this,patndashboard.class);
            intent.putExtra("patname",patname);
            startActivity(intent);
            finish();
        }
    }
}