package com.emnuelht.API.Delivery.Annotation;

import com.emnuelht.API.Delivery.Component.UniqueNameStoreValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniqueNameStoreValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueNameStore {
    String message() default "Esse nome já existe!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
