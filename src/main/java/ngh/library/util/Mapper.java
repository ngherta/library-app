package ngh.library.util;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

@FunctionalInterface
public interface Mapper<E, D> extends Function<E, D> {
    D map(E entity);

    @Override
    default D apply(E e) {
        return map(e);
    }

    default List<D> mapList(Collection<? extends E> entities) {
        return entities.stream()
                       .map(this::map)
                       .toList();
    }
}