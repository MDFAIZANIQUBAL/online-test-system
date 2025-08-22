package com.mindscope.userservice.Model.DAO.Service;

import com.mindscope.userservice.Model.Pojo.Users;
import com.mindscope.userservice.Model.RequestDto.UserInboundDTO;

import java.util.Map;

public interface IUser {
	String saveUser(UserInboundDTO user);

    Map<String, Long> getUserCountByTypeExceptAdmin();
}
