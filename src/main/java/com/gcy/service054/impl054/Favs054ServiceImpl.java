package com.gcy.service054.impl054;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gcy.entity054.Favs054;
import com.gcy.entity054.HeroType;
import com.gcy.mapper054.Favs054Mapper;
import com.gcy.mapper054.HeroTypeMapper;
import com.gcy.service054.IFavs054Service;
import com.gcy.service054.IHeroTypeService;
import com.gcy.service054.IHerosService;
import org.springframework.beans.factory.annotation.Autowired;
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
public class Favs054ServiceImpl extends ServiceImpl<Favs054Mapper, Favs054> implements IFavs054Service {
    @Autowired
    private Favs054Mapper favs054Mapper;
    @Override
    public Favs054 getFavStatus054(Integer userId, Integer heroId) {
        QueryWrapper<Favs054> qw=new QueryWrapper<>();
        qw.eq("user_id",userId).eq("hero_id",heroId);
        return this.getOne(qw);
    }

    @Override
    public boolean updateFavStatus054(Integer userId, Integer heroId) {
        Favs054 favs=getFavStatus054(userId,heroId);
        if(favs==null) {
            favs = new Favs054();
            favs.setUserId(userId);
            favs.setHeroId(heroId);
            return this.save(favs);
        }
        return false;
    }

    @Override
    public boolean delectFavStatus054(Integer userId, Integer heroId) {
        Favs054 favs=getFavStatus054(userId,heroId);
        if(favs!=null) {
            return this.removeById(favs.getId());
        }
        return false;
    }
}
