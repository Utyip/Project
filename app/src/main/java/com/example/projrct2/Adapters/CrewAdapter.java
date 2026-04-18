package com.example.projrct2.Adapters;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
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
    public static final String PAGE_FIGHT = "fight";
    public static final String PAGE_STATS = "stats";

    private List<CrewMember> crewList;
    private Set<CrewMember> selectedMembers = new HashSet<>();
    private Set<Integer> flashingMemberIds = new HashSet<>();
    private String pageType = PAGE_QUARTERS;
    private int maxSelection = -1;
    private OnMemberSelectedListener listener;
    private boolean isTargetSelection = false;

    public interface OnMemberSelectedListener {
        void onMemberSelected(CrewMember member, boolean isSelected);
    }

    public void setOnMemberSelectedListener(OnMemberSelectedListener listener) {
        this.listener = listener;
    }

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

    public void setTargetSelection(boolean isTargetSelection) {
        this.isTargetSelection = isTargetSelection;
    }

    public void flashDamage(int memberId) {
        flashingMemberIds.add(memberId);
        notifyDataSetChanged();
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            flashingMemberIds.remove(memberId);
            notifyDataSetChanged();
        }, 600);
    }

    public void flashDamageMultiple(List<CrewMember> members) {
        for (CrewMember m : members) {
            flashingMemberIds.add(m.getId());
        }
        notifyDataSetChanged();
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            for (CrewMember m : members) {
                flashingMemberIds.remove(m.getId());
            }
            notifyDataSetChanged();
        }, 600);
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
        
        // Display Power
        holder.tvPower.setText(String.format("Power: %.0f", member.getPower()));
        
        // Set Image based on specialization
        int imageResId = R.drawable.ic_launcher_background;
        String spec = member.getSpecialization().toLowerCase();
        if (spec.contains("soldier")) imageResId = R.drawable.soldier;
        else if (spec.contains("engineer")) imageResId = R.drawable.engineer;
        else if (spec.contains("scientist")) imageResId = R.drawable.scientist;
        else if (spec.contains("wizard")) imageResId = R.drawable.wizard;
        else if (spec.contains("medic")) imageResId = R.drawable.medic;
        
        holder.ivCrewImage.setImageResource(imageResId);

        // Default stats display
        holder.tvStats.setText(String.format("HP: %.0f/%.0f | Energy: %.0f/%.0f",
                member.getHp(), member.getMaxHP(), member.getEnergy(), member.getMaxEnergy()));

        // Check if member is fallen (HP <= 0)
        boolean isFallen = member.getHp() <= 0;
        holder.itemView.setAlpha(isFallen ? 0.5f : 1.0f);

        // Individual Damage Flash
        if (flashingMemberIds.contains(member.getId())) {
            holder.damageOverlay.setVisibility(View.VISIBLE);
        } else {
            holder.damageOverlay.setVisibility(View.GONE);
        }

        // Reset visibility
        holder.cbSelect.setVisibility(View.GONE);
        holder.rbSelect.setVisibility(View.GONE);
        holder.llProgressSection.setVisibility(View.GONE);
        holder.tvDetailedStats.setVisibility(View.GONE);
        holder.pbTaskProgress.setVisibility(View.VISIBLE);
        holder.pbHP.setVisibility(View.GONE);
        holder.pbEnergy.setVisibility(View.GONE);
        holder.clHPLabels.setVisibility(View.GONE);
        holder.clEnergyLabels.setVisibility(View.GONE);
        holder.tvStats.setVisibility(View.VISIBLE);

        int totalMissions = MissonControl.getTotalColonyMissions();

        if (PAGE_QUARTERS.equals(pageType) || PAGE_MISSION.equals(pageType) || PAGE_FIGHT.equals(pageType)) {
            boolean useRadio = PAGE_FIGHT.equals(pageType);
            
            if (useRadio) {
                holder.rbSelect.setVisibility(View.VISIBLE);
                holder.rbSelect.setOnCheckedChangeListener(null);
                holder.rbSelect.setChecked(selectedMembers.contains(member));
                
                if (isFallen && !isTargetSelection) {
                    holder.rbSelect.setEnabled(false);
                } else {
                    holder.rbSelect.setEnabled(true);
                }
                
                holder.rbSelect.setOnClickListener(v -> {
                    selectedMembers.clear();
                    selectedMembers.add(member);
                    notifyDataSetChanged();
                    if (listener != null) listener.onMemberSelected(member, true);
                });
            } else {
                holder.cbSelect.setVisibility(View.VISIBLE);
                holder.cbSelect.setOnCheckedChangeListener(null);
                holder.cbSelect.setChecked(selectedMembers.contains(member));

                holder.cbSelect.setEnabled(true);

                holder.cbSelect.setOnClickListener(v -> {
                    boolean isChecked = holder.cbSelect.isChecked();
                    if (isChecked) {
                        if (maxSelection > 0 && selectedMembers.size() >= maxSelection) {
                            holder.cbSelect.setChecked(false);
                            Toast.makeText(v.getContext(), "Limit reached!", Toast.LENGTH_SHORT).show();
                        } else {
                            selectedMembers.add(member);
                            if (listener != null) listener.onMemberSelected(member, true);
                        }
                    } else {
                        selectedMembers.remove(member);
                        if (listener != null) listener.onMemberSelected(member, false);
                    }
                });
            }
        }

        if (PAGE_MEDBAY.equals(pageType)) {
            holder.llProgressSection.setVisibility(View.VISIBLE);
            int remaining = member.getPause() - totalMissions;
            holder.tvStatusMessage.setText("Healing: " + Math.max(0, remaining) + " rounds left");
            
            int duration = (member.getHp() <= 0) ? 3 : 1;
            int progress = (remaining <= 0) ? 100 : (int) ((( (double)duration - remaining) / (double)duration) * 100);
            holder.pbTaskProgress.setProgress(Math.max(0, Math.min(100, progress)));
            
            if (member.getHp() <= 0) {
                holder.tvStats.setText(String.format("Max HP: %.0f -> %.0f (Penalty)", member.getMaxHP(), member.getMaxHP() - 8));
            } else {
                holder.tvStats.setText(String.format("Restoring HP to: %.0f", member.getMaxHP()));
            }
        } else if (PAGE_TRAINING.equals(pageType)) {
            holder.llProgressSection.setVisibility(View.VISIBLE);
            holder.tvDetailedStats.setVisibility(View.VISIBLE);
            int remaining = member.getPause() - totalMissions;
            holder.tvStatusMessage.setText("Training: " + Math.max(0, remaining) + " rounds left");
            
            int duration = 2;
            int progress = (remaining <= 0) ? 100 : (int) ((( (double)duration - remaining) / (double)duration) * 100);
            holder.pbTaskProgress.setProgress(Math.max(0, Math.min(100, progress)));
            
            holder.tvDetailedStats.setText("Exp: " + member.getExperienceLevel() + " -> " + (member.getExperienceLevel() + 10));
        } else if (PAGE_STATS.equals(pageType)) {
            holder.llProgressSection.setVisibility(View.VISIBLE);
            holder.tvDetailedStats.setVisibility(View.VISIBLE);
            holder.pbTaskProgress.setVisibility(View.GONE);
            
            holder.tvStatusMessage.setText("Missions: " + member.getMissionCompleted() + " | Wins: " + member.getVictories());
            holder.tvDetailedStats.setText("Exp: " + member.getExperienceLevel() + " | Skills: " + member.getSkillLevel());
            holder.tvStats.setText(String.format("Max HP: %.0f | Max Energy: %.0f", member.getMaxHP(), member.getMaxEnergy()));
        } else if (PAGE_FIGHT.equals(pageType)) {
            holder.tvStats.setVisibility(View.GONE);
            
            // Show status bars
            holder.pbHP.setVisibility(View.VISIBLE);
            holder.pbEnergy.setVisibility(View.VISIBLE);
            holder.clHPLabels.setVisibility(View.VISIBLE);
            holder.clEnergyLabels.setVisibility(View.VISIBLE);

            holder.pbHP.setMax((int) member.getMaxHP());
            holder.pbHP.setProgress((int) member.getHp());
            holder.tvCurrentHP.setText("HP: " + (int)member.getHp());
            holder.tvMaxHP.setText(String.valueOf((int)member.getMaxHP()));

            holder.pbEnergy.setMax((int) member.getMaxEnergy());
            holder.pbEnergy.setProgress((int) member.getEnergy());
            holder.tvCurrentEnergy.setText("Energy: " + (int)member.getEnergy());
            holder.tvMaxEnergy.setText(String.valueOf((int)member.getMaxEnergy()));
        }
    }

    @Override
    public int getItemCount() {
        return crewList != null ? crewList.size() : 0;
    }

    public List<CrewMember> getSelectedMembers() {
        return new ArrayList<>(selectedMembers);
    }

    public void clearSelection() {
        selectedMembers.clear();
        notifyDataSetChanged();
    }

    public static class CrewViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvStats, tvPower, tvSpecialization, tvStatusMessage, tvDetailedStats;
        TextView tvCurrentHP, tvMaxHP, tvCurrentEnergy, tvMaxEnergy;
        CheckBox cbSelect;
        RadioButton rbSelect;
        ProgressBar pbTaskProgress, pbHP, pbEnergy;
        View llProgressSection, clHPLabels, clEnergyLabels, damageOverlay;
        ImageView ivCrewImage;

        public CrewViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvStats = itemView.findViewById(R.id.tvStats);
            tvPower = itemView.findViewById(R.id.tvPower);
            tvSpecialization = itemView.findViewById(R.id.tvSpecialization);
            cbSelect = itemView.findViewById(R.id.cbSelect);
            rbSelect = itemView.findViewById(R.id.rbSelect);
            tvStatusMessage = itemView.findViewById(R.id.tvStatusMessage);
            tvDetailedStats = itemView.findViewById(R.id.tvDetailedStats);
            pbTaskProgress = itemView.findViewById(R.id.pbTaskProgress);
            pbHP = itemView.findViewById(R.id.pbHP);
            pbEnergy = itemView.findViewById(R.id.pbEnergy);

            tvCurrentHP = itemView.findViewById(R.id.tvCurrentHP);
            tvMaxHP = itemView.findViewById(R.id.tvMaxHP);
            tvCurrentEnergy = itemView.findViewById(R.id.tvCurrentEnergy);
            tvMaxEnergy = itemView.findViewById(R.id.tvMaxEnergy);
            clHPLabels = itemView.findViewById(R.id.clHPLabels);
            clEnergyLabels = itemView.findViewById(R.id.clEnergyLabels);

            llProgressSection = itemView.findViewById(R.id.llProgressSection);
            ivCrewImage = itemView.findViewById(R.id.ivCrewImage);
            damageOverlay = itemView.findViewById(R.id.damageOverlay);
        }
    }
}
