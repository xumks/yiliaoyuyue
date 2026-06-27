package com.example.a53536.finishproject.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.a53536.finishproject.R;

/**
 * Created by 53536 on 2021/5/30.
 */

public class UserMsgActivity extends AppCompatActivity implements View.OnClickListener{
    TextView tv_username,tv_medical_ID,tv_userID,index_nav_tv,reservation_nav_tv,me_nav_tv;
    TextView id2,id3;
    String username,medical_ID,userID;
    SQLiteDatabase db;
    ImageButton imageButton1,imageButton2;
    LinearLayout layout1,layout2;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.usermsg_page);

        Intent intent = this.getIntent();
        username = intent.getStringExtra("username");

        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);
        Cursor cursor = db.rawQuery("select * from user_msg", null);
        while(cursor.moveToNext()){
            if(username.equals(cursor.getString(1))){
                medical_ID=cursor.getString(0);
                userID=cursor.getString(3);
                break;
            }
        }

        tv_username = (TextView)findViewById(R.id.username);
        tv_medical_ID = (TextView)findViewById(R.id.medical_ID);
        tv_userID = (TextView)findViewById(R.id.user_id);
        index_nav_tv = (TextView)findViewById(R.id.index_nav_tv);
        reservation_nav_tv = (TextView)findViewById(R.id.reservation_nav_tv);
        me_nav_tv = (TextView)findViewById(R.id.me_nav_tv);

        reservation_nav_tv.setTextColor(Color.parseColor("#000000"));
        index_nav_tv.setTextColor(Color.parseColor("#000000"));
        me_nav_tv.setTextColor(Color.parseColor("#008080"));

        tv_username.setText(username);
        tv_medical_ID.setText("就诊ID：" + medical_ID);
        tv_userID.setText("身份证："+ userID);

        imageButton1=(ImageButton)findViewById(R.id.imageButton1);
        imageButton2=(ImageButton)findViewById(R.id.imageButton2);

        id3 = (TextView)findViewById(R.id.id3);

        id3.setOnClickListener(this);

        layout1 = (LinearLayout)findViewById(R.id.layout1);
        layout2 = (LinearLayout)findViewById(R.id.layout2);

        layout1.setOnClickListener(this);
        layout2.setOnClickListener(this);

        imageButton1.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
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
            case R.id.imageButton2:{
                Intent intent = new Intent(this,MyReservationActivity.class);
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
            case R.id.layout2:{
                Intent intent = new Intent(this,MyReservationActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }

            case R.id.id3:{
                Intent intent = new Intent(this,LoginActivity.class);
                startActivity(intent);
                finish();
                break;
            }

        }
    }
}
