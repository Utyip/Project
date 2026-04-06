package com.example.projrct2.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.CrewViewHolder> {

    public static final String PAGE_QUARTERS = "quarters";
    public static final String PAGE_MISSION = "mission";
    public static final String PAGE_MEDBAY = "medbay";
    public static final String PAGE_TRAINING = "training";

    private List<CrewMember> crewList;
    private Set<CrewMember> selectedMembers = new HashSet<>();
    private String pageType = PAGE_QUARTERS;
    private int maxSelection = -1;

    public CrewAdapter(List<CrewMember> crewList) {
        this.crewList = crewList;
    }

    public void setPageType(String pageType) {
        this.pageType = pageType;
        notifyDataSetChanged();
    }

    public void setMaxSelection(int maxSelection) {
        this.maxSelection = maxSelection;
    }

    @NonNull
    @Override
    public CrewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_crew_member, parent, false);
        return new CrewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CrewViewHolder holder, int position) {
        CrewMember member = crewList.get(position);
        holder.tvName.setText(member.getName());
        holder.tvSpecialization.setText("Class: " + member.getSpecialization());
        holder.tvStats.setText(String.format("HP: %.0f/%.0f | Energy: %.0f/%.0f",
                member.getHp(), member.getMaxHP(), member.getEnergy(), member.getMaxEnergy()));

        // Reset visibility
        holder.cbSelect.setVisibility(View.GONE);
        holder.llProgressSection.setVisibility(View.GONE);
        holder.tvDetailedStats.setVisibility(View.GONE);

        int totalMissions = MissonControl.getTotalColonyMissions();

        if (PAGE_QUARTERS.equals(pageType) || PAGE_MISSION.equals(pageType)) {
            holder.cbSelect.setVisibility(View.VISIBLE);
            holder.cbSelect.setOnCheckedChangeListener(null);
            holder.cbSelect.setChecked(selectedMembers.contains(member));

            holder.cbSelect.setOnClickListener(v -> {
                boolean isChecked = holder.cbSelect.isChecked();
                if (isChecked) {
                    if (maxSelection > 0 && selectedMembers.size() >= maxSelection) {
                        holder.cbSelect.setChecked(false);
                        Toast.makeText(v.getContext(), "Limit reached! Only " + maxSelection + " can be selected.", Toast.LENGTH_SHORT).show();
                    } else {
                        selectedMembers.add(member);
                    }
                } else {
                    selectedMembers.remove(member);
                }
            });
        } else if (PAGE_MEDBAY.equals(pageType)) {
            holder.llProgressSection.setVisibility(View.VISIBLE);
            int remaining = member.getPause() - totalMissions;
            holder.tvStatusMessage.setText("Healed in " + Math.max(0, remaining) + " rounds");
            
            // Progress logic: Let's assume a fixed duration of 2 for now as seen in Storage.java
            // If we want a dynamic one, we'd need to store the start mission count.
            // For now, let's show progress based on remaining/2 (assuming 2 is duration)
            int progress = (remaining <= 0) ? 100 : (int) (( (2.0 - remaining) / 2.0) * 100);
            holder.pbTaskProgress.setProgress(Math.max(0, Math.min(100, progress)));
            
            holder.tvStats.setText("New Max HP: " + (member.getMaxHP() - 8)); // Showing what it will be after penalty
        } else if (PAGE_TRAINING.equals(pageType)) {
            holder.llProgressSection.setVisibility(View.VISIBLE);
            holder.tvDetailedStats.setVisibility(View.VISIBLE);
            int remaining = member.getPause() - totalMissions;
            holder.tvStatusMessage.setText("Trained in " + Math.max(0, remaining) + " rounds");
            
            int progress = (remaining <= 0) ? 100 : (int) (( (2.0 - remaining) / 2.0) * 100);
            holder.pbTaskProgress.setProgress(Math.max(0, Math.min(100, progress)));
            
            holder.tvDetailedStats.setText("Exp: " + member.getExperienceLevel() + " -> " + (member.getExperienceLevel() + 10));
        }
    }

    @Override
    public int getItemCount() {
        return crewList != null ? crewList.size() : 0;
    }

    public List<CrewMember> getSelectedMembers() {
        return new ArrayList<>(selectedMembers);
    }

    public static class CrewViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvStats, tvSpecialization, tvStatusMessage, tvDetailedStats;
        CheckBox cbSelect;
        ProgressBar pbTaskProgress;
        View llProgressSection;

        public CrewViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvStats = itemView.findViewById(R.id.tvStats);
            tvSpecialization = itemView.findViewById(R.id.tvSpecialization);
            cbSelect = itemView.findViewById(R.id.cbSelect);
            tvStatusMessage = itemView.findViewById(R.id.tvStatusMessage);
            tvDetailedStats = itemView.findViewById(R.id.tvDetailedStats);
            pbTaskProgress = itemView.findViewById(R.id.pbTaskProgress);
            llProgressSection = itemView.findViewById(R.id.llProgressSection);
        }
    }
}