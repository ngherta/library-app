package ngh.library.mapper;

import ngh.library.domain.User;
import ngh.library.domain.UserFixture;
import ngh.library.web.dto.UserDto;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {

    private final UserMapper userMapper = new UserMapper();

    private final User user = UserFixture.defaultUser();

    @Test
    void map_whenInvoked_returnsExpectedResult() {
        UserDto result = userMapper.map(user);
        assertThat(result.getId()).isEqualTo(user.getId());
        assertThat(result.getUsername()).isEqualTo(user.getUsername());
    }
}