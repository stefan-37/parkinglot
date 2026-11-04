package org.parkinglot.laborator.common;

import org.parkinglot.laborator.entities.User;

import java.util.List;

public class UserDto {
    String username;
    String email;

    public UserDto(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public static List<UserDto> copyUsersToDto(List<User> users) {
        return users.stream()
                .map((u) -> {
                    return new UserDto(
                            u.getUsername(),
                            u.getEmail());
                })
                .toList();
    }
}
