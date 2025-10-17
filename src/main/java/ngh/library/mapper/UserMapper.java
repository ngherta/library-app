package ngh.library.mapper;

import ngh.library.domain.User;
import ngh.library.util.Mapper;
import ngh.library.web.dto.UserDto;
import org.springframework.stereotype.Component;

@Component
class UserMapper implements Mapper<User, UserDto> {
    @Override
    public UserDto map(User entity) {
        UserDto user = new UserDto();
        user.setId(entity.getId());
        user.setUsername(entity.getUsername());
        return user;
    }
}
