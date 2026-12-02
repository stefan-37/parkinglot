package org.parkinglot.laborator.ejb;

import jakarta.ejb.Stateful;
import jakarta.enterprise.context.SessionScoped;
import org.parkinglot.laborator.entities.User;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Stateful
@SessionScoped
public class InvoiceBean implements Serializable {

    Set<Long> usersIds = new HashSet<>();



    public Set<Long> getUsersIds() {
        return usersIds;
    }

    public void setUsersIds(Set<Long> usersIds) {
        this.usersIds = usersIds;
    }

}
