package com.example.weather;

import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HourAdapter extends RecyclerView.Adapter<HourAdapter.HourViewHolder>{

    private List<WeatherData> weatherData;
    public HourAdapter(List<WeatherData> weatherData) {
        this.weatherData = weatherData;
    }

    @NonNull
    @Override
    public HourViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hours_rv,parent,false);

        return new HourViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HourViewHolder holder, int position) {

        holder.bind(weatherData.get(position));
    }

    @Override
    public int getItemCount() {
        return weatherData.size();
    }

    public class HourViewHolder extends RecyclerView.ViewHolder{

        private TextView timeTv;
        private TextView currentTempTv;

        public HourViewHolder(@NonNull View itemView) {
            super(itemView);
            timeTv=itemView.findViewById(R.id.time_tv);
            currentTempTv=itemView.findViewById(R.id.current_temp_tv);

        }

        public void bind(WeatherData weatherData){
//            timeTv.setText(weatherData.getTemperature());
//            currentTempTv.setText(weatherData.getTemperature());
        }

    }

}
