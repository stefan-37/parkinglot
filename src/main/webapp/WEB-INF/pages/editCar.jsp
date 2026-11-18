<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Edit Car">
    <h1>Edit Car</h1>
    <div class="container">
        <form class="needs-validation" novalidate method="POST" action="${pageContext.request.contextPath}/EditCar">
            <div class="row">
                <div class="col-md-6 mb-3">
                    <div class="mb-3">
                        <label for="license_plate">License Plate</label>
                        <input type="text" name="license_plate" id="license_plate" class="form-control"
                               placeholder="SB 00 ABC"
                               required value="${car.licensePlate}">
                        <div class="invalid-feedback">License Plate is required</div>
                    </div>
                    <div class="mb-3">
                        <label for="parking_spot">Parking Spot</label>
                        <input type="text" name="parking_spot" id="parking_spot" class="form-control" required
                               placeholder="Spot X" value="${car.parkingSpot}">
                        <div class="invalid-feedback">Parking Spot is required</div>
                    </div>
                    <div class="mb-3">
                        <label for="owner_id">Owner</label>
                        <select name="owner_id" class="form-select" id="owner_id" required>
                            <option value="">Choose...</option>
                            <c:forEach var="user" items="${users}">
                                <option value="${user.id}"
                                    ${car.ownerName eq user.username ? 'selected' : ''}>${user.username} </option>
                            </c:forEach>
                        </select>
                        <div class="invalid-feedback">Owner is required</div>
                    </div>
                    <button type="submit" class="btn btn-primary">Submit</button>
                </div>
            </div>
            <hr class="mb-4">
            <input type="hidden" name="car_id" value="${car.id}">
        </form>
    </div>
</t:pageTemplate>
