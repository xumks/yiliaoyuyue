package com.example.a53536.finishproject.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.TextView;

import com.example.a53536.finishproject.R;
import com.example.a53536.finishproject.bean.User;

import java.util.ArrayList;
import java.util.List;

public class ManageActivity extends AppCompatActivity {
    private SQLiteDatabase db;
    private List<User> list = new ArrayList<>();
    private RecyclerView rvData;
    private UserAdapter adapter;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage);
        rvData = (RecyclerView) findViewById(R.id.rvData);
        rvData.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                outRect.bottom = 3;
            }
        });
        adapter = new UserAdapter();
        rvData.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));
        db = SQLiteDatabase.openOrCreateDatabase(this.getFilesDir()
                .toString() + "/user_msg.db3" , null);
        initData();
        rvData.setAdapter(adapter);
    }

    private void initData() {
        Cursor cursor = db.query("user_msg", null, null, null, null, null, null);
        list.clear();
        while (cursor.moveToNext()) {
            int _id = cursor.getInt(cursor.getColumnIndex("_id"));
            String username = cursor.getString(cursor.getColumnIndex("username"));
            String userId = cursor.getString(cursor.getColumnIndex("user_id"));
            list.add(new User(_id, username, userId));
            adapter.notifyDataSetChanged();
        }
    }

    class UserAdapter extends RecyclerView.Adapter<UserHolder> {

        @Override
        public UserHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            return new UserHolder(LayoutInflater.from(ManageActivity.this).inflate(R.layout.item_user, parent, false));
        }

        @Override
        public void onBindViewHolder(UserHolder holder, final int position) {
            holder.tvUserId.setText(list.get(position).getUserId());
            holder.tvUsername.setText(list.get(position).getUsername());
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
                    new AlertDialog.Builder(ManageActivity.this)
                            .setTitle("提示")
                            .setMessage("是否删除用户？")
                            .setPositiveButton("是", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    db.delete("user_msg", "_id=?", new String[]{list.get(position).getId() + ""});
                                    initData();
                                }
                            })
                            .setNegativeButton("否", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {

                                }
                            })
                            .show();
                    return true;
                }
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }
    }

    class UserHolder extends RecyclerView.ViewHolder {
        private TextView tvUserId,tvUsername;
        public UserHolder(View itemView) {
            super(itemView);
           tvUserId = itemView.findViewById(R.id.tvUserId);
           tvUsername = itemView.findViewById(R.id.tvUsername);
        }
    }

}
