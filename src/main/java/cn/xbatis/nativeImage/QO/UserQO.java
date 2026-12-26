package cn.xbatis.nativeImage.QO;

import cn.xbatis.db.annotations.ConditionTarget;
import cn.xbatis.nativeImage.PO.User;
import lombok.Data;

@Data
@ConditionTarget(User.class)
public class UserQO {

    private Long id;
}
