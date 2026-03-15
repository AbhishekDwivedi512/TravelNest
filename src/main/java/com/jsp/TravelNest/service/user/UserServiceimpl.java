package com.jsp.TravelNest.service.user;

import com.jsp.TravelNest.dto.user.AuthResponse;
import com.jsp.TravelNest.dto.user.UserLogin;
import com.jsp.TravelNest.entity.Users;

public interface UserServiceimpl  {

    AuthResponse Login(UserLogin userLogin);

}
