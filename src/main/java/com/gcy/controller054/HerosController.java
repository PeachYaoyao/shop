package com.gcy.controller054;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gcy.VO.HerosVO;
import com.gcy.entity054.Heros;
import com.gcy.handler54.Result;
import com.gcy.jwt.Audience;
import com.gcy.jwt.JwtIgnore;
import com.gcy.jwt.JwtTokenUtil;
import com.gcy.service054.IFavs054Service;
import com.gcy.service054.IHerosService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author gaochuanyao
 * @since 2025-11-03
 */
@RestController
@RequestMapping("/heros")
@CrossOrigin
public class HerosController {
    @Autowired
    private IHerosService iHerosService;
    @Autowired
    private Audience audience;
    @Autowired
    private IFavs054Service favsService;
    @GetMapping("/heros")
    @JwtIgnore
    Result selectAll054(){
        return Result.SUCCESS(iHerosService.selectAll054());
    }
    @GetMapping("/heros/{id}")
    Result selectById054(@PathVariable("id") Integer id){
        return Result.SUCCESS(iHerosService.selectById054(id));
    }
    @PostMapping("/heros")
    Result add054(@RequestBody Heros heros){
        return iHerosService.save(heros)?Result.SUCCESS():Result.FAIL();
    }
    @PutMapping("/heros")
    Result updata(@RequestBody Heros heros){
        return iHerosService.updateById(heros)?Result.SUCCESS():Result.FAIL();
    }
    @DeleteMapping("/heros/{id}")
    Result delete(@PathVariable("id") Integer id){
        return iHerosService.removeById(id)?Result.SUCCESS():Result.FAIL();
    }
    @GetMapping("/selectBySkin054")
    Result selectBySkin054(String skins){
        return Result.SUCCESS(iHerosService.selectBySkin054(skins));
    }
    @GetMapping("/herospage")
    Result selectAllByPage054(Integer pageNum, Integer pageSize){
        pageNum=pageNum==null?1:pageNum;
        pageSize=pageSize==null?9:pageSize;
        return Result.SUCCESS(iHerosService.selectAllByPage054(pageNum,pageSize));
    }
    @GetMapping("/select054")
    Result select054(HttpServletRequest response){
        final String authHeader=response.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7);
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(iHerosService.select054(userId));
    }
}
