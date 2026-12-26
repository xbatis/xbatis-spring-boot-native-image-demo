package cn.xbatis.nativeImage.controller;

import cn.xbatis.core.mybatis.mapper.context.Pager;
import cn.xbatis.core.sql.executor.Query;
import cn.xbatis.core.sql.executor.Where;
import cn.xbatis.core.sql.executor.chain.DeleteChain;
import cn.xbatis.core.sql.executor.chain.QueryChain;
import cn.xbatis.core.sql.executor.chain.UpdateChain;
import cn.xbatis.nativeImage.PO.User;
import cn.xbatis.nativeImage.QO.UserQO;
import cn.xbatis.nativeImage.VO.UserVo;
import cn.xbatis.nativeImage.VO.UserVo2;
import cn.xbatis.nativeImage.mapper.User2Mapper;
import cn.xbatis.nativeImage.mapper.UserMapper;
import cn.xbatis.nativeImage.model.UserModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@RequiredArgsConstructor
@RestController
public class TestController {

    private final UserMapper userMapper;

    private final User2Mapper user2Mapper;

    @GetMapping({"/"})
    public List<UserVo> test() {
        var dto = new User();
        var id = System.nanoTime() + ThreadLocalRandom.current().nextLong(0, 1000000000);
        dto.setId(id); // 仅用于测试
        dto.setName("张三");
        dto.setAge(ThreadLocalRandom.current().nextInt(18, 36));
        userMapper.save(dto);

        UserModel model = new UserModel();
        id = System.nanoTime() + ThreadLocalRandom.current().nextLong(0, 1000000000);
        model.setId(id); // 仅用于测试
        model.setName("张三");
        model.setAge(ThreadLocalRandom.current().nextInt(18, 36));
        userMapper.save(model);
        System.out.println(model);

        var res2 = userMapper.getById(id);
        var res3 = userMapper.update(res2);
        var query = QueryChain.of(userMapper);
        query.select(User::getId, User::getName);
        var res4 = query.list();
        var res5 = QueryChain.of(userMapper).eq(User::getId, id).get();
        var res6 = UpdateChain.of(userMapper).set(User::getName, "李四").eq(User::getId, 1).execute();
        var res7 = QueryChain.of(userMapper).paging(Pager.of(1, 10));

        userMapper.selectAll();

        var res8 = QueryChain.of(userMapper).eq(User::getId, id).returnType(UserVo.class).get();
        System.out.println("res8" + res8);
        var res9 = QueryChain.of(userMapper).eq(User::getId, id).returnType(UserVo2.class).get();
        System.out.println("res9" + res9);
        var res10 = userMapper.selectList(UserVo.class, "select * from t_user");
        System.out.println("res10" + res10);
        var res11 = userMapper.selectList(UserVo2.class, "select * from t_user");
        System.out.println("res11" + res10);

        var queryDTO = new UserQO();
        queryDTO.setId(id);
        var res12 = QueryChain.of(userMapper).where(queryDTO).get();
        System.out.println("res12" + res12);

        List<UserVo2> userDTO = userMapper.selectCustomSql(Query.create().select(User::getName).from(User.class).eq(User::getId, id));
        System.out.println("userDTO" + userDTO);

        List<UserVo2> userDTO2 = userMapper.selectCustomSql2(Where.create().eq(User::getId, id));
        System.out.println("userDTO2" + userDTO2);

        var res13 = userMapper.select(UserVo.class, "select * from t_user where id=?", id);
        System.out.println("res13" + res13);

        DeleteChain.of(userMapper).eq(User::getId, 1).execute();

        var res14 = QueryChain.of(userMapper).eq(User::getId, id).returnType(UserVo.class).get();
        System.out.println("res14" + res14);
        return QueryChain.of(userMapper).returnType(UserVo.class).list();
    }

    @GetMapping("/delAll")
    public void delAll() {
        userMapper.deleteAll();
    }

}
