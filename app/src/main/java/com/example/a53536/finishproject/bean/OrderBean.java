package com.example.a53536.finishproject.bean;

public class OrderBean {
//        db.execSQL("create table if not exists user_order(_id integer primary key autoincrement," +
//                "user_id text," +
//                "appointment_type text," +
//                "appointment_name text," +
//                "date text," +
//                "price text)");
    private int _id;
    private String user_id;
    private String appointment_type;
    private String appointment_name;
    private String date;
    private String price;

    public OrderBean(int _id, String user_id, String appointment_type, String appointment_name, String date, String price) {
        this._id = _id;
        this.user_id = user_id;
        this.appointment_type = appointment_type;
        this.appointment_name = appointment_name;
        this.date = date;
        this.price = price;
    }

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getAppointment_type() {
        return appointment_type;
    }

    public void setAppointment_type(String appointment_type) {
        this.appointment_type = appointment_type;
    }

    public String getAppointment_name() {
        return appointment_name;
    }

    public void setAppointment_name(String appointment_name) {
        this.appointment_name = appointment_name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
