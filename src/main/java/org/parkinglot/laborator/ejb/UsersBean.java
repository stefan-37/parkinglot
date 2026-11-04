package org.parkinglot.laborator.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.parkinglot.laborator.common.UserDto;
import org.parkinglot.laborator.entities.User;

import java.util.List;
import java.util.logging.Logger;

import static org.parkinglot.laborator.common.UserDto.copyUsersToDto;

@Stateless
public class UsersBean {
    private static final Logger LOG = Logger.getLogger(UsersBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    public List<UserDto> findAllUSers() {
        LOG.info("Finding all users");

        try {
            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        } catch (Exception e) {
            throw new EJBException(e);
        }

    }
}
