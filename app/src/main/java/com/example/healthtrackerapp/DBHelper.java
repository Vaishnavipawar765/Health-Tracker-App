package com.example.healthtrackerapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(@Nullable Context context ) {
        super(context, "HealthDB",null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Health(id INTERGER PRIMARY KEY AUTOINCREMENT, title TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Health");
        onCreate(db);

    }
    public boolean insertNews(String title, String content){
        SQLiteDatabase db = this. getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("Title",title);

        long res = db.insert("Health", null,cv);
        return res !=1;
    }

    public Cursor getAllNews(){
        SQLiteDatabase db= this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM News ", null);
    }
}
