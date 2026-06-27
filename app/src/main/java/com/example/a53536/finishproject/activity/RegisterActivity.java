package com.example.a53536.finishproject.activity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.a53536.finishproject.R;

/**
 * Created by 53536 on 2021/5/17.
 */

public class RegisterActivity extends AppCompatActivity {
    SQLiteDatabase db;//声明数据库类型变量
    Button btn_register,btn_return;
    EditText et_usename,et_password,et_userID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_page);

        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);

        et_usename = (EditText) findViewById(R.id.et_usename);
        et_password = (EditText) findViewById(R.id.et_password);
        et_userID = (EditText) findViewById(R.id.et_userID);

        btn_register = (Button)findViewById(R.id.btn_register);
        btn_return = (Button)findViewById(R.id.btn_return);

        btn_return.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View source){
                Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                startActivity(intent);
            }
        });

        btn_register.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View source){
                String username = et_usename.getText().toString();
                String password = et_password.getText().toString();
                String userID = et_userID.getText().toString();

                insertData(db , username , password, userID);

            }
        });
    }
    private void insertData(SQLiteDatabase db, String username , String password,String userID ){
        Cursor cursor = db.rawQuery("select * from user_msg", null);
        int flag = 0;
        while(cursor.moveToNext()){
            if(username.equals(cursor.getString(1))){
                Toast.makeText(this,cursor.getString(1)+"已经注册过啦！",Toast.LENGTH_SHORT).show();
                flag = 1;
                break;
            }
        }
        if(flag==0){
            db.execSQL("insert into user_msg values(null , ? , ?, ?)", new String[]{username , password,userID});
            Toast.makeText(this,"注册成功",Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
            startActivity(intent);
        }
    }
    @Override
    //方法onDestroy用来关闭数据库的连接
    public void onDestroy(){
        super.onDestroy();
        if (db != null && db.isOpen()){
            db.close();
        }
    }
}
