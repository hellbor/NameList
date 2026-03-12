package com.example.namelist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    private static final String ARG_NAME = "name";
    private String name;

    private TextView nameTextView, datesTextView, meaningTextView;

    // Статический метод для создания нового экземпляра фрагмента
    public static DetailFragment newInstance(String name) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            name = getArguments().getString(ARG_NAME);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        nameTextView = view.findViewById(R.id.nameTextView);
        datesTextView = view.findViewById(R.id.datesTextView);
        meaningTextView = view.findViewById(R.id.meaningTextView);

        loadNameDetails();

        return view;
    }

    private void loadNameDetails() {
        com.example.namesapp.MainActivity activity = (com.example.namesapp.MainActivity) requireActivity();
        NameModel model = activity.getNameModelByName(name);

        if (model != null) {
            nameTextView.setText("Имя: " + model.getName());
            datesTextView.setText("Даты именин: " + model.getDates());
            meaningTextView.setText("Значение: " + model.getMeaning());
        } else {
            // Обработка случая, если имя не найдено
            nameTextView.setText("Имя не найдено");
            datesTextView.setText("");
            meaningTextView.setText("");
        }
    }
}

