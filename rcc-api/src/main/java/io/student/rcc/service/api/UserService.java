package io.student.rcc.service.api;

import io.student.rcc.model.UserJson;

public interface UserService {
  UserJson getCurrentUser(String username);

  UserJson update(UserJson user);

  UserJson createNewUserIfNotPresent(String username);
}
