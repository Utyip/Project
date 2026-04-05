package com.example.projrct2.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.CrewViewHolder> {

    private List<CrewMember> crewList;
    private Set<CrewMember> selectedMembers = new HashSet<>();
    private boolean selectionEnabled = true;
    private int maxSelection = -1; // -1 means no limit

    public CrewAdapter(List<CrewMember> crewList) {
        this.crewList = crewList;
    }

    public void setSelectionEnabled(boolean selectionEnabled) {
        this.selectionEnabled = selectionEnabled;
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

        if (selectionEnabled) {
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
        } else {
            holder.cbSelect.setVisibility(View.GONE);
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
        TextView tvName, tvStats, tvSpecialization;
        CheckBox cbSelect;

        public CrewViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvStats = itemView.findViewById(R.id.tvStats);
            tvSpecialization = itemView.findViewById(R.id.tvSpecialization);
            cbSelect = itemView.findViewById(R.id.cbSelect);
        }
    }
}