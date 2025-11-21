package com.example.wordleapi.service;

import com.example.wordleapi.dto.UserDto;
import com.example.wordleapi.entity.User;
import com.example.wordleapi.mapper.UserMapper;
import com.example.wordleapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDto)
                .toList();
    }

    @Override
    public UserDto getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toUserDto).orElse(null);
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        User userEntity = userMapper.toUserEntity(userDto);
        userEntity = userRepository.save(userEntity);
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        User userEntity = userRepository.findById(id).orElse(null);
        if (userEntity == null) {
            throw new IllegalArgumentException("User not found");
        }
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//        user.getRole().getName();
//        return user;
//    }
}
