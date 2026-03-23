package com.example.myapplication;

import android.content.Context;
import android.content.res.Resources;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;

public class JSONUtility {

    public static ArrayList<Movie> loadMovies(Context context) throws Exception {

        ArrayList<Movie> list = new ArrayList<Movie>();

        try {
            InputStream is = context.getResources().openRawResource(R.raw.movie_data);

            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");

            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {

                try {
                    JSONObject obj = array.getJSONObject(i);

                    String title = "Unknown Title";
                    int year = 0;
                    String genre = "Unknown Genre";
                    int posterResId = android.R.drawable.ic_menu_report_image;

                    // title
                    if (obj.has("title") && !obj.isNull("title")) {
                        String t = obj.getString("title");
                        if (!t.equals("")) {
                            title = t;
                        }
                    }

                    // year
                    if (obj.has("year") && !obj.isNull("year")) {
                        Object y = obj.get("year");

                        if (y instanceof Integer) {
                            int temp = (Integer) y;
                            if (temp > 0) year = temp;
                        } else if (y instanceof String) {
                            try {
                                int temp = Integer.parseInt((String) y);
                                if (temp > 0) year = temp;
                            } catch (Exception e) {
                                year = 0;
                            }
                        }
                    }

                    // genre
                    if (obj.has("genre") && !obj.isNull("genre")) {
                        String g = obj.getString("genre");
                        if (!g.equals("")) {
                            genre = g;
                        }
                    }

                    // poster
                    if (obj.has("poster") && !obj.isNull("poster")) {
                        String p = obj.getString("poster");

                        int id = context.getResources().getIdentifier(
                                p,
                                "drawable",
                                context.getPackageName()
                        );

                        if (id != 0) {
                            posterResId = id;
                        }
                    }

                    list.add(new Movie(title, year, genre, posterResId));

                } catch (Exception e) {
                    list.add(new Movie(
                            "Invalid Movie",
                            0,
                            "Unknown Genre",
                            android.R.drawable.ic_menu_report_image
                    ));
                }
            }

        } catch (Resources.NotFoundException e) {
            throw new Exception("JSON file not found");
        } catch (Exception e) {
            throw new Exception("Error reading JSON");
        }

        return list;
    }
}