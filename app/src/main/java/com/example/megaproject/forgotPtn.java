package com.example.megaproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class forgotPtn extends AppCompatActivity {

    private EditText editText1, editText2;
    private Button button;

    FirebaseDatabase firebaseDatabase;

    DatabaseReference reference;
    String em, us;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgotptn);
        getSupportActionBar().hide();

        firebaseDatabase = FirebaseDatabase.getInstance();
        reference = firebaseDatabase.getReference("UserInfo");

        button = findViewById(R.id.btnforgot);
        editText1 = findViewById(R.id.emailAddress);
        editText2 = findViewById(R.id.username1);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                em = editText1.getText().toString().trim();
                us = editText2.getText().toString().trim();
                if (!em.isEmpty() && !us.isEmpty()) {
                    resetPass(us, em);
                } else {
                    Toast.makeText(forgotPtn.this, "Email or username can not be empty", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void resetPass(String us, String em) {

        reference.child(us).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                String user="", email="";

                if(task.isSuccessful()){
                    if (task.getResult().exists()){
                        DataSnapshot data = task.getResult();
                        user = String.valueOf(data.child("username").getValue());
                        email = String.valueOf(data.child("emailaddress").getValue());

                        if(user.equals(us) && email.equals(em)){
                            Intent intent = new Intent(forgotPtn.this, resetPtn.class);
                            intent.putExtra("username",us);
                            startActivity(intent);
                        }else{
                            Toast.makeText(forgotPtn.this, "Invalid username or email", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });
    }
}