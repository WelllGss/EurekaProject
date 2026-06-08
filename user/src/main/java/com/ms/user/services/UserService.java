package com.ms.user.services;

import com.ms.user.models.UserModel;
import com.ms.user.producers.UserProducer;
import com.ms.user.repositories.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    final UserRepository userRepository;
    final UserProducer userProducer;

    public UserService(UserRepository userRepository, UserProducer userProducer) {
        this.userRepository = userRepository;
        this.userProducer = userProducer;
    }

    @Transactional
    public UserModel save(UserModel userModel) {
        userModel = userRepository.save(userModel);
        userProducer.publishMessageEmail(userModel);
        return userModel;
    }

    public UserModel findById(UUID id) {
        return userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Id não encontrado!")
        );
    }

    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public void updateUsuarioById(UUID id, UserModel user) {
        UserModel userEntity = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );

        if (user.getEmail() != null) {
            userEntity.setEmail(user.getEmail());
        }

        if (user.getName() != null) {
            userEntity.setName(user.getName());
        }

        userRepository.save(userEntity);
    }

}
