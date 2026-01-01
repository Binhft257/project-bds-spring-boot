package com.javaweb.enums;

import java.util.Map;
import java.util.TreeMap;

public enum transactionType {
    CSKH ("Chăm sóc khách hàng"),
    DDX ("Dẫn đi xem");
    private final String description;
    transactionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public static Map<String, String> type() {
        Map<String, String> listType = new TreeMap<>();
        for (transactionType type : transactionType.values()) {
            listType.put(type.toString(), type.description );
        }
        return listType;
    }
}
