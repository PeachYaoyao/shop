package com.gcy.service054;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gcy.VO.HerosVO;
import com.gcy.entity054.Heros;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
public interface IHerosService extends IService<Heros> {
    List<HerosVO> selectAll054();
    HerosVO selectById054(Integer id);
    List<HerosVO> selectBySkin054(String skins);
    Page<HerosVO> selectAllByPage054(Integer pageNum, Integer pageSize);
    List<Heros> select054(Integer id);
}
