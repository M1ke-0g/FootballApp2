package com.example.footballapp.ui;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;

import com.example.footballapp.model.Player;

import java.util.List;

public class PlayerDiffCallback extends DiffUtil.Callback {

    private final List<Player> oldPlayerList;
    private final List<Player> newPlayerList;

    public PlayerDiffCallback(List<Player> oldPlayerList, List<Player> newPlayerList) {
        this.oldPlayerList = oldPlayerList;
        this.newPlayerList = newPlayerList;
    }

    @Override
    public int getOldListSize() {
        return oldPlayerList.size();
    }

    @Override
    public int getNewListSize() {
        return newPlayerList.size();
    }

    @Override
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        return oldPlayerList.get(oldItemPosition).getId() == newPlayerList.get(newItemPosition).getId();
    }

    @Override
    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        final Player oldPlayer = oldPlayerList.get(oldItemPosition);
        final Player newPlayer = newPlayerList.get(newItemPosition);

        return oldPlayer.getName().equals(newPlayer.getName()) &&
                oldPlayer.getPosition().equals(newPlayer.getPosition()) &&
                oldPlayer.getNationality().equals(newPlayer.getNationality());
    }

    @Nullable
    @Override
    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        return super.getChangePayload(oldItemPosition, newItemPosition);
    }
}
