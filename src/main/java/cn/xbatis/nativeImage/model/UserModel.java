package cn.xbatis.nativeImage.model;

import cn.xbatis.db.Model;
import cn.xbatis.nativeImage.PO.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserModel implements Model<User> {

    protected LocalDateTime createdTime;
    protected LocalDateTime modifiedTime;
    protected String createdBy;
    protected String modifiedBy;
    private Long id;
    private String name;
    private Integer age;
    private Long version;

    private Boolean deleted;
}
