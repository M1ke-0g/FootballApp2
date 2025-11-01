package com.example.footballapp.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.footballapp.R;
import com.example.footballapp.model.Competition;
import java.util.ArrayList;
import java.util.List;

public class CompetitionAdapter extends RecyclerView.Adapter<CompetitionAdapter.CompetitionViewHolder> {
    private final List<Competition> competitionList = new ArrayList<>();
    private final Context context;
    private final OnCompetitionClickListener listener;

    public interface OnCompetitionClickListener {
        void onCompetitionClick(Competition competition);
    }

    public CompetitionAdapter(Context context, OnCompetitionClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setCompetitionList(List<Competition> newCompetitionList) {
        CompetitionDiffCallback diffCallback = new CompetitionDiffCallback(this.competitionList, newCompetitionList);
        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(diffCallback);
        this.competitionList.clear();
        this.competitionList.addAll(newCompetitionList);
        diffResult.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public CompetitionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_competition, parent, false);
        return new CompetitionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CompetitionViewHolder holder, int position) {
        Competition competition = competitionList.get(position);

        holder.name.setText(competition.getName());
        holder.area.setText(competition.getArea().getName());

        // Cargar el emblema de la competencia
        Glide.with(context).load(competition.getEmblem()).into(holder.emblem);

        holder.itemView.setOnClickListener(v -> listener.onCompetitionClick(competition));
    }

    @Override
    public int getItemCount() {
        return competitionList.size();
    }

    public static class CompetitionViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView area;
        ImageView emblem;

        public CompetitionViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textViewCompetitionName);
            area = itemView.findViewById(R.id.textViewCompetitionArea);
            emblem = itemView.findViewById(R.id.imageViewEmblem);
        }
    }

    private static class CompetitionDiffCallback extends DiffUtil.Callback {
        private final List<Competition> oldList;
        private final List<Competition> newList;

        public CompetitionDiffCallback(List<Competition> oldList, List<Competition> newList) {
            this.oldList = oldList;
            this.newList = newList;
        }

        @Override
        public int getOldListSize() {
            return oldList.size();
        }

        @Override
        public int getNewListSize() {
            return newList.size();
        }

        @Override
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            return oldList.get(oldItemPosition).getId() == newList.get(newItemPosition).getId();
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return oldList.get(oldItemPosition).equals(newList.get(newItemPosition));
        }
    }
}
