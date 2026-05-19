package com.example.pertemuan11.service;

import com.example.pertemuan11.model.User;
import com.example.pertemuan11.model.Profile;
import com.example.pertemuan11.model.dto.RegisterRequest;
import com.example.pertemuan11.repository.UserRepository;
import com.example.pertemuan11.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {
        User user = User.builder()
                .id(UUID.randomUUID().toString())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);

        Profile profile = Profile.builder()
                .id(UUID.randomUUID().toString())
                .nama(request.getName())
                .alamat(request.getAlamat())
                .user(user)
                .build();

        profileRepository.save(profile);
    }

    public User getLoggedInUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            return userRepository.findByUsername(username).orElse(null);
        }
        return null;
    }
}