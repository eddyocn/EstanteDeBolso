package com.example.bibliotecapessoal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.bibliotecapessoal.R;
import com.example.bibliotecapessoal.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class AdapterLivro extends RecyclerView.Adapter<AdapterLivro.LivroViewHolder> {
    private final List<Livro> livros = new ArrayList<>();

    public void atualizarLista(List<Livro> novaLista) {
        livros.clear();
        livros.addAll(novaLista);
        notifyDataSetChanged();
    }

    public Livro getLivro(int position) {
        return livros.get(position);
    }

    @NonNull
    @Override
    public LivroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_livro, parent, false);
        return new LivroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LivroViewHolder holder, int position) {
        Livro livro = getLivro(position);
        holder.titulo.setText(livro.getTitulo());
        holder.autorAno.setText(holder.itemView.getContext().getString(
                R.string.autor_e_ano, livro.getAutor(), livro.getAno()));
        holder.status.setText(livro.isLido() ? R.string.status_lido : R.string.status_nao_lido);
        holder.status.setTextColor(ContextCompat.getColor(holder.itemView.getContext(),
                livro.isLido() ? R.color.status_lido_texto : R.color.status_nao_lido_texto));
        holder.status.setBackgroundResource(livro.isLido()
                ? R.drawable.bg_status_lido : R.drawable.bg_status_nao_lido);
    }

    @Override
    public int getItemCount() { return livros.size(); }

    static class LivroViewHolder extends RecyclerView.ViewHolder {
        final TextView titulo;
        final TextView autorAno;
        final TextView status;

        LivroViewHolder(@NonNull View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.textTituloLivro);
            autorAno = itemView.findViewById(R.id.textAutorAnoLivro);
            status = itemView.findViewById(R.id.textStatusLivro);
        }
    }
}
