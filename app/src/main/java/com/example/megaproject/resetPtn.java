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
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class resetPtn extends AppCompatActivity {

    private EditText editText1;
    private Button button;

    FirebaseDatabase firebaseDatabase;

    DatabaseReference reference;

    FirebaseUser user;
    String us,em;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resetptn);
        getSupportActionBar().hide();

        Intent intent = getIntent();
        us = intent.getStringExtra("username");
        em = intent.getStringExtra("emailaddress");

        editText1 = findViewById(R.id.newpass);
        button = findViewById(R.id.reset);

        firebaseDatabase = FirebaseDatabase.getInstance();
        reference = firebaseDatabase.getReference("UserInfo");

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pass = editText1.getText().toString().trim();

                if(!pass.isEmpty()) {
                    if (pass.length() >= 8) {
                        reset(us, pass);
                    }else {
                        Toast.makeText(resetPtn.this,"Password must have at least 8 characters",Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(resetPtn.this,"Field cannot be empty",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void reset(String us, String pass){
        HashMap doc = new HashMap();
        doc.put("password",pass);

        reference.child(us).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                reference.child(us).updateChildren(doc).addOnCompleteListener(new OnCompleteListener() {
                    @Override
                    public void onComplete(@NonNull Task task) {
                        if(task.isSuccessful()){
                            editText1.setText("");
                            Toast.makeText(resetPtn.this,"Password reset successfully",Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(resetPtn.this,patnlogin1.class);
                            startActivity(intent);

                        }else{
                            Toast.makeText(resetPtn.this,"Failed to update",Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });

    }
}