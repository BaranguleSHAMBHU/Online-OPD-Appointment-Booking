package com.example.megaproject;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter4 extends RecyclerView.Adapter<MyAdapter4.MyViewHolder4> {

    Context context;

    ArrayList<ConsultationHistory> list;

    private ConsultationListener select;

    public MyAdapter4(Context context, ArrayList<ConsultationHistory> list,ConsultationListener select) {
        this.context = context;
        this.list = list;
        this.select = select;
    }

    @NonNull
    @Override
    public MyViewHolder4 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_2,parent,false);
        return  new MyViewHolder4(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder4 holder, int position) {
        ConsultationHistory pat = list.get(position);
        holder.patname.setText(pat.getFirstName());
        holder.patemail.setText(pat.getEmail());
        holder.patdate.setText(pat.getDate());
        holder.pattime.setText(pat.getTime());
        holder.btnupload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                select.onItemClicked(list.get(position),position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder4  extends RecyclerView.ViewHolder{

        TextView patname, patemail, pattime, patdate;
        Button btnupload;

        public MyViewHolder4(@NonNull View itemView) {
            super(itemView);
            patname = itemView.findViewById(R.id.patname);
            patemail = itemView.findViewById(R.id.patemail);
            patdate = itemView.findViewById(R.id.patdate);
            pattime = itemView.findViewById(R.id.pattime);
            btnupload = itemView.findViewById(R.id.btnupload);
        }
    }

}
