package com.setianjay.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationUtil {

    public static <T extends Annotation> T findClassAnnotation(Class<?> clazz, Class<T> annotationClass){
        return clazz.getAnnotation(annotationClass);
    }

    public static <T extends Annotation> T findMethodAnnotation(Class<?> clazz, String methodName, Class<T> annotationClass) throws NoSuchMethodException {
        // ✅ Cari semua method dengan nama yang sama (termasuk yang punya parameter)
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.getName().equals(methodName)) {
                T annotation = method.getAnnotation(annotationClass);
                if (annotation != null) {
                    return annotation;
                }
            }
        }

        // Jika tidak ditemukan, coba di parent class
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null && superClass != Object.class) {
            return findMethodAnnotation(superClass, methodName, annotationClass);
        }

        return null;
    }
}
