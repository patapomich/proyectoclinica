package com.example.proyectoclinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    private List<Usuario> listaUsuarios;
    private OnUsuarioClickListener listener;

    // Interface para manejar clicks
    public interface OnUsuarioClickListener {
        void onUsuarioClick(Usuario usuario);
        void onUsuarioOptionsClick(Usuario usuario);
    }

    public UsuarioAdapter(List<Usuario> listaUsuarios, OnUsuarioClickListener listener) {
        this.listaUsuarios = listaUsuarios;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = listaUsuarios.get(position);
        String nombreCompleto = usuario.getNombre() + " " + usuario.getApellido();
        holder.tvUsuarioNombre.setText(nombreCompleto);
        holder.tvUsuarioCorreo.setText(usuario.getCorreo());

        if (usuario.getTelefono() != null && !usuario.getTelefono().isEmpty()) {
            holder.tvUsuarioTelefono.setText("Tel: " + usuario.getTelefono());
            holder.tvUsuarioTelefono.setVisibility(View.VISIBLE);
        } else {
            holder.tvUsuarioTelefono.setVisibility(View.GONE);
        }

        // Click en el item completo
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUsuarioClick(usuario);
            }
        });

        // Click en el botón de opciones
        holder.btnUsuarioOptions.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUsuarioOptionsClick(usuario);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }

    // Método para actualizar la lista
    public void actualizarLista(List<Usuario> nuevaLista) {
        this.listaUsuarios = nuevaLista;
        notifyDataSetChanged();
    }

    // ViewHolder
    static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView tvUsuarioNombre;
        TextView tvUsuarioCorreo;
        TextView tvUsuarioTelefono;
        ImageButton btnUsuarioOptions;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUsuarioNombre = itemView.findViewById(R.id.tvUsuarioNombre);
            tvUsuarioCorreo = itemView.findViewById(R.id.tvUsuarioCorreo);
            tvUsuarioTelefono = itemView.findViewById(R.id.tvUsuarioTelefono);
            btnUsuarioOptions = itemView.findViewById(R.id.btnUsuarioOptions);
        }
    }
}