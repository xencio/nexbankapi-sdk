package com.xencio.nextbankapi.sdk.v2.util;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

/**
 * Gson工具类，提供统一的JSON序列化和反序列化方法
 */
public class GsonUtil {
    private static final Gson gson;

    static {
        GsonBuilder builder = new GsonBuilder();
        // 为Class对象注册类型适配器，防止序列化Class对象时出错
        builder.registerTypeAdapter(Class.class, new JsonSerializer<Class<?>>() {
            @Override
            public JsonElement serialize(Class<?> src, Type typeOfSrc, JsonSerializationContext context) {
                if (src == null) {
                    return JsonNull.INSTANCE;
                }
                return new JsonPrimitive(src.getName());
            }
        }).registerTypeAdapter(Class.class, new JsonDeserializer<Class<?>>() {
            @Override
            public Class<?> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                try {
                    return Class.forName(json.getAsString());
                } catch (ClassNotFoundException e) {
                    throw new JsonParseException("Class not found: " + json.getAsString(), e);
                }
            }
        });
        gson = builder.create();
    }

    /**
     * 将对象转换为JSON字符串
     *
     * @param object 待转换的对象
     * @return JSON字符串
     */
    public static String toJson(Object object) {
        return gson.toJson(object);
    }

    /**
     * 将对象转换为JsonElement
     *
     * @param object 待转换的对象
     * @return JsonElement对象
     */
    public static JsonElement toJsonTree(Object object) {
        return gson.toJsonTree(object);
    }

    /**
     * 将JSON字符串转换为指定类型的对象
     *
     * @param json JSON字符串
     * @param classOfT 目标类型
     * @param <T> 泛型
     * @return 转换后的对象
     */
    public static <T> T fromJson(String json, Class<T> classOfT) {
        return gson.fromJson(json, classOfT);
    }

    /**
     * 将JSON字符串转换为JsonObject对象
     *
     * @param json JSON字符串
     * @return JsonObject对象
     */
    public static JsonObject fromJsonToJsonObject(String json) {
        return gson.fromJson(json, JsonObject.class);
    }
}