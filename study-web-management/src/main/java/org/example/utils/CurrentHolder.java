package org.example.utils;

public class CurrentHolder {
    /**
     * 用于存储当前线程的ID信息的ThreadLocal变量
     */
    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();

    /**
     * 用于存储当前线程的名称信息的ThreadLocal变量
     */
    private static final ThreadLocal<String> CURRENT_NAME_LOCAL = new ThreadLocal<>();

    /**
     * 设置当前线程的ID值
     * @param id 要设置的ID值
     */
    public static void setCurrentId(Integer id) {
        CURRENT_LOCAL.set(id);
    }

    /**
     * 获取当前线程的ID值
     * @return 当前线程的ID值，如果未设置则返回null
     */
    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    /**
     * 设置当前线程的名称值
     * @param name 要设置的名称值
     */
    public static void setCurrentName(String name) {
        CURRENT_NAME_LOCAL.set(name);
    }

    /**
     * 获取当前线程的名称值
     * @return 当前线程的名称值，如果未设置则返回null
     */
    public static String getCurrentName() {
        return CURRENT_NAME_LOCAL.get();
    }

    /**
     * 清除当前线程的ID信息，防止内存泄漏
     */
    public static void remove() {
        CURRENT_LOCAL.remove();
    }



}