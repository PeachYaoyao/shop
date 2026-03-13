package com.gcy.service054.impl054;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gcy.VO.CartsVO054;
import com.gcy.entity054.Carts054;
import com.gcy.entity054.Favs054;
import com.gcy.entity054.Heros;
import com.gcy.handler54.CustomException;
import com.gcy.handler54.ResultCode;
import com.gcy.mapper054.Carts054Mapper;
import com.gcy.mapper054.Favs054Mapper;
import com.gcy.service054.ICarts054Service;
import com.gcy.service054.IFavs054Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
@Service
public class Carts054ServiceImpl extends ServiceImpl<Carts054Mapper, Carts054> implements ICarts054Service {
    @Autowired
    private Carts054Mapper cartsMapper;
    @Override
    public boolean addCart(Integer userId, Integer heroId) {
        QueryWrapper<Carts054> qw=new QueryWrapper<>();
        qw.eq("user_id",userId).eq("hero_id",heroId);
        Carts054 carts=this.getOne(qw);
        if(carts==null){

            carts=new Carts054();
            carts.setUserId(userId);
            carts.setHeroId(heroId);
            carts.setNum(1);
            return this.save(carts);
        }
        else{
            carts.setNum(carts.getNum()+1);
            return this.updateById(carts);
        }
    }

    @Override
    public Integer getCartNum054(Integer userId) {
        return cartsMapper.getCartNum054(userId);
    }

    @Override
    public List<CartsVO054> getCartByUserId054(Integer userId) {
        return cartsMapper.getCartByUserId054(userId);
    }

    @Override
    public boolean deleteCart054(Integer userId, Integer heroId) {
        QueryWrapper<Carts054> qw=new QueryWrapper<>();
        qw.eq("user_id",userId).eq("hero_id",heroId);
        return this.remove(qw);
    }

    @Override
    public boolean incrNum054(Integer userId, Integer heroId) {
        UpdateWrapper<Carts054> uw=new UpdateWrapper<>();//更新carts
        uw.eq("user_id",userId).eq("hero_id",heroId);
        uw.setSql("num=num+1");
        return this.update(uw);
    }

    @Override
    public boolean decrNum054(Integer userId, Integer heroId) {
        QueryWrapper<Carts054> qw=new QueryWrapper<>();//更新carts
        qw.eq("user_id",userId).eq("hero_id",heroId);
        Carts054 carts=this.getOne(qw); //查询出来
        if(carts==null)
            throw new CustomException(ResultCode.RESULT_DATA_NONE);
        if(carts.getNum()>1) {
            //=1，删除
            UpdateWrapper<Carts054> uw = new UpdateWrapper<>();//更新carts
            uw.eq("user_id", userId).eq("hero_id", heroId); //where user_id=1 and product_id=3
            uw.setSql("num=num-1"); //update carts set num=num+1 where user_id=1 and product_id=2
            return this.update(uw); //更新操作
        }
        else{ //=1，删除
            return this.removeById(carts.getId());
        }
    }

    @Override
    public Integer delectAll054(Integer userId) {
        return cartsMapper.delectAll054(userId);
    }
}
