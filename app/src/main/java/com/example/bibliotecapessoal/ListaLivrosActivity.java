package com.example.bibliotecapessoal;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.bibliotecapessoal.adapter.AdapterLivro;
import com.example.bibliotecapessoal.model.Livro;
import com.example.bibliotecapessoal.persistencia.LivroDAO;

public class ListaLivrosActivity extends AppCompatActivity {
    private AdapterLivro adapter;
    private RecyclerView lista;
    private View estadoVazio;
    private LivroDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_livros);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, 0);
            return insets;
        });
        dao = new LivroDAO(this);
        lista = findViewById(R.id.recyclerLivros);
        estadoVazio = findViewById(R.id.emptyState);
        adapter = new AdapterLivro();
        lista.setLayoutManager(new LinearLayoutManager(this));
        lista.setHasFixedSize(true);
        lista.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        lista.setAdapter(adapter);
        lista.addOnItemTouchListener(new RecyclerItemClickListener(this, lista,
                new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        Livro livro = adapter.getLivro(position);
                        Intent intent = new Intent(ListaLivrosActivity.this, CadastroLivroActivity.class);
                        intent.putExtra(CadastroLivroActivity.EXTRA_LIVRO, livro);
                        NavegacaoMenu.irPara(ListaLivrosActivity.this, intent);
                    }

                    @Override
                    public void onLongItemClick(View view, int position) {
                        confirmarExclusao(adapter.getLivro(position));
                    }
                }));
        NavegacaoMenu.configurar(this, R.id.nav_livros);
    }

    private void confirmarExclusao(Livro livro) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_excluir_titulo)
                .setMessage(getString(R.string.dialog_excluir_mensagem, livro.getTitulo()))
                .setPositiveButton(R.string.acao_excluir, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (dao.excluir(livro)) {
                            Toast.makeText(ListaLivrosActivity.this, R.string.toast_exclusao_sucesso, Toast.LENGTH_SHORT).show();
                            carregarLivros();
                        } else {
                            Toast.makeText(ListaLivrosActivity.this, R.string.toast_exclusao_erro, Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton(R.string.acao_cancelar, null)
                .show();
    }

    private void carregarLivros() {
        java.util.List<Livro> livros = dao.listarTodos();
        adapter.atualizarLista(livros);
        estadoVazio.setVisibility(livros.isEmpty() ? View.VISIBLE : View.GONE);
        lista.setVisibility(livros.isEmpty() ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLivros();
    }
}
