package com.example.projrct2.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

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
    private CrewAdapter adapter;
    private List<CrewMember> crewList = new ArrayList<>();

    public static CrewListFragment newInstance(ArrayList<CrewMember> members) {
        CrewListFragment fragment = new CrewListFragment();
        Bundle args = new Bundle();
        args.putSerializable("members", members);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_crew_list, container, false);
        rvCrewMembers = view.findViewById(R.id.rvCrewMembers);
        
        if (getArguments() != null) {
            crewList = (List<CrewMember>) getArguments().getSerializable("members");
        }

        setupRecyclerView();
        return view;
    }

    private void setupRecyclerView() {
        adapter = new CrewAdapter(crewList);
        rvCrewMembers.setLayoutManager(new LinearLayoutManager(getContext()));
        rvCrewMembers.setAdapter(adapter);
    }

    public List<CrewMember> getSelectedCrew() {
        return adapter != null ? adapter.getSelectedMembers() : new ArrayList<>();
    }
}