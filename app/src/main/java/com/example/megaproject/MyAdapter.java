package com.example.megaproject;

import android.annotation.SuppressLint;
import android.content.Context;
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

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    Context context;

    ArrayList<DocInfo> list;

    private selectListener select;

    String cat;

    public MyAdapter(Context context, ArrayList<DocInfo> list,selectListener select,String cat) {
        this.context = context;
        this.list = list;
        this.select = select;
        this.cat = cat;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_docitem,parent,false);
        return  new MyViewHolder(v);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        if(cat.equals("list")){
            holder.cancel.setVisibility(View.VISIBLE);
        }else {
            holder.cancel.setVisibility(View.INVISIBLE);
        }
        DocInfo doc = list.get(position);
        holder.doctorname.setText(doc.getUsername());
        holder.doctoremail.setText(doc.getEmailaddress());
        holder.doctornumber.setText(doc.getPhonenumber());
        holder.doctoraddress.setText(doc.getAdreesss());
        if(cat.equals("list")){
            holder.cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    select.onItemClicked(list.get(position),position);
                }
            });
        }else {
            holder.cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    select.onItemClicked(list.get(position),position);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        TextView doctorname, doctoremail, doctornumber, doctoraddress;
        CardView cardView;
        Button cancel;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            doctorname = itemView.findViewById(R.id.doctorname);
            doctoremail = itemView.findViewById(R.id.doctoremail);
            doctornumber = itemView.findViewById(R.id.doctorphone);
            doctoraddress = itemView.findViewById(R.id.doctoraddress);
            cancel = itemView.findViewById(R.id.btncancel);
            cardView = itemView.findViewById(R.id.doccard);


        }
    }

}
