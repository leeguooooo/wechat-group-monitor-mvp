package com.github.chagall.notificationlistenerexample.mvp;

import android.content.Context;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MessageStore {
    private static final String TAG = "MessageStore";
    private static final String SUB_DIR = "wechat-mvp";
    private Context context;

    public MessageStore(Context context) {
        this.context = context;
    }

    public void append(WechatMessage message) {
        File dir = context.getExternalFilesDir(SUB_DIR);
        if (dir == null) {
            Log.e(TAG, "External files dir not available");
            return;
        }

        if (!dir.exists()) {
            dir.mkdirs();
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        String fileName = "messages-" + dateFormat.format(new Date()) + ".jsonl";
        File file = new File(dir, fileName);

        try {
            FileWriter writer = new FileWriter(file, true);
            JSONObject json = new JSONObject();
            json.put("timestamp", message.timestamp);
            json.put("sender", message.sender);
            json.put("content", message.content);
            json.put("groupName", message.groupName);
            json.put("contentHash", message.content.hashCode());
            
            writer.append(json.toString());
            writer.append("\n");
            writer.close();
            
            Log.d(TAG, "Message written to: " + file.getAbsolutePath());
        } catch (IOException | JSONException e) {
            Log.e(TAG, "Failed to write message", e);
        }
    }

    public String getStoragePath() {
        File dir = context.getExternalFilesDir(SUB_DIR);
        return dir != null ? dir.getAbsolutePath() : "N/A";
    }
}

