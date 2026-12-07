package org.example.conf;

import org.example.annotation.MyService;
import org.example.annotation.NotUsed;
import org.example.annotation.Used;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.FilterType;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan(basePackages = "org.example"
//        excludeFilters = {
//            @ComponentScan.Filter(
//                type = FilterType.ASSIGNABLE_TYPE,
//                classes = {NotUsed.class}
//            )
//        },
//        includeFilters = {
//            @ComponentScan.Filter(
//                type = org.springframework.context.annotation.FilterType.ANNOTATION,
//                classes = {MyService.class, Used.class}
//            )
//        }
)
public class AppConfig {

}
