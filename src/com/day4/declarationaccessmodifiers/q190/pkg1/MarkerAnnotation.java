package com.day4.declarationaccessmodifiers.q190.pkg1;



import java.lang.annotation.*;

//Key Concept: Marker Annotation
//A marker annotation is an annotation with no fields or methods.
//It is used to mark a class for a specific purpose or categorization.
@Retention(RetentionPolicy.RUNTIME) // Makes sure the annotation is available at runtime
@Target(ElementType.TYPE) // Specifies that the annotation is for classes only
public @interface MarkerAnnotation {
 // Marker annotation doesn't need any fields, just use it as a marker
}
