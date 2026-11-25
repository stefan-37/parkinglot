package org.parkinglot.laborator.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "usergroups")
public class UserGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    String username;
    String usergroup;

    public long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getUsergroup() {
        return usergroup;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUsergroup(String usergroup) {
        this.usergroup = usergroup;
    }
}
