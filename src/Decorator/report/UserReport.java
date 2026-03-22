package Decorator.report;

import java.util.ArrayList;
import java.util.List;

public class UserReport implements IReport {
    private List<User> users;

    public UserReport() {
        this.users = generateMockUsers();
    }

    private List<User> generateMockUsers() {
        List<User> list = new ArrayList<>();
        list.add(new User("Иван Иванов", "ivan@mail.com", "2025-01-15"));
        list.add(new User("Петр Петров", "petr@mail.com", "2025-02-20"));
        list.add(new User("Анна Сидорова", "anna@mail.com", "2025-03-01"));
        list.add(new User("Сергей Смирнов", "sergey@mail.com", "2025-03-10"));
        return list;
    }

    public List<User> getUsers() {
        return users;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("=== Отчет по пользователям ===\n");
        for (User user : users) {
            sb.append(user.toString()).append("\n");
        }
        sb.append("==============================\n");
        return sb.toString();
    }

    public static class User {
        private String name;
        private String email;
        private String registrationDate;

        public User(String name, String email, String registrationDate) {
            this.name = name;
            this.email = email;
            this.registrationDate = registrationDate;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getRegistrationDate() { return registrationDate; }

        @Override
        public String toString() {
            return String.format("%s | %s | Зарегистрирован: %s", name, email, registrationDate);
        }
    }
}