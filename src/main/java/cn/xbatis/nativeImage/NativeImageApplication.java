package cn.xbatis.nativeImage;

import cn.xbatis.ddl.auto.Mode;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.boot.autoconfigure.XbatisDDLAutoScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication(proxyBeanMethods = false)
@XbatisDDLAutoScan(entityPackages = "cn.xbatis.nativeImage.PO", mode = Mode.SYNC)
@MapperScan(basePackages = "cn.xbatis.nativeImage.mapper", sqlSessionFactoryRef = "sqlSessionFactory")
public class NativeImageApplication {
    public static void main(String[] args) {
        SpringApplication.run(NativeImageApplication.class, args);
    }
}
