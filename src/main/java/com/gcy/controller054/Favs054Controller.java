package com.gcy.controller054;

import com.gcy.handler54.Result;
import com.gcy.jwt.Audience;
import com.gcy.jwt.JwtTokenUtil;
import com.gcy.service054.IFavs054Service;
import com.gcy.service054.IHeroTypeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favs")
@CrossOrigin
public class Favs054Controller {
    @Autowired
    private IFavs054Service favsService;
    @Autowired
    private Audience audience;

    @GetMapping("/getFavsStatus054")
    Result getFavStatus054(HttpServletRequest response,Integer heroId){
        final String authHeader=response.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7);
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(this.favsService.getFavStatus054(userId,heroId)!=null?true:false);
    }
    @PostMapping("/updateFavStatus054")
    Result updateFavStatus054(HttpServletRequest request, Integer heroId){
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(this.favsService.updateFavStatus054(userId,heroId));
    }
    @PostMapping("/delectFavStatus054")
    Result delectFavStatus054(HttpServletRequest request, Integer heroId){
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(this.favsService.delectFavStatus054(userId,heroId));
    }
}
