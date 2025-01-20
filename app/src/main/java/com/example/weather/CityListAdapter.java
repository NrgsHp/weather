package com.example.weather;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CityListAdapter extends RecyclerView.Adapter<CityListAdapter.CityListViewHolder> {
    private List<WeatherData> weatherDataList;


        public CityListAdapter(List<WeatherData> weatherData, OnCityClickListener onCityClickListener){
            this.weatherDataList = weatherDataList;

    }

    @NonNull
    @Override
    public CityListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_citys_list_search,parent,false);
            return new CityListViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CityListViewHolder holder, int position) {

            holder.bind(weatherDataList.get(position));
    }

    @Override
    public int getItemCount() {
        return weatherDataList.size();
    }

    public interface OnCityClickListener {
        void onCityClick(WeatherData weatherData);
    }





    public class CityListViewHolder extends RecyclerView.ViewHolder{

        private TextView tvCityName;
        private TextView tvTempCity;


        public CityListViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCityName=itemView.findViewById(R.id.city_item_tv);
            tvTempCity=itemView.findViewById(R.id.temp_city_item_tv);



        }

        public void bind (WeatherData weatherData){

        }
    }

}
