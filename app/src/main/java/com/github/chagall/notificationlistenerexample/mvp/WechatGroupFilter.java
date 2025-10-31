package com.github.chagall.notificationlistenerexample.mvp;

import android.content.Context;
import android.content.SharedPreferences;

public class WechatGroupFilter {
    private static final String PREFS_NAME = "wechat_mvp_prefs";
    private static final String KEY_TARGET_GROUP = "target_group_name";
    private static final String DEFAULT_TARGET_GROUP = "测试群"; // 先写死一个常量

    private Context context;
    private String targetGroupName;

    public WechatGroupFilter(Context context) {
        this.context = context;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        targetGroupName = prefs.getString(KEY_TARGET_GROUP, DEFAULT_TARGET_GROUP);
    }

    public boolean isTargetGroup(String groupName) {
        return targetGroupName.equals(groupName);
    }

    public boolean isPotentialGroupName(String text) {
        return text != null && text.length() > 0 && text.length() < 50;
    }

    public void setTargetGroup(String groupName) {
        targetGroupName = groupName;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_TARGET_GROUP, groupName).apply();
    }

    public String getTargetGroup() {
        return targetGroupName;
    }
}

