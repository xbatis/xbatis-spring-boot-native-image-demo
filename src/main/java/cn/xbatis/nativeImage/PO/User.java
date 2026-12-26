package cn.xbatis.nativeImage.PO;


import cn.xbatis.db.IdAutoType;
import cn.xbatis.db.annotations.Table;
import cn.xbatis.db.annotations.TableField;
import cn.xbatis.db.annotations.TableId;
import cn.xbatis.db.annotations.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Table("t_user")
@FieldNameConstants
public class User {

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(defaultValue = "{NOW}")
    protected LocalDateTime createdTime;
    /**
     * 修改时间
     */
    @JsonIgnore
    @TableField(defaultValue = "{NOW}", updateDefaultValue = "{NOW}")
    protected LocalDateTime modifiedTime;
    /**
     * 创建者
     */
    @JsonIgnore
    @TableField(defaultValue = "123")
    protected String createdBy;
    /**
     * 修改人
     */
    @TableField(defaultValue = "1234")
    protected String modifiedBy;
    @Version
    private Long version;
    @TableField
    private Boolean deleted;
    @TableId(IdAutoType.NONE)
    private Long id;
    private String name;
    private Integer age;
}
