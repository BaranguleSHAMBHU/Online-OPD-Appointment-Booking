package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class consultation extends AppCompatActivity {


    EditText text;
    Button btn;
    DatabaseReference book;

    DatabaseReference db;
    Button btn1;

    String docname,patname,token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultation);

        Intent i = getIntent();
        docname = i.getStringExtra("username");
        patname = i.getStringExtra("patname");
        Log.d("My Tag",docname);
        Log.d("My Tag",patname);

        text = findViewById(R.id.textlink);
        btn = findViewById(R.id.move);
        book = FirebaseDatabase.getInstance().getReference();
        btn1 = findViewById(R.id.sent);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse("https://meet.google.com"));
               startActivity(intent);

            }
        });



        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String str = text.getText().toString();
                if (str.equals("")) {
                    Toast.makeText(consultation.this, "Plz Enter The Link", Toast.LENGTH_SHORT).show();

                }else {
                    sendNotification("The link of your video consulation has been send.Join your video consultation now");
                    String s = "https://"+ str;
                    meethelper m = new meethelper(s,docname,patname);
                    book.child("meethelper").child(patname).child(docname).setValue(m);
                    Toast.makeText(consultation.this, "meet Link Sent", Toast.LENGTH_SHORT).show();

                    insertHistory();

                    db = FirebaseDatabase.getInstance().getReference("inclinic/"+docname);

                    db.child(patname).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                }

            }
        });

    }

    private void insertHistory() {
        db = FirebaseDatabase.getInstance().getReference("inclinic/"+docname);
        db.child(patname).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (task.isSuccessful()){
                    String patemail,patdate,pattime;
                    DataSnapshot data = task.getResult();
                    patemail = String.valueOf(data.child("email").getValue());
                    patdate = String.valueOf(data.child("date").getValue());
                    pattime = String.valueOf(data.child("time").getValue());

                    ConsultationHistory history = new ConsultationHistory(patname, patemail, patdate, pattime);
                    db = FirebaseDatabase.getInstance().getReference("history");
                    db.child(docname).child(patname).setValue(history);
                }
            }
        });

    }

    private void sendNotification(String msg) {
            FirebaseDatabase.getInstance().getReference("UserInfo").child(patname).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DataSnapshot> task) {
                    if (task.isSuccessful()){
                        if (task.getResult().exists()){
                            DataSnapshot data = task.getResult();
                            token = String.valueOf(data.child("FCMtoken").getValue());
                            try {
                                Log.d("Mytoken", token);
                                JSONObject jsonObject = new JSONObject();
                                JSONObject notificationObj = new JSONObject();
                                notificationObj.put("title", docname);
                                notificationObj.put("body", msg);

                                JSONObject jsonData = new JSONObject();
                                jsonData.put("userId", docname);

                                jsonObject.put("notification", notificationObj);
                                jsonObject.put("data", jsonData);
                                jsonObject.put("to", token);

                                callAPI(jsonObject);
                            }catch (Exception e){

                            }
                        }
                    }
                }
            });
    }

    void callAPI(JSONObject jsonObject){
        MediaType JSON = MediaType.get("application/json");
        OkHttpClient client = new OkHttpClient();
        String url = "https://fcm.googleapis.com/fcm/send";
        Log.d("Mytoken",url);
        RequestBody body = RequestBody.create(jsonObject.toString(),JSON);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .header("Authorization","Bearer AAAAXyvF4Yw:APA91bFws9XXQcC5p80BzOn2-_eP6s-lgIYZ3Pagw4rKZsu3P3gMGdbSOU9NlBdFdiC-ltNJTpXJ_Z3QqOwz4UAroBArjgZIWePUiHqBlwiwxEHhRsBRsbkj1UmWmgrmPgQniCaH_XDE")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.d("Failed","Failed");
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {

            }
        });
    }

}