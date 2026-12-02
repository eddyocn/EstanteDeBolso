package com.example.bibliotecapessoal;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.bibliotecapessoal.persistencia.LivroDAO;

public class ResumoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, 0);
            return insets;
        });
        NavegacaoMenu.configurar(this, R.id.nav_resumo);
    }

    @Override
    protected void onResume() {
        super.onResume();
        LivroDAO dao = new LivroDAO(this);
        ((TextView) findViewById(R.id.valorTotal)).setText(String.valueOf(dao.contar(null)));
        ((TextView) findViewById(R.id.valorLidos)).setText(String.valueOf(dao.contar(true)));
        ((TextView) findViewById(R.id.valorNaoLidos)).setText(String.valueOf(dao.contar(false)));
    }
}
