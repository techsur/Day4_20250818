package com.day4.declarationaccessmodifiers.q194.pkg2;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//Define a package-level annotation
@Retention(RetentionPolicy.RUNTIME) // Make this annotation available at runtime
@Target(ElementType.PACKAGE) // This annotation can only be applied to packages
public @interface MyPackageAnnotation {
 String value() default "Package-level annotation for demonstration";
}
