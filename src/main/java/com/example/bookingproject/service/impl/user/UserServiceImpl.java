package com.example.bookingproject.service.impl.user;

import com.example.bookingproject.entity.User;
import com.example.bookingproject.exception.ResourcesNotFoundException;
import com.example.bookingproject.repository.UserRepository;
import com.example.bookingproject.service.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        List<User> all = userRepository.findAll();
        if (all.isEmpty()) {
            throw new ResourcesNotFoundException("Foydalanuvchilar topilmadi");
        }
        return all;
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourcesNotFoundException("User not found"));
    }

    @Override
    public User createUser(User user) {
        return null;
    }

    @Override
    public User updateUser(Long id, User user) {
        return null;
    }
}
