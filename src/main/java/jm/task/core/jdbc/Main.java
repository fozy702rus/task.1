package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Timur", "Davletov", (byte) 25);
        userService.saveUser("Linar", "Mukhametdinov", (byte) 26);
        userService.saveUser("Artem", "Fedoseev", (byte) 27);
        userService.saveUser("Renat", "Miranov", (byte) 28);

        userService.getAllUsers();

        userService.cleanUsersTable();

        userService.dropUsersTable();
    }
}
