package com.example.warspoils.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.widget.Toast;

import com.example.warspoils.model.Boss;

import java.util.ArrayList;
import java.util.List;


public class BossDAO {

    private static final String TAG = "BossDAO";

    private final BancoHelper dbHelper;
    private final Context context;

    public BossDAO(Context context) {
        this.context = context.getApplicationContext();
        this.dbHelper = new BancoHelper(this.context);
    }

    public void inserirBoss(Boss boss) {
        SQLiteDatabase db = null;
        try {
            db = dbHelper.getWritableDatabase();
            db.insertOrThrow("bosses", null, toContentValues(boss));
        } catch (Exception e) {
            handleError("Erro ao salvar o boss.", "Erro ao inserir boss no banco de dados", e);
        } finally {
            closeQuietly(null, db);
        }
    }

    public void atualizarBoss(Boss boss) {
        SQLiteDatabase db = null;
        try {
            db = dbHelper.getWritableDatabase();
            db.update("bosses", toContentValues(boss), "id = ?", new String[]{String.valueOf(boss.getId())});
        } catch (Exception e) {
            handleError("Erro ao atualizar o boss.", "Erro ao atualizar boss com id=" + boss.getId(), e);
        } finally {
            closeQuietly(null, db);
        }
    }

    public Boss buscarPorId(int id) {
        SQLiteDatabase db = null;
        Cursor cursor = null;
        Boss boss = null;
        try {
            db = dbHelper.getReadableDatabase();
            cursor = db.rawQuery("SELECT * FROM bosses WHERE id = ?", new String[]{String.valueOf(id)});
            if (cursor.moveToFirst()) {
                boss = cursorToBoss(cursor);
            }
        } catch (Exception e) {
            handleError("Erro ao carregar os dados do boss.", "Erro ao buscar boss com id=" + id, e);
        } finally {
            closeQuietly(cursor, db);
        }
        return boss;
    }

    public List<Boss> listarTodos() {
        List<Boss> lista = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;
        try {
            db = dbHelper.getReadableDatabase();
            cursor = db.rawQuery("SELECT * FROM bosses", null);
            if (cursor.moveToFirst()) {
                do {
                    lista.add(cursorToBoss(cursor));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            handleError("Erro ao carregar a lista de bosses.", "Erro ao listar bosses do banco de dados", e);
        } finally {
            closeQuietly(cursor, db);
        }
        return lista;
    }

    public void excluirBoss(int id) {
        SQLiteDatabase db = null;
        try {
            db = dbHelper.getWritableDatabase();
            db.delete("bosses", "id = ?", new String[]{String.valueOf(id)});
        } catch (Exception e) {
            handleError("Erro ao excluir o boss.", "Erro ao excluir boss com id=" + id, e);
        } finally {
            closeQuietly(null, db);
        }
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

    private void handleError(String mensagemUsuario, String detalheLog, Exception e) {
        Log.e(TAG, detalheLog, e);
        Toast.makeText(context, mensagemUsuario, Toast.LENGTH_SHORT).show();
    }

    private void closeQuietly(Cursor cursor, SQLiteDatabase db) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception e) {
                Log.e(TAG, "Erro ao fechar Cursor", e);
            }
        }
        if (db != null) {
            try {
                db.close();
            } catch (Exception e) {
                Log.e(TAG, "Erro ao fechar SQLiteDatabase", e);
            }
        }
    }
}
