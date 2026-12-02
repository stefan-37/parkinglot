package org.parkinglot.laborator.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.security.enterprise.identitystore.PasswordHash;
import org.parkinglot.laborator.common.UserDto;
import org.parkinglot.laborator.entities.User;
import org.parkinglot.laborator.entities.UserGroup;

import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

import static org.parkinglot.laborator.common.UserDto.copyUsersToDto;

@Stateless
public class UsersBean {
    private static final Logger LOG = Logger.getLogger(UsersBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    PasswordBean passwordBean;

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

    public void createUser(String username, String email, String password, Collection<String> groups) {
        LOG.info("createUser");
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordBean.convertToSha256(password));
        entityManager.persist(newUser);
        assignGroupsToUser(username, groups);
    }

    private void assignGroupsToUser(String username, Collection<String> groups) {
        LOG.info("assignGroupsToUser");
        for (String group : groups) {
            UserGroup userGroup = new UserGroup();
            userGroup.setUsername(username);
            userGroup.setUsergroup(group);
            entityManager.persist(userGroup);
        }
    }

    public Collection<String> finUsernamesByUserIds(Collection<Long> userIds) {
        return entityManager.createQuery("SELECT u.username FROM User u WHERE u.id IN :userIds", String.class)
            .setParameter("userIds", userIds)
            .getResultList();
    }
}
