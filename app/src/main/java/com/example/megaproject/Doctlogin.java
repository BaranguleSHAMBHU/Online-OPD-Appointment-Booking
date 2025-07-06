package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Doctlogin extends AppCompatActivity {

    private EditText EmailAddress;
    private EditText Password;
    private Button btnLogin;

    private Button btnSignUp;

    private TextView forgotPass;


    public static  final  String SHARED_PREF = "sharedPrefs";
    DatabaseReference reference;
    FirebaseDatabase db;

    String input;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctlogin);

        db = FirebaseDatabase.getInstance();
        reference = db.getReference("DocInfo");

        EmailAddress =findViewById(R.id.EmailAddress);
        Password =findViewById(R.id.Password);
        btnLogin =findViewById(R.id.btnlogin);
        btnSignUp = findViewById(R.id.btnsignup);
        forgotPass = findViewById(R.id.forgot);


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                input = EmailAddress.getText().toString().trim();
                String inputPassword = Password.getText().toString().trim();

                if (input.isEmpty() || inputPassword.isEmpty())
                {
                    Toast.makeText(Doctlogin.this, "Enter all credentials", Toast.LENGTH_SHORT).show();
                }
                else {

                    validate(input,inputPassword);
                }

            }
        });

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Doctlogin.this, com.example.megaproject.DocSignUp.class);
                startActivity(intent);
            }
        });

        forgotPass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Doctlogin.this,com.example.megaproject.forgotDoc.class);
                startActivity(intent);
            }
        });
    }

    private void validate (String name,String password){
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();

        reference.child(name).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {


            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                String PPassword = "";
                String Username = "";

                if(task.isSuccessful()) {
                    if (task.getResult().exists()){
                        DataSnapshot data = task.getResult();
                        Username = String.valueOf(data.child("username").getValue());
                        PPassword = String.valueOf(data.child("password").getValue());

                        if (Username.equals(name) && PPassword.equals(password)) {
                            SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREF,MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("name","true");
                            editor.putString("username",Username);
                            editor.putString("category","doctor");
                            editor.apply();
                            EmailAddress.setText("");
                            Password.setText("");
                            Intent intent = new Intent(Doctlogin.this,doctdashboard.class);
                            intent.putExtra("username",Username);
                            startActivity(intent);
                            finish();

                        }else{
                            Toast.makeText(Doctlogin.this,"Invalid credentials",Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(Doctlogin.this,"Invalid credentials",Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }
}