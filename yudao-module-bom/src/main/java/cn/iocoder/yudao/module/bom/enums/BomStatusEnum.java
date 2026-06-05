package cn.iocoder.yudao.module.bom.enums;

public enum BomStatusEnum {
    DRAFT("草稿"),
    PUBLISHED("已发布"),
    HISTORY("历史");

    private final String desc;
    BomStatusEnum(String desc) { this.desc = desc; }
    public String getDesc() { return desc; }
}