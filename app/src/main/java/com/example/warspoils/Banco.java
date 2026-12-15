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
                "tentativas INTEGER, " +
                "estrategia TEXT, " +
                "notas TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS bosses");
        onCreate(db);
    }

    private ContentValues toContentValues(Boss boss) {
        ContentValues valores = new ContentValues();
        valores.put("nome", boss.getNome());
        valores.put("dificuldade", boss.getDificuldade());
        valores.put("tentativas", boss.getTentativas());
        valores.put("estrategia", boss.getEstrategia());
        valores.put("notas", boss.getNotas());
        return valores;
    }

    private Boss cursorToBoss(Cursor cursor) {
        int id = cursor.getInt(0);
        String nome = cursor.getString(1);
        String dificuldade = cursor.getString(2);
        int tentativas = cursor.getInt(3);
        String estrategia = cursor.getString(4);
        String notas = cursor.getString(5);
        return new Boss(id, nome, dificuldade, tentativas, estrategia, notas);
    }

    public void inserirBoss(Boss boss) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.insert("bosses", null, toContentValues(boss));
        db.close();
    }

    public void atualizarBoss(Boss boss) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.update("bosses", toContentValues(boss), "id = ?", new String[]{String.valueOf(boss.getId())});
        db.close();
    }

    public Boss buscarPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM bosses WHERE id = ?", new String[]{String.valueOf(id)});
        Boss boss = null;
        if (cursor.moveToFirst()) {
            boss = cursorToBoss(cursor);
        }
        cursor.close();
        db.close();
        return boss;
    }

    public List<Boss> listarTodos() {
        List<Boss> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM bosses", null);

        if (cursor.moveToFirst()) {
            do {
                lista.add(cursorToBoss(cursor));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }

    public void excluirBoss(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("bosses", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}