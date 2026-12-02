package com.example.bibliotecapessoal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.bibliotecapessoal.model.Livro;
import com.example.bibliotecapessoal.persistencia.LivroDAO;
import java.util.Calendar;

public class CadastroLivroActivity extends AppCompatActivity {
    public static final String EXTRA_LIVRO = "livroSelecionado";
    private EditText titulo;
    private EditText autor;
    private EditText ano;
    private CheckBox lido;
    private Button salvar;
    private Livro livroAtual;
    private LivroDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_livro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, 0);
            return insets;
        });
        titulo = findViewById(R.id.editTitulo);
        autor = findViewById(R.id.editAutor);
        ano = findViewById(R.id.editAno);
        lido = findViewById(R.id.checkLido);
        salvar = findViewById(R.id.buttonSalvarLivro);
        TextView tituloTela = findViewById(R.id.textTituloCadastro);
        TextView subtituloTela = findViewById(R.id.textSubtituloCadastro);
        dao = new LivroDAO(this);
        livroAtual = obterLivroDaIntent();
        if (livroAtual != null) {
            titulo.setText(livroAtual.getTitulo());
            autor.setText(livroAtual.getAutor());
            ano.setText(String.valueOf(livroAtual.getAno()));
            lido.setChecked(livroAtual.isLido());
            salvar.setText(R.string.acao_atualizar);
            tituloTela.setText(R.string.titulo_edicao);
            subtituloTela.setText(R.string.subtitulo_edicao);
            NavegacaoMenu.configurar(this, R.id.nav_novo);
        } else {
            NavegacaoMenu.configurar(this, R.id.nav_novo);
        }
        salvar.setOnClickListener(view -> salvarLivro());
    }

    @SuppressWarnings("deprecation")
    private Livro obterLivroDaIntent() {
        Intent intent = getIntent();
        if (android.os.Build.VERSION.SDK_INT >= 33) return intent.getSerializableExtra(EXTRA_LIVRO, Livro.class);
        return (Livro) intent.getSerializableExtra(EXTRA_LIVRO);
    }

    private void salvarLivro() {
        titulo.setError(null);
        autor.setError(null);
        ano.setError(null);
        String tituloInformado = titulo.getText().toString().trim();
        String autorInformado = autor.getText().toString().trim();
        String anoInformado = ano.getText().toString().trim();
        boolean valido = true;
        if (tituloInformado.isEmpty()) {
            titulo.setError(getString(R.string.erro_titulo_obrigatorio));
            titulo.requestFocus();
            valido = false;
        }
        if (autorInformado.isEmpty()) {
            autor.setError(getString(R.string.erro_autor_obrigatorio));
            if (valido) autor.requestFocus();
            valido = false;
        }
        if (anoInformado.isEmpty()) {
            ano.setError(getString(R.string.erro_ano_obrigatorio));
            if (valido) ano.requestFocus();
            valido = false;
        }
        if (!valido) return;

        int anoInformadoNumero;
        try {
            anoInformadoNumero = Integer.parseInt(anoInformado);
        } catch (NumberFormatException exception) {
            ano.setError(getString(R.string.erro_ano_invalido));
            ano.requestFocus();
            return;
        }
        int anoAtual = Calendar.getInstance().get(Calendar.YEAR);
        if (anoInformadoNumero < 1450 || anoInformadoNumero > anoAtual) {
            ano.setError(getString(R.string.erro_ano_intervalo, anoAtual));
            ano.requestFocus();
            return;
        }

        Livro livro = livroAtual == null ? new Livro() : livroAtual;
        livro.setTitulo(tituloInformado);
        livro.setAutor(autorInformado);
        livro.setAno(anoInformadoNumero);
        livro.setLido(lido.isChecked());
        boolean sucesso = livroAtual == null ? dao.salvar(livro) : dao.atualizar(livro);
        if (sucesso) {
            Toast.makeText(this, livroAtual == null ? R.string.toast_cadastro_sucesso : R.string.toast_atualizacao_sucesso,
                    Toast.LENGTH_SHORT).show();
            NavegacaoMenu.irPara(this, new Intent(this, ListaLivrosActivity.class));
        } else {
            Toast.makeText(this, livroAtual == null ? R.string.toast_cadastro_erro : R.string.toast_atualizacao_erro,
                    Toast.LENGTH_SHORT).show();
        }
    }
}
