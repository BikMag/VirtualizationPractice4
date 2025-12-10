package mirea.bikmag.pract4.service;

import lombok.RequiredArgsConstructor;
import mirea.bikmag.pract4.entity.User;
import mirea.bikmag.pract4.exception.ResourceNotFoundException;
import mirea.bikmag.pract4.repository.UserRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public User create(User user) {
        return userRepository.save(user);
    }


    public User update(Long id, User updated) {
        User u = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", id));
        u.setName(updated.getName());
        u.setEmail(updated.getEmail());
        return userRepository.save(u);
    }


    public User get(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", id));
    }


    public List<User> list() {
        return userRepository.findAll();
    }


    public void delete(Long id) {
        if (!userRepository.existsById(id)) throw new ResourceNotFoundException("User", id);
        userRepository.deleteById(id);
    }
}
