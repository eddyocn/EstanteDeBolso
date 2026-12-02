package com.example.bibliotecapessoal.persistencia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.example.bibliotecapessoal.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO implements ILivroDAO {
    private final DbHelper helper;

    public LivroDAO(Context context) {
        helper = new DbHelper(context.getApplicationContext());
    }

    private ContentValues valoresDe(Livro livro) {
        ContentValues valores = new ContentValues();
        valores.put(DbHelper.COL_TITULO, livro.getTitulo());
        valores.put(DbHelper.COL_AUTOR, livro.getAutor());
        valores.put(DbHelper.COL_ANO, livro.getAno());
        valores.put(DbHelper.COL_LIDO, livro.isLido() ? 1 : 0);
        return valores;
    }

    @Override
    public boolean salvar(Livro livro) {
        try {
            SQLiteDatabase db = helper.getWritableDatabase();
            return db.insert(DbHelper.TABELA_LIVROS, null, valoresDe(livro)) != -1;
        } catch (SQLException exception) {
            return false;
        }
    }

    @Override
    public boolean atualizar(Livro livro) {
        try {
            SQLiteDatabase db = helper.getWritableDatabase();
            String[] args = {String.valueOf(livro.getId())};
            return db.update(DbHelper.TABELA_LIVROS, valoresDe(livro), DbHelper.COL_ID + "=?", args) > 0;
        } catch (SQLException exception) {
            return false;
        }
    }

    @Override
    public boolean excluir(Livro livro) {
        try {
            SQLiteDatabase db = helper.getWritableDatabase();
            String[] args = {String.valueOf(livro.getId())};
            return db.delete(DbHelper.TABELA_LIVROS, DbHelper.COL_ID + "=?", args) > 0;
        } catch (SQLException exception) {
            return false;
        }
    }

    @Override
    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        String[] colunas = {DbHelper.COL_ID, DbHelper.COL_TITULO, DbHelper.COL_AUTOR,
                DbHelper.COL_ANO, DbHelper.COL_LIDO};
        try (Cursor cursor = db.query(DbHelper.TABELA_LIVROS, colunas, null, null,
                null, null, DbHelper.COL_TITULO + " COLLATE NOCASE ASC")) {
            int id = cursor.getColumnIndexOrThrow(DbHelper.COL_ID);
            int titulo = cursor.getColumnIndexOrThrow(DbHelper.COL_TITULO);
            int autor = cursor.getColumnIndexOrThrow(DbHelper.COL_AUTOR);
            int ano = cursor.getColumnIndexOrThrow(DbHelper.COL_ANO);
            int lido = cursor.getColumnIndexOrThrow(DbHelper.COL_LIDO);
            while (cursor.moveToNext()) {
                livros.add(new Livro(cursor.getLong(id), cursor.getString(titulo),
                        cursor.getString(autor), cursor.getInt(ano), cursor.getInt(lido) == 1));
            }
        }
        return livros;
    }

    @Override
    public int contar(Boolean lido) {
        SQLiteDatabase db = helper.getReadableDatabase();
        String sql = "SELECT COUNT(*) FROM " + DbHelper.TABELA_LIVROS;
        String[] args = null;
        if (lido != null) {
            sql += " WHERE " + DbHelper.COL_LIDO + "=?";
            args = new String[]{lido ? "1" : "0"};
        }
        try (Cursor cursor = db.rawQuery(sql, args)) {
            return cursor.moveToFirst() ? cursor.getInt(0) : 0;
        }
    }
}
