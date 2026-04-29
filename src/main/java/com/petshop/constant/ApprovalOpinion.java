package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 审批意见枚举
 */
public enum ApprovalOpinion {

    APPROVED(1, "通过"),
    REJECTED(2, "不通过"),
    RETURNED(3, "退回");

    private final int code;
    private final String description;

    private static final Map<Integer, ApprovalOpinion> CODE_MAP = new HashMap<>();

    static {
        for (ApprovalOpinion opinion : ApprovalOpinion.values()) {
            CODE_MAP.put(opinion.code, opinion);
        }
    }

    ApprovalOpinion(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ApprovalOpinion fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        ApprovalOpinion opinion = fromCode(code);
        return opinion != null ? opinion.getDescription() : "未知";
    }
}
