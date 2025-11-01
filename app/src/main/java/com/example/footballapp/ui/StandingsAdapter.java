package com.example.footballapp.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.footballapp.R;
import com.example.footballapp.model.Standing;
import java.util.ArrayList;
import java.util.List;

public class StandingsAdapter extends RecyclerView.Adapter<StandingsAdapter.StandingViewHolder> {
    private List<Standing> standings = new ArrayList<>();
    private final Context context;

    public StandingsAdapter(Context context) {
        this.context = context;
    }

    public void setStandings(List<Standing> newStandings) {
        this.standings.clear();
        if (newStandings != null) {
            this.standings.addAll(newStandings);
        }
        notifyDataSetChanged(); // For simplicity in this example
    }

    @NonNull
    @Override
    public StandingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_standing, parent, false);
        return new StandingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StandingViewHolder holder, int position) {
        Standing standing = standings.get(position);
        holder.position.setText(String.valueOf(standing.getPosition()));
        holder.teamName.setText(standing.getTeam().getName());
        holder.points.setText(String.valueOf(standing.getPoints()));

        Glide.with(context)
                .load(standing.getTeam().getCrest())
                .placeholder(R.drawable.ic_placeholder)
                .into(holder.teamCrest);
    }

    @Override
    public int getItemCount() {
        return standings.size();
    }

    public static class StandingViewHolder extends RecyclerView.ViewHolder {
        TextView position;
        ImageView teamCrest;
        TextView teamName;
        TextView points;

        public StandingViewHolder(@NonNull View itemView) {
            super(itemView);
            position = itemView.findViewById(R.id.textViewPosition);
            teamCrest = itemView.findViewById(R.id.imageViewTeamCrest);
            teamName = itemView.findViewById(R.id.textViewTeamName);
            points = itemView.findViewById(R.id.textViewPoints);
        }
    }
}
