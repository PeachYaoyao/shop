package com.gcy.service054.impl054;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gcy.VO.HerosVO;
import com.gcy.entity054.Heros;
import com.gcy.mapper054.HerosMapper;
import com.gcy.service054.IHerosService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
public class HerosServiceImpl extends ServiceImpl<HerosMapper, Heros> implements IHerosService {
    @Autowired
    private HerosMapper herosMapper;
    @Override
    public List<HerosVO> selectAll054() {
        return herosMapper.selectAll054();
    }

    @Override
    public HerosVO selectById054(Integer id) {
        return herosMapper.selectById054(id);
    }

    @Override
    public List<HerosVO> selectBySkin054(String skins) {
        return herosMapper.selectBySkin054(skins);
    }

    @Override
    public Page<HerosVO> selectAllByPage054(Integer pageNum, Integer pageSize) {
        Page<HerosVO> page = new Page<>(pageNum, pageSize);
        return herosMapper.selectAllByPage054(page);
    }

    @Override
    public List<Heros> select054(Integer id) {
        return herosMapper.select054(id);
    }
}
