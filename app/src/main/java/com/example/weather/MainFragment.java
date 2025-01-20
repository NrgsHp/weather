package com.example.weather;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainFragment extends Fragment {

    private TextView tvTemperature, tvDescription, tvSpeed, tvPressure, tvHumidity, tvFeels,tvCityNameTv;
    private String apiKey = "b2b328f7868b7c0cf57382fbb3d111af";
    private double latitude = 44.34;
    private double longitude = 10.99;

    private ImageView ivAddLocation;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);


        tvTemperature = view.findViewById(R.id.current_temp_main);
        tvDescription = view.findViewById(R.id.situation_tv);
        tvSpeed = view.findViewById(R.id.tv_speed);
        tvPressure = view.findViewById(R.id.tv_mbar);
        tvFeels = view.findViewById(R.id.tv_rain);
        tvHumidity = view.findViewById(R.id.humidity_tv);
        ivAddLocation=view.findViewById(R.id.add_location);
        tvCityNameTv=view.findViewById(R.id.cityName_tv);



        ivAddLocation.setOnClickListener(v->{
            FragmentTransaction transaction = getFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container,new CityListFragment());
            transaction.addToBackStack(null);
            transaction.commit();
        });



        fetchWeatherData();
        return view;


    }

    private void fetchWeatherData() {
        String url = "https://api.openweathermap.org/data/2.5/weather?lat=" + latitude + "&lon=" + longitude + "&appid=" + apiKey + "&units=metric";
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                try {
                    JSONObject main = response.getJSONObject("main");
                    int temp = main.getInt("temp");
                    int pressure = main.getInt("pressure");
                    int humidity = main.getInt("humidity");
                    int feelsLike = main.getInt("feels_like");


                    JSONArray weatherArray = response.getJSONArray("weather");
                    String description = weatherArray.getJSONObject(0).getString("description");

                    JSONObject wind = response.getJSONObject("wind");
                    double speed = wind.getInt("speed");

                    String cityName=response.getString("name");
                    String countryName=response.getJSONObject("sys").getString("country");


                    tvTemperature.setText(temp + "°");
                    tvDescription.setText(description);
                    tvSpeed.setText(speed + " km/h");
                    tvPressure.setText(pressure + " mbar");
                    tvHumidity.setText(humidity + " %");
                    tvFeels.setText(feelsLike + "°");
                    tvCityNameTv.setText(cityName + ", " + countryName);


                } catch (JSONException e) {

                    e.printStackTrace();
                    Toast.makeText(getContext(), "error", Toast.LENGTH_LONG).show();

                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });


        Volley.newRequestQueue(requireContext()).add(jsonObjectRequest);


    }

}