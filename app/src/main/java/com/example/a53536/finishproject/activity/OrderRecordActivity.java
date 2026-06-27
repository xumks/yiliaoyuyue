package com.example.a53536.finishproject.activity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.a53536.finishproject.R;
import com.example.a53536.finishproject.bean.OrderBean;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderRecordActivity extends AppCompatActivity {
    private List<OrderBean> list = new ArrayList<>();
    private SQLiteDatabase db;
    private RecyclerView rvData;
    private OrderAdapter adapter;
//        db.execSQL("create table if not exists user_order(_id integer primary key autoincrement," +
//                "user_id text," +
//                "appointment_type text," +
//                "appointment_name text," +
//                "date text," +
//                "price text)");
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_record);
        rvData = (RecyclerView) findViewById(R.id.rvData);
        rvData.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        adapter = new OrderAdapter();
        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);
        Cursor cursor = db.query("user_order", null, null, null, null, null, null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndex("_id"));
            String user_id = cursor.getString(cursor.getColumnIndex("user_id"));
            String appointment_type = cursor.getString(cursor.getColumnIndex("appointment_type"));
            String appointment_name = cursor.getString(cursor.getColumnIndex("appointment_name"));
            String date = cursor.getString(cursor.getColumnIndex("date"));
            String price = cursor.getString(cursor.getColumnIndex("price"));
            list.add(new OrderBean(id, user_id, appointment_type, appointment_name, date, price));
        }
        rvData.setAdapter(adapter);
    }

    class OrderAdapter extends RecyclerView.Adapter<OrderHolder> {

        @Override
        public OrderHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            return new OrderHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order_record, parent, false));
        }

        @Override
        public void onBindViewHolder(OrderHolder holder, int position) {
            holder.tvName.setText(list.get(position).getAppointment_name());
            holder.tvType.setText(list.get(position).getAppointment_type());
            holder.tvPrice.setText("￥"+list.get(position).getPrice());
            Date date = new Date(Long.parseLong(list.get(position).getDate()));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = sdf.format(date);
            holder.tvDate.setText(formattedDateTime);
        }

        @Override
        public int getItemCount() {
            return list.size();
        }
    }

    class OrderHolder extends RecyclerView.ViewHolder {
        private TextView tvName,tvType,tvPrice,tvDate;
        public OrderHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvType = itemView.findViewById(R.id.tvType);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }

}
