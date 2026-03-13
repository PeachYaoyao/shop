package com.gcy.controller054;

import com.gcy.handler54.Result;
import com.gcy.jwt.Audience;
import com.gcy.jwt.JwtTokenUtil;
import com.gcy.service054.ICarts054Service;
import com.gcy.service054.impl054.Carts054ServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
@CrossOrigin
public class Carts054Controller {
    @Autowired
    private Audience audience;
    @Autowired
    private ICarts054Service cartsService;
    @PostMapping("/addCart054")
    Result addCart(HttpServletRequest request, Integer heroId){
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.addCart(userId,heroId));
    }
    @GetMapping("/getCartNum054")
    Result getCartNum054(HttpServletRequest request)
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.getCartNum054(userId));
    }
    @GetMapping("/getCartByUserId054")
    Result getCartByUserId054(HttpServletRequest request)
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.getCartByUserId054(userId));
    }
    @PostMapping("/deleteCart054")
    Result deleteCart054(HttpServletRequest request,Integer heroId) //控制用户只能删自己的购物车
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.deleteCart054(userId,heroId));
    }
    @PostMapping("/incrNum054")
    Result incrNum054(HttpServletRequest request,Integer heroId) //控制用户只能删自己的购物车
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.incrNum054(userId,heroId));
    }
    @PostMapping("/decrNum054")
    Result decrNum054(HttpServletRequest request,Integer heroId) //控制用户只能删自己的购物车
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.decrNum054(userId,heroId));
    }
    @PostMapping("/delectAll054")
    Result delectAll054(HttpServletRequest request) //控制用户只能删自己的购物车
    {
        final String authHeader = request.getHeader(JwtTokenUtil.AUTH_HEADER_KEY);
        final String token = authHeader.substring(7); //取下标为7开始的内容
        Integer userId= JwtTokenUtil.getUserId(token,audience.getBase64Secret());
        return Result.SUCCESS(cartsService.delectAll054(userId));
    }
}
