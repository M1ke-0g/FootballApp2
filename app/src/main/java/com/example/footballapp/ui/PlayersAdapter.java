package com.example.footballapp.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballapp.R;
import com.example.footballapp.model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayersAdapter extends RecyclerView.Adapter<PlayersAdapter.PlayerViewHolder> {
    private final List<Player> playerList = new ArrayList<>();
    private final Context context;

    public PlayersAdapter(Context context) {
        this.context = context;
    }

    public void setPlayerList(List<Player> newPlayerList) {
        final PlayerDiffCallback diffCallback = new PlayerDiffCallback(this.playerList, newPlayerList != null ? newPlayerList : new ArrayList<>());
        final DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(diffCallback);
        this.playerList.clear();
        if (newPlayerList != null) {
            this.playerList.addAll(newPlayerList);
        }
        diffResult.dispatchUpdatesTo(this);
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
        if (player != null) {
            holder.playerName.setText(player.getName());
            holder.playerPosition.setText(player.getPosition());
            holder.playerNationality.setText(player.getNationality());
        }
    }

    @Override
    public int getItemCount() {
        return playerList != null ? playerList.size() : 0;
    }

    public static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView playerName;
        TextView playerPosition;
        TextView playerNationality;

        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            playerName = itemView.findViewById(R.id.textViewPlayerName);
            playerPosition = itemView.findViewById(R.id.textViewPlayerPosition);
            playerNationality = itemView.findViewById(R.id.textViewPlayerNationality);
        }
    }
}
