package io.student.rcc.service.impl;

import io.student.rcc.data.entity.UserEntity;
import io.student.rcc.data.repository.UserRepository;
import io.student.rcc.exception.ResourceNotFoundException;
import io.student.rcc.model.UserJson;
import io.student.rcc.service.api.UserService;
import io.student.rcc.util.StringAsBytes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

  private static final Logger LOG = LoggerFactory.getLogger(UserServiceImpl.class);
  private final UserRepository userRepository;

  @Autowired
  public UserServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  @Transactional
  public UserJson createNewUserIfNotPresent(String username) {
    return UserJson.fromEntity(userRepository.findByUsername(username)
        .orElseGet(() -> {
          UserEntity userEntity = new UserEntity();
          userEntity.setUsername(username);
          return userRepository.save(userEntity);
        })
    );
  }

  @Override
  @Transactional
  public UserJson update(UserJson user) {
    UserEntity userEntity = getRequiredUser(user.username());
    userEntity.setFirstname(user.firstname());
    userEntity.setLastname(user.lastname());
    userEntity.setAvatar(
        new StringAsBytes(
            user.avatar()
        ).bytes()
    );
    return UserJson.fromEntity(
        userRepository.save(userEntity)
    );
  }

  @Override
  @Transactional(readOnly = true)
  public UserJson getCurrentUser(String username) {
    return UserJson.fromEntity(
        getRequiredUser(username)
    );
  }

  @Transactional(readOnly = true)
  public UserJson findUserById(String id) {
    return UserJson.fromEntity(
        userRepository.findById(
            UUID.fromString(id)
        ).orElseThrow(
            () -> new ResourceNotFoundException(String.format("Пользователь не найден по id: %s", id))
        )
    );
  }

  private UserEntity getRequiredUser(String username) {
    return userRepository.findByUsername(username).orElseThrow(
        () -> new ResourceNotFoundException(String.format("Пользователь не найден по username: %s", username))
    );
  }
}
