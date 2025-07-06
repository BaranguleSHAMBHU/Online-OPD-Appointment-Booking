package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class bookinclinic extends AppCompatActivity implements PaymentResultListener {

    EditText firstName;
    TextView patientdate, patienttiem;
    EditText email;
    EditText number;
    RadioGroup r1;
    RadioButton rb1;

    Button bookappointment;

    MaterialTimePicker picker;

    DatePickerDialog.OnDateSetListener mDateListener;
    AlarmManager alarmManager;

    PendingIntent pendingIntent;

    Calendar calendar;


    String Username = "", emailaddress, phonenumber, docname, docemail, docphone, docaddress, token;
    String cat = "";

    DatabaseReference db;
    FirebaseDatabase firebaseDatabase;

    DatabaseReference bookinclinic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookinclinic);
        Checkout.preload(getApplicationContext());

        firstName = findViewById(R.id.firstname);
        email = findViewById(R.id.emailid);
        number = findViewById(R.id.mobilenumber);
        bookappointment = findViewById(R.id.book1);
        patientdate = findViewById(R.id.patientdate);
        patienttiem = findViewById(R.id.patienttime);
        r1 = findViewById(R.id.rg);
        createNotificationChannel();

        patienttiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                picker = new MaterialTimePicker.Builder()
                        .setTimeFormat(TimeFormat.CLOCK_12H)
                        .setHour(12)
                        .setMinute(0)
                        .setTitleText("Select a time")
                        .build();

                picker.show(getSupportFragmentManager(),"doctorx");

                picker.addOnPositiveButtonClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String formattedHour = String.format("%02d", picker.getHour() > 12 ? picker.getHour() - 12 : picker.getHour());
                        String formattedMinute = String.format("%02d", picker.getMinute());
                        String formattedTime = formattedHour + " : " + formattedMinute + " " + (picker.getHour() >= 12 ? "PM" : "AM");

                        patienttiem.setText(formattedTime);


                        calendar = Calendar.getInstance();
                        calendar.set(Calendar.HOUR_OF_DAY,picker.getHour());
                        calendar.set(Calendar.MINUTE,picker.getMinute());
                        calendar.set(Calendar.SECOND,0);
                        calendar.set(Calendar.MILLISECOND,0);
                    }
                });
            }
        });

        patientdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        bookinclinic.this,
                        android.R.style.Theme_DeviceDefault_Light_Dialog_NoActionBar,
                        mDateListener,
                        year, month, day);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.WHITE));
                dialog.show();
            }
        });

        mDateListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month + 1;
                String date = day + "/" + month + "/" + year;
                patientdate.setText(date);
            }
        };

        firebaseDatabase = FirebaseDatabase.getInstance();
        db = firebaseDatabase.getReference("UserInfo");

        Intent intent = getIntent();
        Username = intent.getStringExtra("patname");
        docname = intent.getStringExtra("docname");
        printData();

        bookinclinic = FirebaseDatabase.getInstance().getReference("inclinic");
        bookappointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertdata();
            }
        });

    }

    private void printData() {

        db.child(Username).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (task.isSuccessful()) {
                    if (task.getResult().exists()) {
                        DataSnapshot data = task.getResult();
                        emailaddress = String.valueOf(data.child("emailaddress").getValue());
                        phonenumber = String.valueOf(data.child("phonenumber").getValue());

                        firstName.setText(Username);
                        email.setText(emailaddress);
                        number.setText(phonenumber);
                    }
                }
            }
        });
    }

    private void insertdata() {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("DocInfo");
        db.child(docname).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (task.isSuccessful()) {
                    if (task.getResult().exists()) {
                        DataSnapshot data = task.getResult();
                        docemail = String.valueOf(data.child("emailaddress").getValue());
                        docphone = String.valueOf(data.child("phonenumber").getValue());
                        docaddress = String.valueOf(data.child("adreesss").getValue());

                        String name = firstName.getText().toString();
                        String emailid = email.getText().toString();
                        String pnumber = number.getText().toString();
                        String patdate = patientdate.getText().toString();
                        String pattime = patienttiem.getText().toString();
                        if (patdate.equals("PICK A DATE") || pattime.equals("PICK A TIME")) {
                            Toast.makeText(bookinclinic.this, "The date or time can not be empty", Toast.LENGTH_SHORT).show();
                        } else {
                            DatabaseReference db2 = FirebaseDatabase.getInstance().getReference("inclinic/"+docname);
                            Query query = db2.orderByChild("date").equalTo(patdate);

                            query.addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if (snapshot.exists()) {
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                            String appointmentTime = dataSnapshot.child("time").getValue(String.class);
                                            if (appointmentTime.equals(pattime)) {
                                                Toast.makeText(bookinclinic.this,"The date or time is already booked please select another date or time",Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    }
                                    else{
                                        int id = r1.getCheckedRadioButtonId();
                                        rb1 = findViewById(id);
                                        if (id == -1) {
                                            Toast.makeText(bookinclinic.this, "appointment category is not selected", Toast.LENGTH_SHORT).show();

                                        } else {
                                            cat = rb1.getText().toString();
                                            if (cat.equals("inclinic")) {
                                                inclinic inclinic = new inclinic(name, emailid, pnumber, cat, patdate, pattime);
                                                DocInfo doc = new DocInfo();
                                                doc.setUsername(docname);
                                                doc.setAdreesss(docaddress);
                                                doc.setEmailaddress(docemail);
                                                doc.setPhonenumber(docphone);
                                                bookinclinic.child(name).child("doc").child(docname).setValue(doc);
                                                bookinclinic.child(name).child("consult").child(docname).setValue(inclinic);
                                                bookinclinic.child(docname).child(name).setValue(inclinic);
                                                Toast.makeText(bookinclinic.this, "Appointment Booked", Toast.LENGTH_SHORT).show();
                                                sendNotification(Username + " has booked a " + cat + " appointment");

                                            } else if (cat.equals("video")) {
                                                makePayment();
                                            }
                                        }
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {

                                }
                            });
                            setAlarm();
                        }
                    }
                }
            }
        });
    }

    private void makePayment() {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_jVJlRY22BEf8O2");

        checkout.setImage(R.drawable.icon1);

        /**
         * Reference to current activity
         */
        final Activity activity = this;

        /**
         * Pass your payment options to the Razorpay Checkout as a JSONObject
         */
        try {
            JSONObject options = new JSONObject();

            options.put("name", "DoctorX");
            options.put("description", "Reference No. #123456");
            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.jpg");
            // options.put("order_id", "order_DBJOWzybf0sJbb");//from response of step 3.
            options.put("theme.color", "#3399cc");
            options.put("currency", "INR");
            options.put("amount", "50000");//pass amount in currency subunits
            options.put("prefill.email", "jadhavsanyog.400@gmail.com");
            options.put("prefill.contact","8767556478");
            JSONObject retryObj = new JSONObject();
            retryObj.put("enabled", true);
            retryObj.put("max_count", 4);
            options.put("retry", retryObj);

            checkout.open(activity, options);

        } catch(Exception e) {
            Log.e("TAG", "Error in starting Razorpay Checkout", e);
        }
    }

    @Override
    public void onPaymentSuccess(String s) {
        String name = firstName.getText().toString();
        String emailid = email.getText().toString();
        String pnumber = number.getText().toString();
        String patdate = patientdate.getText().toString();
        String cat = "video";
        String pattime = patienttiem.getText().toString();

        inclinic inclinic = new inclinic(name, emailid, pnumber, cat, patdate, pattime);
        DocInfo doc = new DocInfo();
        doc.setUsername(docname);
        doc.setAdreesss(docaddress);
        doc.setEmailaddress(docemail);
        doc.setPhonenumber(docphone);
        bookinclinic.child(name).child("doc").child(docname).setValue(doc);
        bookinclinic.child(name).child("consult").child(docname).setValue(inclinic);
        bookinclinic.child(docname).child(name).setValue(inclinic);
        Toast.makeText(bookinclinic.this, "Appointment Booked", Toast.LENGTH_SHORT).show();
        sendNotification(Username + " has booked a " + cat + " appointment");
    }

    @Override
    public void onPaymentError(int i, String s) {
        Toast.makeText(this, "Payment Failed Cause: "+s, Toast.LENGTH_SHORT).show();
    }

    private void sendNotification(String msg) {
        FirebaseDatabase.getInstance().getReference("DocInfo").child(docname).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (task.isSuccessful()) {
                    if (task.getResult().exists()) {
                        DataSnapshot data = task.getResult();
                        token = String.valueOf(data.child("FCMtoken").getValue());
                        try {
                            JSONObject jsonObject = new JSONObject();
                            JSONObject notificationObj = new JSONObject();
                            notificationObj.put("title", Username);
                            notificationObj.put("body", msg);

                            JSONObject jsonData = new JSONObject();
                            jsonData.put("userId", docname);

                            jsonObject.put("notification", notificationObj);
                            jsonObject.put("data", jsonData);
                            jsonObject.put("to", token);

                            callAPI(jsonObject);
                        } catch (Exception e) {

                        }
                    }
                }
            }
        });
    }

    void callAPI(JSONObject jsonObject) {
        MediaType JSON = MediaType.get("application/json");
        OkHttpClient client = new OkHttpClient();
        String url = "https://fcm.googleapis.com/fcm/send";
        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .header("Authorization", "Bearer AAAAXyvF4Yw:APA91bFws9XXQcC5p80BzOn2-_eP6s-lgIYZ3Pagw4rKZsu3P3gMGdbSOU9NlBdFdiC-ltNJTpXJ_Z3QqOwz4UAroBArjgZIWePUiHqBlwiwxEHhRsBRsbkj1UmWmgrmPgQniCaH_XDE")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.d("Failed", "Failed");
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {

            }
        });
    }

    private void createNotificationChannel() {
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            CharSequence name = "doctorxRemainderChannel";
            String desciption = "Channel for doctor appointment";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel("doctorx",name,importance);
            channel.setDescription(desciption);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }

    private void setAlarm() {
        alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this,DoctorNotificationReceiver.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        } else {
            pendingIntent = PendingIntent.getBroadcast(this, 0, intent, 0);
        }
        alarmManager.setInexactRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),
                AlarmManager.INTERVAL_DAY,pendingIntent);
    }
}


