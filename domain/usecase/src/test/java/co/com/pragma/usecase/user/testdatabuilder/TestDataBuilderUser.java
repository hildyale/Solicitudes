package co.com.pragma.usecase.user.testdatabuilder;

import co.com.pragma.model.user.User;

public class TestDataBuilderUser {

    private final Long id;

    public TestDataBuilderUser() {
        this.id = 1L;
    }

    public User build() {
        return new User(id);
    }
}
