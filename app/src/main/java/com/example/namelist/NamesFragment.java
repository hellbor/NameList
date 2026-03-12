package com.example.namelist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class NamesFragment extends Fragment {

    private GridView gridView;
    private ArrayAdapter<String> adapter;
    private List<String> names;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_names, container, false);

        gridView = view.findViewById(R.id.gridView);
        loadNames();
        setupGridView();

        return view;
    }

    private void loadNames() {
        com.example.namesapp.MainActivity activity = (com.example.namesapp.MainActivity) getActivity();
        names = new ArrayList<>();
        for (NameModel model : activity.namesList) {
            names.add(model.getName());
        }
    }

    private void setupGridView() {
        adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                names
        );
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedName = names.get(position);
                com.example.namesapp.MainActivity activity = (com.example.namesapp.MainActivity) getActivity();
                activity.showDetailFragment(selectedName);
            }
        });
    }
}

