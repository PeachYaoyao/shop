package com.gcy.service054.impl054;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gcy.entity054.HeroType;
import com.gcy.entity054.Heros;
import com.gcy.entity054.Users;
import com.gcy.handler54.CustomException;
import com.gcy.handler54.ResultCode;
import com.gcy.mapper054.HeroTypeMapper;
import com.gcy.mapper054.HerosMapper;
import com.gcy.mapper054.UsersMapper;
import com.gcy.service054.IHeroTypeService;
import com.gcy.service054.IUsersService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users> implements IUsersService {

    @Override
    public Users login054(String username, String password) {
        QueryWrapper<Users> qw=new QueryWrapper<>();
        qw.eq("username",username);
        Users user=this.getOne(qw);
        if(user==null)
            throw new CustomException(ResultCode.USER_NOT_EXIST);
        else if(!user.getPassword().equals(password))
            throw new CustomException(ResultCode.PASSWORD_NOT_CORRECT);
        return user;
    }
}
