package web.dao;

import org.springframework.stereotype.Repository;
import web.model.Car;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class CarDaoImpl implements CarDao {

    private final List<Car> allCars;

    public CarDaoImpl() {
        allCars = new ArrayList<>();
        allCars.add(new Car("Toyota", "Camry", 2020));
        allCars.add(new Car("Honda", "Civic", 2021));
        allCars.add(new Car("Ford", "Mustang", 2019));
        allCars.add(new Car("Chevrolet", "Impala", 2018));
        allCars.add(new Car("Tesla", "Model 3", 2022));
    }

    @Override
    public List<Car> findAll() {
        return Collections.unmodifiableList(allCars);
    }

    @Override
    public List<Car> findSome(int count) {
        if (count < 0 || count >= allCars.size()) {
            return findAll();
        }
        return Collections.unmodifiableList(allCars.subList(0, count));
    }
}