package com.scaler.LLD.Module_3.Class_6.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * A tiny JSON writer that does what JSON libraries like Jackson do by default: write an object by
 * following every field, and every field of every object it reaches. Like Jackson 2.17+, it gives up
 * past a nesting depth of 1000. Fields named in `skip` (as "Class.field") are left out.
 */
public final class NaiveJson {
    public static final int MAX_DEPTH = 1000;

    private NaiveJson() {
    }

    public static String write(Object value, Set<String> skip) {
        StringBuilder out = new StringBuilder();
        write(value, skip, out, 0);
        return out.toString();
    }

    private static void write(Object value, Set<String> skip, StringBuilder out, int depth) {
        if (depth > MAX_DEPTH) {
            throw new IllegalStateException("nesting depth exceeds " + MAX_DEPTH);
        }
        if (value == null) {
            out.append("null");
        } else if (value instanceof Number || value instanceof Boolean) {
            out.append(value);
        } else if (value instanceof CharSequence || value instanceof Enum<?> || value instanceof TemporalAccessor) {
            out.append('"').append(value).append('"');
        } else if (value instanceof Collection<?> items) {
            out.append('[');
            String sep = "";
            for (Object item : items) {
                out.append(sep);
                write(item, skip, out, depth + 1);
                sep = ",";
            }
            out.append(']');
        } else {
            out.append('{');
            String sep = "";
            for (Field field : fieldsOf(value.getClass())) {
                if (skip.contains(field.getDeclaringClass().getSimpleName() + "." + field.getName())) {
                    continue;
                }
                Object fieldValue;
                try {
                    field.setAccessible(true);
                    fieldValue = field.get(value);
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                }
                if (fieldValue == null) {
                    continue;
                }
                out.append(sep).append('"').append(field.getName()).append("\":");
                write(fieldValue, skip, out, depth + 1);
                sep = ",";
            }
            out.append('}');
        }
    }

    private static List<Field> fieldsOf(Class<?> type) {
        List<Field> fields = new ArrayList<>();
        for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) {
            List<Field> own = new ArrayList<>();
            for (Field f : c.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers()) && !f.isSynthetic()) {
                    own.add(f);
                }
            }
            fields.addAll(0, own);
        }
        return fields;
    }
}
