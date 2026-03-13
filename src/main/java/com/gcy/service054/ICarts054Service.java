package com.gcy.service054;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gcy.VO.CartsVO054;
import com.gcy.entity054.Carts054;
import com.gcy.entity054.Favs054;
import com.gcy.mapper054.Carts054Mapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
public interface ICarts054Service extends IService<Carts054> {
    boolean addCart(Integer userId,Integer heroId);
    Integer getCartNum054(Integer userId);
    List<CartsVO054> getCartByUserId054(Integer userId);
    boolean deleteCart054(Integer userId,Integer heroId);
    boolean incrNum054(Integer userId,Integer heroId);
    boolean decrNum054(Integer userId,Integer heroId);
    Integer delectAll054(Integer userId);
}
