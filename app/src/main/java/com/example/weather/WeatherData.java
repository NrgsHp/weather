package com.example.weather;

public class WeatherData {

    private int temperature;
    private String description;
    private double speed;
    private int humidity;
    private int pressure;
    private int feels_like;
    private String name;
    private String sys;
    private String country;

    public WeatherData(int temperature, String description, double speed, int humidity, int pressure, int feels_like, String name,String sys,String country){
        this.temperature=temperature;
        this.description=description;
        this.speed=speed;
        this.humidity=humidity;
        this.pressure=pressure;
        this.feels_like = feels_like;
        this.name=name;
        this.sys=sys;
        this.country=country;

    }

    public String getSys() {
        return sys;
    }

    public void setSys(String sys) {
        this.sys = sys;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }



    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public double getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public int getPressure() {
        return pressure;
    }

    public void setPressure(int pressure) {
        this.pressure = pressure;
    }

    public int getFeels_like() {
        return feels_like;
    }

    public void setFeels_like(int feels_like) {
        this.feels_like = feels_like;
    }


    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }





}
