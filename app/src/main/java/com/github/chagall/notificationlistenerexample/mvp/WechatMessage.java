package com.github.chagall.notificationlistenerexample.mvp;

public class WechatMessage {
    public String sender;
    public String content;
    public long timestamp;
    public String groupName;

    public WechatMessage(String sender, String content, long timestamp, String groupName) {
        this.sender = sender != null ? sender : "";
        this.content = content != null ? content : "";
        this.timestamp = timestamp;
        this.groupName = groupName != null ? groupName : "";
    }
}

