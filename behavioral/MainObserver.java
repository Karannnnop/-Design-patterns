package behavioral;

import java.util.*;

// Observer interface
interface Observer {
    void update(String weather);
}

// Concrete Observer
class WeatherDisplay implements Observer {
    private String name;
    public WeatherDisplay(String name) { this.name = name; }

    @Override
    public void update(String weather) {
        System.out.println(name + " shows: " + weather);
    }
}

// Subject
class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private String weather;

    public void addObserver(Observer obs) { observers.add(obs); }
    public void setWeather(String weather) {
        this.weather = weather;
        for (Observer obs : observers) obs.update(weather);
    }
}

// Main
public class MainObserver {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        station.addObserver(new WeatherDisplay("Display 1"));
        station.addObserver(new WeatherDisplay("Display 2"));

        station.setWeather("Sunny");
        station.setWeather("Rainy");
    }
}
