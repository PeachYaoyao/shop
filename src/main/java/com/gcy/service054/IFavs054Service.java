package com.gcy.service054;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gcy.entity054.Favs054;
import com.gcy.entity054.HeroType;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
public interface IFavs054Service extends IService<Favs054> {
    Favs054 getFavStatus054(Integer userId,Integer heroId);
    boolean updateFavStatus054(Integer userId,Integer heroId);
    boolean delectFavStatus054(Integer userId, Integer heroId);
}
