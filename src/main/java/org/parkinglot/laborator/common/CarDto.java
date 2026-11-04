package org.parkinglot.laborator.common;

import org.parkinglot.laborator.entities.Car;

import java.util.List;

public class CarDto {

    Long id;
    String licensePlate;
    String parkingSpot;
    String ownerName;

    public CarDto(Long id, String licensePlate, String parkingSpot, String ownerName) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.parkingSpot = parkingSpot;
        this.ownerName = ownerName;
    }

    public Long getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getParkingSpot() {
        return parkingSpot;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public static List<CarDto> copyCarsToDto(List<Car> cars) {
        return cars.stream().map((c) -> {
                    return new CarDto(
                            c.getId(),
                            c.getLicensePlate(),
                            c.getParkingSpot(),
                            c.getOwner().getUsername()
                    );
                })
                .toList();
    }
}
