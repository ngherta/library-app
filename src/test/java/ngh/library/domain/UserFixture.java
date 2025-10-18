package ngh.library.domain;

import ngh.library.utils.EntityIdSetter;

public class UserFixture {
    public static User defaultUser() {
        User user = new User("admin");
        EntityIdSetter.setId(user);
        return user;
    }
}
