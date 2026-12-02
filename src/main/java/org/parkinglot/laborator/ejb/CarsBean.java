package org.parkinglot.laborator.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.parkinglot.laborator.common.CarDto;
import org.parkinglot.laborator.common.CarPhotoDto;
import org.parkinglot.laborator.entities.Car;
import org.parkinglot.laborator.entities.CarPhoto;
import org.parkinglot.laborator.entities.User;

import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

import static org.parkinglot.laborator.common.CarDto.copyCarsToDto;

@Stateless
public class CarsBean {
    private static final Logger LOG = Logger.getLogger(CarsBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    public List<CarDto> findAllCars() {
        LOG.info("Finding all cars");

        try {
            TypedQuery<Car> typedQuery = entityManager.createQuery("SELECT c FROM Car c", Car.class);
            List<Car> cars = typedQuery.getResultList();
            return copyCarsToDto(cars);
        } catch (Exception e) {
            throw new EJBException(e);
        }
    }

    public void CreateCar(String licensePlate, String parkingSpot, Long userid) {
        LOG.info("Creating car");
        Car car = new Car();
        car.setLicensePlate(licensePlate);
        car.setParkingSpot(parkingSpot);

        User user = entityManager.find(User.class, userid);
        user.getCars().add(car);
        car.setOwner(user);

        entityManager.persist(car);
    }

    public CarDto findById(Long id) {
        LOG.info("Finding car with id " + id);

        TypedQuery<Car> typedQuery = entityManager
                .createQuery("SELECT c FROM Car c WHERE c.id = :id", Car.class)
                .setParameter("id", id);
        Car car = typedQuery.getSingleResult();
        return new CarDto(car.getId(), car.getLicensePlate(), car.getParkingSpot(), car.getOwner().getUsername());
    }

    public void updateCar(Long id, String licensePlate, String parkingSpot, Long userid) {
        LOG.info("Updating car with id " + id);

        Car car = entityManager.find(Car.class, id);
        car.setLicensePlate(licensePlate);
        car.setParkingSpot(parkingSpot);

        User oldUser = car.getOwner();
        oldUser.getCars().remove(car);

        User user =  entityManager.find(User.class, userid);
        user.getCars().add(car);
        car.setOwner(user);
    };

    public void deleteCarsById(Collection<Long> ids) {
        LOG.info("Deleting cars with ids " + ids);

        for (Long id : ids) {
            Car car = entityManager.find(Car.class, id);
            entityManager.remove(car);
        }
    }

    public void addPhotoToCar(Long carId, String fileName, String fileType, byte[] fileContent) {
        LOG.info("addPhotoToCar");
        CarPhoto photo = new CarPhoto();
        photo.setFileName(fileName);
        photo.setFileType(fileType);
        photo.setFileContent(fileContent);

        Car car = entityManager.find(Car.class, carId);
        if (car.getPhoto() != null) {
            entityManager.remove(car.getPhoto());
        }
        car.setPhoto(photo);
        photo.setCar(car);
        entityManager.persist(photo);
    }

    public CarPhotoDto findPhotoByCarId(Integer carId) {
        List<CarPhoto> photos = entityManager
                .createQuery("SELECT p FROM CarPhoto p where p.car.id = :id", CarPhoto.class)
                .setParameter("id", carId)
                .getResultList();
        if (photos.isEmpty()) {
            return null;
        }
        CarPhoto photo = photos.get(0); // the first element
        return new CarPhotoDto(
                photo.getId(),
                photo.getFileName(),
                photo.getFileType(),
                photo.getFileContent()
        );
    }

}
