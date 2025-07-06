package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedDispatcher;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.example.megaproject.User;


import java.util.ArrayList;

public class patientcon extends AppCompatActivity implements ConsultListener{

    RecyclerView recyclerView;
    DatabaseReference database;
    TextView noappoint;
    ArrayList<meethelper> list;

    String docname,patname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.patientconsultation);
        docname = getIntent().getStringExtra("username");
        patname = getIntent().getStringExtra("patname");

        noappoint = findViewById(R.id.noappoint);


        Log.d("My Tag",patname);
        database = FirebaseDatabase.getInstance().getReference("meethelper/"+patname);
        recyclerView = findViewById(R.id.consultlist);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<meethelper>();
        MyAdapter3 myAdapter3;
        myAdapter3 = new MyAdapter3(this,list,this);
        recyclerView.setAdapter(myAdapter3);
        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()) {
                    noappoint.setVisibility(View.INVISIBLE);
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        meethelper user = dataSnapshot.getValue(meethelper.class);
                        list.add(user);
                    }
                    myAdapter3.notifyDataSetChanged();
                }else{
                        noappoint.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }

    @Override
    public void onItemClick(meethelper pat, int position) {
        docname = list.get(position).getDocname();
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("inclinic/"+patname);
        DatabaseReference db2 = FirebaseDatabase.getInstance().getReference();
        Query q = db.child("consult").child(docname);
        q.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String s = snapshot.child("cat").getValue(String.class);
                if (s.equals("video")) {
                    Query qu = db2.child("meethelper/"+patname);
                    qu.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            String l = snapshot.child(docname).child("link").getValue(String.class);
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(l));
                            startActivity(intent);
                            db2.child("meethelper/"+patname).child(docname).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if(task.isSuccessful()){

                                    }
                                }
                            });
                            db.child("doc").child(docname).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {

                                }
                            });
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }else{
                    Toast.makeText(patientcon.this, "you haven't registered for video appointment", Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
}