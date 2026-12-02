package com.example.bibliotecapessoal.persistencia;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {
    public static final String NOME_BANCO = "estante_de_bolso.db";
    public static final int VERSAO_BANCO = 1;
    public static final String TABELA_LIVROS = "livros";
    public static final String COL_ID = "id";
    public static final String COL_TITULO = "titulo";
    public static final String COL_AUTOR = "autor";
    public static final String COL_ANO = "ano";
    public static final String COL_LIDO = "lido";
    public static final String COL_NOTA = "nota";

    public DbHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABELA_LIVROS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITULO + " TEXT NOT NULL, "
                + COL_AUTOR + " TEXT NOT NULL, "
                + COL_ANO + " INTEGER NOT NULL, "
                + COL_LIDO + " INTEGER NOT NULL DEFAULT 0 CHECK (" + COL_LIDO + " IN (0, 1))"
                + ");";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABELA_LIVROS + " ADD COLUMN " + COL_NOTA + " INTEGER");
        }
    }
}
