package com.example.namelist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import android.os.Bundle;

import com.example.namelist.NameModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<NameModel> namesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация коллекции имён
        initializeNames();

        // Показ первого фрагмента при старте
        if (savedInstanceState == null) {
            showNamesFragment();
        }
    }

    private void initializeNames() {
        namesList = new ArrayList<>();
        namesList.add(new NameModel("Александр", "Защитник людей", "12 сентября, 6 декабря"));
        namesList.add(new NameModel("Мария", "Горькая, возлюбленная", "28 августа, 4 августа"));
        namesList.add(new NameModel("Дмитрий", "Посвящённый богине Деметре", "8 ноября, 26 октября"));
        namesList.add(new NameModel("Екатерина", "Чистая, непорочная", "7 декабря, 17 февраля"));
        namesList.add(new NameModel("Михаил", "Кто как Бог", "21 ноября, 19 сентября"));
        namesList.add(new NameModel("Анна", "Благодать, милость", "22 декабря, 7 августа"));
    }

    // Публичный метод для поиска модели по имени
    public NameModel getNameModelByName(String name) {
        for (NameModel model : namesList) {
            if (model.getName().equalsIgnoreCase(name)) {
                return model;
            }
        }
        return null;
    }

    // Метод для показа фрагмента со списком имён
    public void showNamesFragment() {
        NamesFragment fragment = new NamesFragment();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    // Метод для показа фрагмента с подробной информацией
    public void showDetailFragment(String name) {
        DetailFragment fragment = DetailFragment.newInstance(name);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
