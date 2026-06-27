package com.example.a53536.finishproject.activity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.a53536.finishproject.R;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    TextView index_nav_tv,reservation_nav_tv,me_nav_tv;
    ImageButton btn_yuyue,reservation_btn,payment_btn,report_btn,examine_btn;
    ImageButton imageButton2,imageButton3;
    String username,medical_ID,userID;
    SQLiteDatabase db;
    LinearLayout layout1,layout2,layout3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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
        index_nav_tv = (TextView)findViewById(R.id.index_nav_tv);
        reservation_nav_tv = (TextView)findViewById(R.id.reservation_nav_tv);
        me_nav_tv = (TextView)findViewById(R.id.me_nav_tv);
        btn_yuyue = (ImageButton)findViewById(R.id.btn_yuyue);
        reservation_btn = (ImageButton)findViewById(R.id.reservation_btn);
        payment_btn = (ImageButton)findViewById(R.id.payment_btn);
        report_btn = (ImageButton)findViewById(R.id.report_btn);
        examine_btn = (ImageButton)findViewById(R.id.examine_btn);

        imageButton2=(ImageButton)findViewById(R.id.imageButton2);
        imageButton3=(ImageButton)findViewById(R.id.imageButton3);

        layout1 = (LinearLayout)findViewById(R.id.layout1);
        layout2 = (LinearLayout)findViewById(R.id.layout2);
        layout3 = (LinearLayout)findViewById(R.id.layout3);

        btn_yuyue.setOnClickListener(this);
        reservation_btn.setOnClickListener(this);
        payment_btn.setOnClickListener(this);
        report_btn.setOnClickListener(this);
        examine_btn.setOnClickListener(this);

        imageButton2.setOnClickListener(this);
        imageButton3.setOnClickListener(this);

        layout1.setOnClickListener(this);
        layout2.setOnClickListener(this);
        layout3.setOnClickListener(this);
    }
    @Override
    public void onClick(View view){
        switch (view.getId()){
            case R.id.btn_yuyue:{
                Intent intent = new Intent(this,AppointmentActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
            case R.id.reservation_btn:{
                Intent intent = new Intent(this,MyReservationActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
            case R.id.payment_btn:{
                Intent intent = new Intent(this,OrderRecordActivity.class);
                startActivity(intent);
                break;
            }
            case R.id.report_btn:{
                startActivity(new Intent(MainActivity.this,ReportDetailActivity.class));

                break;
            }
            case R.id.examine_btn:{
                Intent intent = new Intent(this,ExamineActivity.class);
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
            case R.id.imageButton3:{
                Intent intent = new Intent(this,UserMsgActivity.class);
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
            case R.id.layout3:{
                Intent intent = new Intent(this,UserMsgActivity.class);
                intent.putExtra("username",username);
                startActivity(intent);
                break;
            }
        }
    }
}
