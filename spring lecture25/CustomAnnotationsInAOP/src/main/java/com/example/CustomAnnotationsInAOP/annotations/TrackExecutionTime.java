package com.example.CustomAnnotationsInAOP.annotations;


import java.lang.annotation.*;

//marker annotation
//@Target({ElementType.METHOD,ElementType.TYPE})
//@Retention(RetentionPolicy.RUNTIME)
//@Documented
//public @interface TrackExecutionTime {
//}



//configured annotation
@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TrackExecutionTime {

    long warnAfter() default 2000;

    String operation() default "";
}
