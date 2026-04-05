package com.example.projrct2.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projrct2.Adapters.CrewAdapter;
import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.R;

import java.util.ArrayList;
import java.util.List;

public class CrewListFragment extends Fragment {

    private RecyclerView rvCrewMembers;
    private TextView tvEmptyMessage;
    private CrewAdapter adapter;
    private List<CrewMember> crewList = new ArrayList<>();
    private boolean selectionEnabled = true;
    private int maxSelection = -1;

    public static CrewListFragment newInstance(ArrayList<CrewMember> members) {
        return newInstance(members, true, -1);
    }

    public static CrewListFragment newInstance(ArrayList<CrewMember> members, boolean selectionEnabled, int maxSelection) {
        CrewListFragment fragment = new CrewListFragment();
        Bundle args = new Bundle();
        args.putSerializable("members", members);
        args.putBoolean("selectionEnabled", selectionEnabled);
        args.putInt("maxSelection", maxSelection);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_crew_list, container, false);
        rvCrewMembers = view.findViewById(R.id.rvCrewMembers);
        tvEmptyMessage = view.findViewById(R.id.tvEmptyMessage);

        if (getArguments() != null) {
            crewList = (List<CrewMember>) getArguments().getSerializable("members");
            selectionEnabled = getArguments().getBoolean("selectionEnabled", true);
            maxSelection = getArguments().getInt("maxSelection", -1);
        }

        updateVisibility();
        setupRecyclerView();
        return view;
    }

    private void updateVisibility() {
        if (crewList == null || crewList.isEmpty()) {
            rvCrewMembers.setVisibility(View.GONE);
            tvEmptyMessage.setVisibility(View.VISIBLE);
        } else {
            rvCrewMembers.setVisibility(View.VISIBLE);
            tvEmptyMessage.setVisibility(View.GONE);
        }
    }

    private void setupRecyclerView() {
        adapter = new CrewAdapter(crewList);
        adapter.setSelectionEnabled(selectionEnabled);
        adapter.setMaxSelection(maxSelection);
        rvCrewMembers.setLayoutManager(new LinearLayoutManager(getContext()));
        rvCrewMembers.setAdapter(adapter);
    }

    public List<CrewMember> getSelectedCrew() {
        return adapter != null ? adapter.getSelectedMembers() : new ArrayList<>();
    }
}