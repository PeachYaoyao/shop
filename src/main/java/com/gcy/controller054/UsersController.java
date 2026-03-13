package com.gcy.controller054;

import com.gcy.VO.UsersVO;
import com.gcy.entity054.Users;
import com.gcy.handler54.Result;
import com.gcy.jwt.Audience;
import com.gcy.jwt.JwtIgnore;
import com.gcy.jwt.JwtTokenUtil;
import com.gcy.service054.IHeroTypeService;
import com.gcy.service054.IUsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
@RestController
@CrossOrigin
public class UsersController {
    @Autowired
    private Audience audience;
    @Autowired
    private IUsersService iUsersService;
    @PostMapping("/login054")
    @JwtIgnore
    Result login054(@RequestBody UsersVO usersVO){
        Users user=iUsersService.login054(usersVO.getUsername(),usersVO.getPassword()); //验证用户名和密码是否正确
        String token= JwtTokenUtil.createJWT(user.getId(),user.getUsername(),"",audience); //验证成功后创建一个token
        return Result.SUCCESS(token);
    }
}
