package org.example.annotation;

import org.reflections.Reflections;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class AnnotationMain {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        System.out.println("Annotation main method started.");
        Reflections reflections = new Reflections("org.example");
        Set<Class<?>> typesAnnotatedWith = reflections.getTypesAnnotatedWith(Component.class);
        Set<String> classNames = typesAnnotatedWith.stream().map(AnnotationMain::getFullClassName).collect(Collectors.toSet());

        for (String className: classNames) {
            Class<?> clazz = Class.forName(className);
            Field[] declaredFields = clazz.getDeclaredFields();
            Set<String> collectedFields = Arrays.stream(declaredFields).filter(field -> !field.isAnnotationPresent(JsonIgnore.class)).map(field -> field.getName()).collect(Collectors.toSet());
            System.out.println(convertToJSON(collectedFields));
        }

    }

    public static String getFullClassName(Class<?> clazz) {
        return String.format("%s.%s", clazz.getPackageName(), clazz.getSimpleName());
    }

    public static String convertToJSON(Set<String> fields) {
        String json = fields.stream().map(field -> convertToJSONField(field, "")).collect(Collectors.joining(","));
        return String.format("{%s}", json);
    }

    public static String convertToJSONField(String field, String value) {
        return String.format("'%s': '%s'", field, value);
    }
}