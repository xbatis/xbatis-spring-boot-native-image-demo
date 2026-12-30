package cn.xbatis.nativeImage.VO;

import cn.xbatis.db.annotations.NestedResultEntity;
import cn.xbatis.db.annotations.PutEnumValue;
import cn.xbatis.db.annotations.ResultEntity;
import cn.xbatis.nativeImage.PO.User;
import cn.xbatis.nativeImage.enums.UserEnum;


@ResultEntity(User.class)
public record UserVo(


        Long id,

        Long version,

        String modifiedBy,

        @PutEnumValue(property = User.Fields.version, target = UserEnum.class)
        String userEnum,

        @NestedResultEntity
        User user
) {

}
