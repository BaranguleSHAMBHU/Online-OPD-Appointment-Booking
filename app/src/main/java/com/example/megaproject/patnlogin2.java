package com.example.megaproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class patnlogin2 extends AppCompatActivity {
    String username, emailaddress, phonenumber, password;

    private EditText userName, emailAddress, phoneNumber, passWord;
    FirebaseDatabase db;
    DatabaseReference reference;

    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patnlogin2);
        button = findViewById(R.id.btnsignup);
        userName = findViewById(R.id.username);
        emailAddress = findViewById(R.id.EmailAddress);
        phoneNumber = findViewById(R.id.PhoneNumber);
        passWord = findViewById(R.id.Password);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                username = userName.getText().toString().trim();
                emailaddress = emailAddress.getText().toString().trim();
                phonenumber = phoneNumber.getText().toString().trim();
                password = passWord.getText().toString().trim();

                if(!username.isEmpty() && !emailaddress.isEmpty() && !phonenumber.isEmpty() && !password.isEmpty()){
                    if(password.length() >= 8){
                        if (phonenumber.length() == 10){
                            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();

                            firebaseAuth.createUserWithEmailAndPassword(emailaddress,password).addOnCompleteListener((task) -> {
                                Log.d("Mytag", "Verifying email");
                                if(task.isSuccessful()){
                                    firebaseAuth.getCurrentUser().sendEmailVerification().addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            Toast.makeText(patnlogin2.this, "Verify the email", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            }).addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    firebaseAuth.signInWithEmailAndPassword(emailaddress,password).addOnCompleteListener((task1) -> {
                                        if (firebaseAuth.getCurrentUser().isEmailVerified()){
                                            UserInfo info = new UserInfo(emailaddress, username, phonenumber, password);
                                            db = FirebaseDatabase.getInstance();
                                            reference = db.getReference("UserInfo");
                                            reference.child(username).setValue(info).addOnCompleteListener(new OnCompleteListener<Void>() {
                                                @Override
                                                public void onComplete(@NonNull Task<Void> task) {
                                                    userName.setText("");
                                                    emailAddress.setText("");
                                                    phoneNumber.setText("");
                                                    passWord.setText("");
                                                    Toast.makeText(patnlogin2.this, "Signup Successfull", Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                            Intent intent = new Intent(patnlogin2.this,patnlogin1.class);
                                            startActivity(intent);
                                        }else{
                                            Toast.makeText(patnlogin2.this, "Verify the email", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            });
                        }else{
                            Toast.makeText(patnlogin2.this, "Enter a valid number", Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(patnlogin2.this, "Password show have at least 8 characters", Toast.LENGTH_SHORT).show();
                    }
                } else{
                    Toast.makeText(patnlogin2.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}
