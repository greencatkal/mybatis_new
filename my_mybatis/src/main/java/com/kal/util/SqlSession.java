package com.kal.util;

public interface SqlSession {
    <T> T getMapper(Class<T> MapClass);
    void close();
}
