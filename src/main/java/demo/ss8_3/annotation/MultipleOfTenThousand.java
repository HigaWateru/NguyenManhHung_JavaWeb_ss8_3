package demo.ss8_3.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {
    String message() default "Số tiền phải >= 50000 và chia hết cho 10000";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
