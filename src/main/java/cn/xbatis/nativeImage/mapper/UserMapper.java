package cn.xbatis.nativeImage.mapper;

import cn.xbatis.core.mybatis.mapper.MybatisMapper;
import cn.xbatis.core.sql.executor.Query;
import cn.xbatis.core.sql.executor.chain.DeleteChain;
import cn.xbatis.nativeImage.PO.User;
import cn.xbatis.nativeImage.VO.UserVo2;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface UserMapper extends MybatisMapper<User> {

    List<User> selectAll();

    List<UserVo2> selectCustomSql(Query query);

    List<UserVo2> selectCustomSql2(db.sql.api.impl.cmd.struct.Where where);

    default int softDelete(Collection<Long> ids) {
        return DeleteChain.of(this).in(User::getId, ids).execute();
    }

    default int softDelete(Long id) {
        return this.softDelete(List.of(id));
    }


}
