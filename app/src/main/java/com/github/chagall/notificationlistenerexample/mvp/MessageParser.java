package com.github.chagall.notificationlistenerexample.mvp;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

public class MessageParser {
    public List<WechatMessage> parse(AccessibilityNodeInfo rootNode) {
        List<WechatMessage> messages = new ArrayList<>();
        
        if (rootNode == null) {
            return messages;
        }

        traverseNode(rootNode, messages);
        return messages;
    }

    private void traverseNode(AccessibilityNodeInfo node, List<WechatMessage> messages) {
        if (node == null) {
            return;
        }

        CharSequence text = node.getText();
        CharSequence contentDesc = node.getContentDescription();
        
        if (text != null && text.length() > 0) {
            String textStr = text.toString().trim();
            if (textStr.length() > 0 && isLikelyMessage(textStr)) {
                WechatMessage msg = new WechatMessage(
                    extractSender(node),
                    textStr,
                    System.currentTimeMillis(),
                    ""
                );
                messages.add(msg);
            }
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                traverseNode(child, messages);
                child.recycle();
            }
        }
    }

    private boolean isLikelyMessage(String text) {
        return text.length() > 0 && text.length() < 1000;
    }

    private String extractSender(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo parent = node.getParent();
        if (parent != null) {
            for (int i = 0; i < parent.getChildCount(); i++) {
                AccessibilityNodeInfo sibling = parent.getChild(i);
                if (sibling != null && sibling != node) {
                    CharSequence siblingText = sibling.getText();
                    if (siblingText != null && siblingText.length() > 0 && siblingText.length() < 50) {
                        return siblingText.toString();
                    }
                    sibling.recycle();
                }
            }
            parent.recycle();
        }
        return "未知";
    }
}

