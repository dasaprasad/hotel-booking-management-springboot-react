package com.prasad.PrasadHotel.service.impl;

import com.prasad.PrasadHotel.dto.LoginRequest;
import com.prasad.PrasadHotel.dto.Response;
import com.prasad.PrasadHotel.dto.UserDTO;
import com.prasad.PrasadHotel.entity.User;
import com.prasad.PrasadHotel.exception.OurException;
import com.prasad.PrasadHotel.repo.UserRepository;
import com.prasad.PrasadHotel.service.interfac.IUserService;
import com.prasad.PrasadHotel.utils.JWTUtils;
import com.prasad.PrasadHotel.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTUtils jwtUtils;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public Response register(User user) {
        Response response = new Response();

        try {
            // Check if role is missing or blank, assign default role "USER"
            if (user.getRole() == null || user.getRole().isBlank()) {
                user.setRole("USER");
            }

            // Check if the email already exists in the DB
            if (userRepository.existsByEmail(user.getEmail())) {
                throw new OurException(user.getEmail() + " Already Exists");
            }

            // Encrypt the password before saving to the DB
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            // Save the user to DB
            User savedUser = userRepository.save(user);

            // Convert saved entity to DTO to hide sensitive info (like password)
            UserDTO userDTO = Utils.mapUserEntityToUserDTO(savedUser);

            // Return success response with DTO
            response.setStatusCode(200);
            response.setUser(userDTO);

        } catch (OurException e) {
            response.setStatusCode(400);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred during user Registration " + e.getMessage());
        }

        return response;
    }

    @Override
    public Response login(LoginRequest loginRequest) {

        Response response = new Response();

        try {

            // Authenticate the user
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken
                            (loginRequest.getEmail(),
                                    loginRequest.getPassword()
                            )
            );
            // Fetch User Details
            var user = userRepository.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new OurException("User Not Found"));
            // Generate JWT Token
            var token = jwtUtils.generateToken(user);
            response.setStatusCode(200);
            response.setToken(token);
            response.setExpirationTime("7 Days");
            response.setMessage("successful...");
        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred during user Login " + e.getMessage());
        }
        return response;
    }


    @Override
    public Response getAllUsers() {

        Response response = new Response();

        try {
            // Fetch all users from the database
            List<User> userList = userRepository.findAll();

            // Convert User entities to DTOs to hide sensitive data
            List<UserDTO> userDTOList = Utils.mapUserListEntityToUserListDTO(userList);

            // Set the response
            response.setStatusCode(200);
            response.setMessage("successful");
            response.setUserList(userDTOList);

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting all user " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getUserBookingHistory(String userId) {

        Response response =  new Response();

        try {
            // Convert string ID to long and find user
            User user = userRepository.findById(Long.valueOf(userId))
                    .orElseThrow(() -> new OurException("User not found"));

            // Convert user + booking + room details to DTO
            UserDTO userDTO = Utils.mapUserEntityToUserDTOPlusBookingAndRoom(user);

            // Prepare success response
            response.setStatusCode(200);
            response.setMessage("successful");
            response.setUser(userDTO);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting Booking history  " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response deleteUser(String userId) {

        Response response =  new Response();

        try {
            // Convert string ID to long and find user
             userRepository.findById(Long.valueOf(userId))
                    .orElseThrow(() -> new OurException("User not found"));
            // Delete specific user
            userRepository.deleteById(Long.valueOf(userId));
            // Prepare success response
            response.setStatusCode(200);
            response.setMessage("User deleted successfully");

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Deleting user " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getUserById(String userId) {

        Response response =  new Response();

        try {
            // Convert string ID to long and find user
            User user = userRepository.findById(Long.valueOf(userId))
                    .orElseThrow(() -> new OurException("User not found"));

            UserDTO userDTO = Utils.mapUserEntityToUserDTO(user);

            // Prepare success response
            response.setStatusCode(200);
            response.setMessage("User get successful");
            response.setUser(userDTO);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error to get user  " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getMyInfo(String email) {
        Response response =  new Response();

        try {
            // Convert string ID to long and find user
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new OurException("User not found"));

            UserDTO userDTO = Utils.mapUserEntityToUserDTO(user);

            // Prepare success response
            response.setStatusCode(200);
            response.setMessage("UserInfo get successful");
            response.setUser(userDTO);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error to get user  " + e.getMessage());
        }
        return response;
    }
}
