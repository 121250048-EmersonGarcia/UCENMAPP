package com.ucenm.ucenmapp.dao;

import com.ucenm.ucenmapp.models.Clientes;
import com.ucenm.ucenmapp.database.DataBaseHelper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;


public class ClientesDAO
{
    private DataBaseHelper dbhelper;

    public ClientesDAO(Context context)
    {
        dbhelper = new DataBaseHelper(context);
    }
    //CRUD
    //CREATE
    public long insertar(Clientes clientes)
    {
        SQLiteDatabase db = dbhelper.getWritableDatabase();
        ContentValues valores = new ContentValues();

        valores.put("nombre", clientes.getNombre());
        valores.put("apellido", clientes.getApellido());
        valores.put("edad", clientes.getEdad());
        valores.put("correo", clientes.getCorreo());


        long resultados = db.insert(DataBaseHelper.TABLE_NAME,null, valores);
        db.close();

        return resultados;
    }

    //LISTAR - READ
    public ArrayList<Clientes> listarclientes()
    {
        ArrayList<Clientes> lista = new ArrayList<>();
        SQLiteDatabase db = dbhelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM clientes", null);

        if (cursor.moveToFirst())
        {
            do {
                Clientes cliente = new Clientes();
                cliente.setId(cursor.getInt(0));
                cliente.setNombre(cursor.getString(1));
                cliente.setApellido(cursor.getString(2));
                cliente.setEdad(cursor.getInt(3));
                cliente.setCorreo(cursor.getString(4));


                lista.add(cliente);

            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

//udapte
    public int actualizar(Clientes clientes)
    {
        SQLiteDatabase db = dbhelper.getWritableDatabase();
        ContentValues valores = new ContentValues();

        valores.put("nombre", clientes.getNombre());
        valores.put("apellido", clientes.getApellido());
        valores.put("edad", clientes.getEdad());
        valores.put("correo", clientes.getCorreo());

        int resultado = db.update(DataBaseHelper.TABLE_NAME,
                valores,
                "id=?",
                new String[] {String.valueOf(clientes.getId())});
        db.close();
        return resultado;

    }
    public int eliminar(int id)
    {
        SQLiteDatabase db = dbhelper.getWritableDatabase();
        int filas = db.delete(DataBaseHelper.TABLE_NAME,
                "id=?",
                new String[]{String.valueOf(id)});
        db.close();
        return filas;

    }


    public ArrayList<Clientes> listarClientes() {
        ArrayList<Clientes> lista = new ArrayList<>();
        SQLiteDatabase db = dbhelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM clientes", null);

        if (cursor.moveToFirst())
        {
            do {
                Clientes cliente = new Clientes();
                cliente.setId(cursor.getInt(0));
                cliente.setNombre(cursor.getString(1));
                cliente.setApellido(cursor.getString(2));
                cliente.setEdad(cursor.getInt(3));
                cliente.setCorreo(cursor.getString(4));


                lista.add(cliente);

            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;

    }
}


