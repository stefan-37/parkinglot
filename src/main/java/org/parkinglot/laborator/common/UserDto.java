package org.parkinglot.laborator.common;

import org.parkinglot.laborator.entities.User;

import java.util.List;

public class UserDto {
    Long id;
    String username;
    String email;

    public UserDto(String username, String email, Long id) {
        this.username = username;
        this.email = email;
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Long getId() { return id; }
    public static List<UserDto> copyUsersToDto(List<User> users) {
        return users.stream()
                .map((u) -> {
                    return new UserDto(
                            u.getUsername(),
                            u.getEmail(),
                            u.getId());
                })
                .toList();
    }
}
