<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Add Car">
    <h1>Add User</h1>
    <div class="container">
        <form class="needs-validation" novalidate method="POST" action="${pageContext.request.contextPath}/AddUser">
            <div class="row">
                <div class="col-md-6 mb-3">
                    <div class="mb-3">
                        <label for="username" class="form-label">Username</label>
                        <input type="text" name="username" id="username" class="form-control"
                               placeholder="Alex Dorobantiu" required>
                        <div class="invalid-feedback">Username is required</div>
                    </div>
                    <div class="mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" name="email" id="email" class="form-control"
                               placeholder="example@gmail.com" required>
                        <div class="invalid-feedback">Email is required</div>
                    </div>

                    <div class="mb-3">
                        <label for="password" class="form-label">Password</label>
                        <input type="password" name="password" id="password" class="form-control"
                               placeholder="12345" required>
                    </div>
                    <div class="invalid-feedback">Password is required</div>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="user_groups" class="form-label">Groups</label>
                            <select name="user_groups" id="user_groups" class="custom-select d-block w-100" multiple>
                                <c:forEach var="user_group" items="${userGroups}" varStatus="status">
                                    <option value="${user_group}">${user_group}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                    <button type="submit" class="btn btn-primary">Submit</button>
                </div>
            </div>
        </form>
    </div>
</t:pageTemplate>
