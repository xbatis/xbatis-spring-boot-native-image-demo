package cn.xbatis.nativeImage.enums;

import cn.xbatis.core.mybatis.typeHandler.EnumSupport;

public enum UserEnum implements EnumSupport<Integer> {
    ONE(1, "1XXX");

    private final Integer code;

    private final String name;


    UserEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
