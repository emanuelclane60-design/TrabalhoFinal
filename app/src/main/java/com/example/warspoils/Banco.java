package com.example.warspoils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class Banco extends SQLiteOpenHelper {
    private static final String NOME_BANCO = "trophy_room.db";
    private static final int VERSAO_BANCO = 1;
    public Banco(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE bosses (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "dificuldade TEXT, " +
                "tentativas INTEGER)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS bosses");
        onCreate(db);
    }

    //Salva as informações do boss
    public void inserirBoss(Boss boss) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nome", boss.getNome());
        valores.put("dificuldade", boss.getDificuldade());
        valores.put("tentativas", boss.getTentativas());

        db.insert("bosses", null, valores);
        db.close();
    }

    //Array para usar na lista dos bosses
    public List<Boss> listarTodos() {
        List<Boss> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM bosses", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String nome = cursor.getString(1);
                String dificuldade = cursor.getString(2);
                int tentativas = cursor.getInt(3);

                lista.add(new Boss(id, nome, dificuldade, tentativas));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}