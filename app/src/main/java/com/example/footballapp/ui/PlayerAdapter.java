package com.example.footballapp.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballapp.R;
import com.example.footballapp.model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    private final List<Player> playerList = new ArrayList<>();
    private final Context context;

    public PlayerAdapter(Context context) {
        this.context = context;
    }

    public void setPlayerList(List<Player> newPlayerList) {
        playerList.clear();
        if (newPlayerList != null) {
            playerList.addAll(newPlayerList);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = playerList.get(position);
        holder.name.setText(player.getName());
        holder.position.setText(player.getPosition());
        holder.nationality.setText(player.getNationality());
    }

    @Override
    public int getItemCount() {
        return playerList.size();
    }

    public static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView position;
        TextView nationality;

        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textViewPlayerName);
            position = itemView.findViewById(R.id.textViewPlayerPosition);
            nationality = itemView.findViewById(R.id.textViewPlayerNationality);
        }
    }
}
