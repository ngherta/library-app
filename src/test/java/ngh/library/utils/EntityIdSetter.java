package ngh.library.utils;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicLong;

public class EntityIdSetter {
    private static final AtomicLong NEXT_ID = new AtomicLong(1);

    public static void setId(Object entity) {
        try {
            Field idField = entity.getClass().getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(entity, NEXT_ID.getAndIncrement());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
