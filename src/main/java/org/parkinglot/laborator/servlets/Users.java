package org.parkinglot.laborator.servlets;

import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.parkinglot.laborator.common.UserDto;
import org.parkinglot.laborator.ejb.InvoiceBean;
import org.parkinglot.laborator.ejb.UsersBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@DeclareRoles({"READ_USERS", "WRITE_USERS"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"READ_USERS"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"WRITE_USERS"})})
@WebServlet(name = "User", value = "/Users")
public class Users extends HttpServlet {

    @Inject
    UsersBean usersBean;
    @Inject
    private InvoiceBean invoiceBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        List<UserDto> users = usersBean.findAllUSers();
        request.setAttribute("users", users);

        if (!invoiceBean.getUsersIds().isEmpty()) {
            Collection<String> usernames = usersBean.finUsernamesByUserIds(invoiceBean.getUsersIds());
            request.setAttribute("invoices", usernames);
        }

        request.setAttribute("activePage","Users");
        request.getRequestDispatcher("/WEB-INF/pages/users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        String[] userIdsString = request.getParameterValues("user_ids");
        if (userIdsString != null){
            List<Long> userIds = new ArrayList<>();
            for (String userIdString : userIdsString) {
                userIds.add(Long.parseLong(userIdString));
            }
            invoiceBean.getUsersIds().addAll(userIds);
        }
        response.sendRedirect(request.getContextPath() + "/Users");
    }
}