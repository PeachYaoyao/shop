package com.gcy.service054;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gcy.entity054.HeroType;
import com.gcy.entity054.Users;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
public interface IUsersService extends IService<Users> {
    Users login054(String username,String password);

}
