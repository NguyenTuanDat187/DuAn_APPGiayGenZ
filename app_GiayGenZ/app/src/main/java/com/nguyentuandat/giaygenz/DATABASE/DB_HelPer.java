package com.nguyentuandat.giaygenz.DATABASE;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DB_HelPer extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "GiayGenz.db";
    private static final int DATABASE_VERSION = 2;
    private static DB_HelPer instance;

    // Table Account
    private static final String CREATE_TABLE_ACCOUNT = "CREATE TABLE Account (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "username TEXT NOT NULL, " +
            "password TEXT NOT NULL, " +
            "email TEXT UNIQUE NOT NULL, " +
            "phone TEXT, " +
            "address TEXT, " +
            "image TEXT, " +
            "fullname TEXT);";


    // Table Product
    private static final String CREATE_TABLE_PRODUCT = "CREATE TABLE Product (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT NOT NULL, " +
            "description TEXT, " +
            "price REAL NOT NULL, " +
            "image TEXT, " +
            "size INTEGER NOT NULL, " +
            "category TEXT NOT NULL);";

    // Table Bill (Đơn hàng)
    private static final String CREATE_TABLE_BILL = "CREATE TABLE Bill (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "created_date TEXT NOT NULL, " +
            "id_user INTEGER NOT NULL, " +
            "total_amount REAL NOT NULL, " +
            "address TEXT NOT NULL, " +
            "FOREIGN KEY(id_user) REFERENCES Account(id));";

    // Table BillDetail (Chi tiết đơn hàng)
    private static final String CREATE_TABLE_BILL_DETAIL = "CREATE TABLE BillDetail (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "id_product INTEGER NOT NULL, " +
            "id_bill INTEGER NOT NULL, " +
            "quantity INTEGER NOT NULL, " +
            "price REAL NOT NULL, " +
            "FOREIGN KEY(id_product) REFERENCES Product(id), " +
            "FOREIGN KEY(id_bill) REFERENCES Bill(id));";

    // Singleton Pattern
    public static synchronized DB_HelPer getInstance(Context context) {
        if (instance == null) {
            instance = new DB_HelPer(context);
        }
        return instance;
    }

    private DB_HelPer(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_ACCOUNT);
        db.execSQL(CREATE_TABLE_PRODUCT);
        db.execSQL(CREATE_TABLE_BILL);
        db.execSQL(CREATE_TABLE_BILL_DETAIL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Account");
        db.execSQL("DROP TABLE IF EXISTS Product");
        db.execSQL("DROP TABLE IF EXISTS Bill");
        db.execSQL("DROP TABLE IF EXISTS BillDetail");
        onCreate(db);
    }
}
