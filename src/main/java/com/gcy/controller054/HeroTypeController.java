package com.gcy.controller054;

import com.gcy.entity054.HeroType;
import com.gcy.handler54.Result;
import com.gcy.service054.IHeroTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping("/heroType")
@CrossOrigin
public class HeroTypeController {
    @Autowired
    private IHeroTypeService iHeroTypeService;
    @GetMapping("/heroType")
    Result list(){
        return Result.SUCCESS(iHeroTypeService.list());
    }
}
