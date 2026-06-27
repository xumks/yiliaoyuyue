package com.example.a53536.finishproject.activity;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.example.a53536.finishproject.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by 53536 on 2021/5/25.
 */

public class MyReservationActivity  extends AppCompatActivity implements View.OnClickListener{
    TextView username_tv,index_nav_tv,reservation_nav_tv,me_nav_tv;
    ListView reservation;
    SQLiteDatabase db;
    String username;
    Button outpatient_btn;
    LinearLayout ll_reservation,layout1,layout3;
    ImageButton imageButton1,imageButton3;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.my_reservation);

        ll_reservation = (LinearLayout) findViewById(R.id.ll_reservation);

        index_nav_tv = (TextView)findViewById(R.id.index_nav_tv);
        reservation_nav_tv = (TextView)findViewById(R.id.reservation_nav_tv);
        me_nav_tv = (TextView)findViewById(R.id.me_nav_tv);

        reservation_nav_tv.setTextColor(Color.parseColor("#008080"));
        index_nav_tv.setTextColor(Color.parseColor("#000000"));
        me_nav_tv.setTextColor(Color.parseColor("#000000"));

        imageButton1=(ImageButton)findViewById(R.id.imageButton1);
        imageButton3=(ImageButton)findViewById(R.id.imageButton3);

        Intent intent = this.getIntent();
        username = intent.getStringExtra("username");

        username_tv = (TextView) findViewById(R.id.username_tv);
        username_tv.setText("当前就诊人："+ username);

        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);
        Cursor cursor = db.rawQuery("select * from reservation", null);
        Cursor cursor2 = db.rawQuery("select * from vaccine", null);
        int count=cursor.getCount();
        int count2=cursor2.getCount();


        final String[] appointment_type = new String[count];
        final String[] appointment_name = new String[count];
        int i=0;
        while(cursor.moveToNext()){
            if(username.equals(cursor.getString(1))){
                appointment_type[i]=cursor.getString(2);
                appointment_name[i]=cursor.getString(3);
                i++;
            }
        }

        final String[] vaccine_name = new String[count2];
        final String[] vaccine_id = new String[count2];
        final String[] vaccine_time = new String[count2];
        final String[] vaccine_side = new String[count2];
        int j =0;
        while(cursor2.moveToNext()){
            if(username.equals(cursor2.getString(1))){
                vaccine_name[j]=cursor2.getString(2);
                vaccine_id[j]=cursor2.getString(3);
                vaccine_time[j]=cursor2.getString(4);
                vaccine_side[j]=cursor2.getString(5);
                j++;
            }
        }

        final List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
        for( int num = 0;num< i;num++){
            Map<String,Object> map =new HashMap<String,Object>();
            map.put("appointment_type",appointment_type[num]);
            map.put("appointment_name",appointment_name[num]);
            list.add(map);
        }

        final List<Map<String,Object>> list2 = new ArrayList<Map<String,Object>>();
        for(  int num = 0;num< j;num++){
            Map<String,Object> map =new HashMap<String,Object>();
            map.put("vaccine_name",vaccine_name[num]);
            map.put("vaccine_id",vaccine_id[num]);
            map.put("vaccine_time",vaccine_time[num]);
            map.put("vaccine_side",vaccine_side[num]);
            list2.add(map);
        }

        reservation = (ListView)findViewById(R.id.reservation);
        final SimpleAdapter adapter = new SimpleAdapter(this,list,R.layout.reservation_item,
                new String[]{"appointment_type","appointment_name"},new int[]{R.id.appointment_type,R.id.appointment_name});
        reservation.setAdapter(adapter);
        reservation.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                //                db.execSQL("create table if not exists user_order(_id integer primary key autoincrement," +
//                        "user_id text," +
//                        "appointment_type text," +
//                        "appointment_name text," +
//                        "price text)");
                ContentValues values = new ContentValues();
                values.put("date",System.currentTimeMillis()+"");
                values.put("appointment_type",appointment_type[i]);
                values.put("appointment_name",appointment_name[i]);
                values.put("price", "80");
                db.insert("user_order", null, values);
                String sql = "delete from reservation where appointment_name = '"+appointment_name[i]+"'";
                db.execSQL(sql);
                list.remove(i);
                adapter.notifyDataSetChanged();
            }
        });
        reservation.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, final int position, long id) {
//              左边类型
                String type = appointment_type[position];
                final String name = appointment_name[position];
                AlertDialog alertDialog = new AlertDialog.Builder(MyReservationActivity.this)
                        .setTitle("门诊预约")
                        .setMessage(type+":"+name)
                        .setIcon(R.mipmap.ic)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {//添加"Yes"按钮
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                            }
                        })
                        .setNegativeButton("取消预约", new DialogInterface.OnClickListener() {//添加取消
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                String sql = "delete from reservation where appointment_name = '"+name+"'";
                                db.execSQL(sql);
                                list.remove(position);
                                adapter.notifyDataSetChanged();
                            }
                        })
                        .create();
                alertDialog.show();
                return true;
            }
        });


        outpatient_btn = (Button)findViewById(R.id.outpatient_btn);
        outpatient_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View source){
                outpatient_btn.setTextColor(Color.parseColor("#008080"));
                ll_reservation.setVisibility(View.VISIBLE);
            }
        });

        layout1 = (LinearLayout)findViewById(R.id.layout1);
        layout3 = (LinearLayout)findViewById(R.id.layout3);

        imageButton1.setOnClickListener(this);
        imageButton3.setOnClickListener(this);

        layout1.setOnClickListener(this);
        layout3.setOnClickListener(this);

    }

    @Override
    public void onClick(View view){
        switch (view.getId()){
            case R.id.imageButton1:{
                Intent intent = new Intent(this,MainActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
            case R.id.imageButton3:{
                Intent intent = new Intent(this,UserMsgActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
            case R.id.layout1:{
                Intent intent = new Intent(this,MainActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
            case R.id.layout3:{
                Intent intent = new Intent(this,UserMsgActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
        }
    }
}
