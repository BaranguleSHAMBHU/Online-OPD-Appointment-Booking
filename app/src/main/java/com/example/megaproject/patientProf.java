package com.example.megaproject;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class patientProf extends AppCompatActivity {

    String username, emailaddress="", phonenumber="";
    TextView t1, t2, t3;
    DatabaseReference reference;
    FirebaseDatabase db;

    ImageView patpick;

    ActivityResultLauncher<Intent> imagePickLauncher;
    Uri selectedImageUri;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patientprof);

        imagePickLauncher =  registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK){
                        Intent data = result.getData();
                        if (data!= null && data.getData()!=null){
                            selectedImageUri = data.getData();
                            Glide.with(this).load(selectedImageUri).apply(RequestOptions.circleCropTransform()).into(patpick);
                            if (selectedImageUri!=null){
                                FirebaseStorage.getInstance().getReference().child("profilepics").child(username).putFile(selectedImageUri)
                                        .addOnCompleteListener(task -> {

                                        });
                            }
                        }
                    }
                });

        t1 = findViewById(R.id.textView7);
        t2 = findViewById(R.id.textView8);
        t3 = findViewById(R.id.textView9);
        patpick = findViewById(R.id.patpick);

        db = FirebaseDatabase.getInstance();
        reference = db.getReference("UserInfo");

        Intent intent = getIntent();
        username = intent.getStringExtra("patname");
        printData();

        patpick.setOnClickListener((view)-> {
            ImagePicker.with(this).cropSquare().compress(512).maxResultSize(512,512)
                    .createIntent(new Function1<Intent, Unit>() {
                        @Override
                        public Unit invoke(Intent intent) {
                            imagePickLauncher.launch(intent);
                            return null;
                        }
                    });

        });

    }

    private void printData() {

        reference.child(username).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if(task.isSuccessful()){
                    if (task.getResult().exists()){
                        DataSnapshot data = task.getResult();
                        emailaddress = String.valueOf(data.child("emailaddress").getValue());
                        phonenumber = String.valueOf(data.child("phonenumber").getValue());

                        FirebaseStorage.getInstance().getReference().child("profilepics").child(username).getDownloadUrl()
                                .addOnCompleteListener(task1 -> {
                                    if (task1.isSuccessful()){
                                        Uri uri = task1.getResult();
                                        Glide.with(patientProf.this).load(uri).apply(RequestOptions.circleCropTransform()).into(patpick);
                                    }
                                });


                        t1.setText(username);
                        t2.setText(phonenumber);
                        t3.setText(emailaddress);
                    }else{
                        Toast.makeText(patientProf.this,"Invalid credentials",Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(patientProf.this,"Invalid credentials",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}