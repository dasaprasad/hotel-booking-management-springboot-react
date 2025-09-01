package com.prasad.PrasadHotel.service.interfac;

import com.prasad.PrasadHotel.dto.LoginRequest;
import com.prasad.PrasadHotel.dto.Response;
import com.prasad.PrasadHotel.entity.User;

public interface IUserService {

    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);

}
