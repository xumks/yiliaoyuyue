package com.example.a53536.finishproject.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.example.a53536.finishproject.LetfAdapter;
import com.example.a53536.finishproject.MyContent;
import com.example.a53536.finishproject.R;
import com.example.a53536.finishproject.RightAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by 53536 on 2021/5/23.
 */

public class AppointmentActivity extends AppCompatActivity {
    ListView lv_left,lv_right;
    List<String> listType;
    List<MyContent> content;
    SQLiteDatabase db;//声明数据库类型变量
    String username;
    LetfAdapter letfAdapter;
    //  内容适配器
    RightAdapter rightAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.appointment_page);

        Intent intent = this.getIntent();
        username = intent.getStringExtra("username");

        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);

        initView();
        myOnclick();
    }
    private void initView() {
        lv_left = (ListView)findViewById(R.id.lv_left);
        lv_right = (ListView)findViewById(R.id.lv_right);

//      绑定类型
        listType = getDataType();
        letfAdapter = new LetfAdapter(listType,AppointmentActivity.this);
        lv_left.setAdapter(letfAdapter);

//      绑定内容
        content = getData();
        rightAdapter = new RightAdapter(content,AppointmentActivity.this);
        lv_right.setAdapter(rightAdapter);
    }
    private void myOnclick() {
//      类型listView的条目点击事件，定位右边列表
        lv_left.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//              左边类型
                String typeT=listType.get(position);
                for(int i = 0; i < content.size(); i++) {
//                 右边类型
                    String type=content.get(i).type;
                    if(typeT.equals(type)) {
//                     把定位listView的位置
                        lv_right.setSelection(i);
                        return;
                    }
                }
            }
        });
        lv_right.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
//              左边类型
                final MyContent contentT=content.get(position);
                AlertDialog alertDialog = new AlertDialog.Builder(AppointmentActivity.this)
                        .setTitle("确认预约")
                        .setMessage("确认预约"+contentT.type+"的"+contentT.name+"吗？")
                        .setIcon(R.mipmap.ic)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {//添加"Yes"按钮
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {

                                    insertData(db , username , contentT.type, contentT.name);

                            }
                        })
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {//添加取消
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                            }
                        })
                        .create();
                alertDialog.show();

            }
        });
    }

    private void insertData(SQLiteDatabase db, String username ,
                            String appointment_type,String appointment_name ){
        Cursor cursor = db.rawQuery("select * from reservation", null);
        int flag = 0;
        while(cursor.moveToNext()){
            if(appointment_name.equals(cursor.getString(3))&&username.equals(cursor.getString(1))){
                Toast.makeText(this,cursor.getString(3)+"已经预约过啦！",Toast.LENGTH_SHORT).show();
                flag = 1;
                break;
            }
        }
        if(flag==0){
            db.execSQL("insert into reservation values(null , ? , ?, ?)",
                    new String[]{username,appointment_type,appointment_name});
            Toast.makeText(this,"预约成功",Toast.LENGTH_SHORT).show();
        }

    }
    private List<MyContent> getData(){
        List<MyContent>list = new ArrayList<>();
        MyContent myContent = new MyContent();

        myContent.type="内科";
        myContent.name="心血管内科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="呼吸与危重症医学科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="消化内科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="神经内科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="肾脏病内科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="内分泌科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="内科";
        myContent.name="老年病科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="胃肠外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="肝胆胰外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="脊柱外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="创伤骨科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="整形外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="神经外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="外科";
        myContent.name="心胸外科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="妇产科";
        myContent.name="妇科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="妇产科";
        myContent.name="高危产科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="妇产科";
        myContent.name="普通产科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="妇产科";
        myContent.name="盆底康复门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="儿科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="小儿呼吸门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="小儿消化门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="小儿内分泌门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="小儿肾脏门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="儿科";
        myContent.name="小儿神经门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="眼科";
        myContent.name="眼科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="眼科";
        myContent.name="儿童眼科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="耳鼻咽喉科";
        myContent.name="耳鼻咽喉科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="耳鼻咽喉科";
        myContent.name="治疗室（耳鼻咽喉科）";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="口腔科";
        myContent.name="拔牙门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="口腔科";
        myContent.name="补牙门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="口腔科";
        myContent.name="治疗门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="口腔科";
        myContent.name="镶牙门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="口腔科";
        myContent.name="矫正门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="皮肤科";
        myContent.name="皮肤性病科门诊";
        list.add(myContent);
        myContent = new MyContent();

        myContent.type="精神科";
        myContent.name="精神（心理）门诊";
        list.add(myContent);

        return list;
    }
    private List<String> getDataType(){
        List<String>list = new ArrayList<>();
        list.add("内科");
        list.add("外科");
        list.add("妇产科");
        list.add("儿科");
        list.add("眼科");
        list.add("耳鼻咽喉科");
        list.add("口腔科");
        list.add("皮肤科");
        list.add("精神科");
        return list;
    }

}
