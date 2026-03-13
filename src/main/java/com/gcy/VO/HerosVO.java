package com.gcy.VO;

import lombok.Data;

@Data
public class HerosVO {
    private Integer id;

    private String heroName;

    private String title;

    private Integer newType;

    private Integer heroType;

    private String skins;

    private Integer survivalPercent;

    private Integer attackPercent;

    private Integer skillPercent;

    private Integer difficultyPercent;

    private String heroTypeName;
}
