package com.gcy.mapper054;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gcy.VO.CartsVO054;
import com.gcy.entity054.Carts054;
import com.gcy.entity054.Favs054;
import com.gcy.entity054.Heros;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
@Mapper
public interface Carts054Mapper extends BaseMapper<Carts054> {
    @Select("SELECT carts054.*,heros.hero_name from heros right join carts054 on heros.id=carts054.hero_id where carts054.user_id=#{id}")
    List<CartsVO054> getCartByUserId054(Integer id);
    @Select("select sum(num) from carts054 where user_id=#{userId}")
    Integer getCartNum054(Integer userId);
    @Select("delete from carts054 where user_id=#{userId}")
    Integer delectAll054(Integer userId);
}
