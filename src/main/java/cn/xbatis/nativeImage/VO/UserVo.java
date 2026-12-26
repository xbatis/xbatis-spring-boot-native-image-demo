package cn.xbatis.nativeImage.VO;

import cn.xbatis.db.annotations.Fetch;
import cn.xbatis.db.annotations.ResultEntity;
import cn.xbatis.nativeImage.PO.User;
import lombok.Data;
import lombok.ToString;

@Data
@ResultEntity(User.class)
@ToString(callSuper = true)
public class UserVo extends User {

    @Fetch(property = Fields.id, target = User.class, targetProperty = Fields.id)
    private User user;
}
