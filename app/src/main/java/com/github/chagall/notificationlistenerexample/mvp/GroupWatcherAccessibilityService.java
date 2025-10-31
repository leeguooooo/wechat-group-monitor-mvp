package com.github.chagall.notificationlistenerexample.mvp;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.util.Log;
import java.util.List;

public class GroupWatcherAccessibilityService extends AccessibilityService {
    private static final String TAG = "GroupWatcherService";
    private WechatGroupFilter groupFilter;
    private MessageStore messageStore;

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        Log.i(TAG, "service connected");
        groupFilter = new WechatGroupFilter(this);
        messageStore = new MessageStore(this);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) {
            return;
        }

        AccessibilityNodeInfo rootNode = getRootInActiveWindow();
        if (rootNode == null) {
            return;
        }

        try {
            String currentGroupName = findGroupName(rootNode);
            if (currentGroupName == null || !groupFilter.isTargetGroup(currentGroupName)) {
                return;
            }

            Log.d(TAG, "Target group detected: " + currentGroupName);
            List<WechatMessage> messages = parseMessages(rootNode);
            for (WechatMessage msg : messages) {
                messageStore.append(msg);
                Log.d(TAG, "Message captured: " + msg.sender + " -> " + msg.content);
            }
        } finally {
            rootNode.recycle();
        }
    }

    @Override
    public void onInterrupt() {
        Log.w(TAG, "service interrupted");
    }

    private String findGroupName(AccessibilityNodeInfo rootNode) {
        return findGroupNameRecursive(rootNode);
    }

    private String findGroupNameRecursive(AccessibilityNodeInfo node) {
        if (node == null) {
            return null;
        }

        CharSequence text = node.getText();
        if (text != null && text.length() > 0) {
            String textStr = text.toString();
            if (groupFilter.isPotentialGroupName(textStr)) {
                return textStr;
            }
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                String result = findGroupNameRecursive(child);
                child.recycle();
                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private List<WechatMessage> parseMessages(AccessibilityNodeInfo rootNode) {
        MessageParser parser = new MessageParser();
        return parser.parse(rootNode);
    }
}

