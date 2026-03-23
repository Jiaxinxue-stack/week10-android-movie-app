package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Movie> movieList;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // 必须有这句！！！
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        movieList = new ArrayList<Movie>();

        try {
            movieList = JSONUtility.loadMovies(this);

            adapter = new MovieAdapter(movieList);
            recyclerView.setAdapter(adapter);

        } catch (Exception e) {

            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();

            movieList.add(new Movie(
                    "Error Loading Movies",
                    0,
                    "Unknown Genre",
                    android.R.drawable.ic_menu_report_image
            ));

            adapter = new MovieAdapter(movieList);
            recyclerView.setAdapter(adapter);
        }
    }
}