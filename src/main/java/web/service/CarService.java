package web.service;

import web.model.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CarService {

    private final List<Car> allCars;

    public CarService() {
        allCars = new ArrayList<>();
        allCars.add(new Car("Toyota", "Camry", 2020));
        allCars.add(new Car("Honda", "Civic", 2021));
        allCars.add(new Car("Ford", "Mustang", 2019));
        allCars.add(new Car("Chevrolet", "Impala", 2018));
        allCars.add(new Car("Tesla", "Model 3", 2022));
    }

    public List<Car> getCars(int count) {
        if (count >= allCars.size()) {
            return Collections.unmodifiableList(allCars);
        } else if (count < 0) {
            return Collections.unmodifiableList(allCars);
        } else {
            return Collections.unmodifiableList(allCars.subList(0, count));
        }
    }

    public List<Car> getAllCars() {
        return Collections.unmodifiableList(allCars);
    }
}