package com.ucenm.ucenmapp.database;



import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBaseHelper extends SQLiteOpenHelper
{



    private static final String DATABASE_NAME ="Clientes.db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_NAME = "Clientes";


    public DataBaseHelper(@Nullable Context context){
        super(context, DATABASE_NAME, null , DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase SQLiteDatabase) {
        //CREACION DE OBJETOS DDL
        String sqlquery = "CREATE TABLE " + TABLE_NAME + " ("
                + "ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nombre TEXT,"
                + "apellido TEXT,"
                + "edad INTEGER,"
                + "correo TEXT"
                + ")";
        SQLiteDatabase.execSQL(sqlquery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase SQLiteDatabase, int i, int i1) {
        SQLiteDatabase.execSQL("DROP TABLE IF EXISTS "+ TABLE_NAME);
        onCreate(SQLiteDatabase);

    }
}
