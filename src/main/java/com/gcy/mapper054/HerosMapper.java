package com.gcy.mapper054;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gcy.VO.HerosVO;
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
public interface HerosMapper extends BaseMapper<Heros> {
    @Select("select * from heros left outer join hero_type on heros.hero_type=hero_type.id")
    List<HerosVO> selectAll054();
    @Select("select * from heros left outer join hero_type on heros.hero_type=hero_type.id where heros.id=#{id}")
    HerosVO selectById054(Integer id);
    @Select("select * from heros left outer join hero_type on heros.hero_type=hero_type.id where skins like '%' #{skins} '%'")
    List<HerosVO> selectBySkin054(String skins);
    @Select("select * from heros left outer join hero_type on heros.hero_type=hero_type.id")
    Page<HerosVO> selectAllByPage054(Page<HerosVO> page);
    @Select("SELECT * from heros right join favs054 on heros.id=favs054.hero_id where favs054.user_id=#{id}")
    List<Heros> select054(Integer id);
}
