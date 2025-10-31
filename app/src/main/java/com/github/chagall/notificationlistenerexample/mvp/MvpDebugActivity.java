package com.github.chagall.notificationlistenerexample.mvp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.util.Log;
import com.github.chagall.notificationlistenerexample.R;

public class MvpDebugActivity extends Activity {
    private static final String TAG = "MvpDebugActivity";
    private TextView targetGroupText;
    private TextView storagePathText;
    private WechatGroupFilter groupFilter;
    private MessageStore messageStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mvp_debug);

        groupFilter = new WechatGroupFilter(this);
        messageStore = new MessageStore(this);

        targetGroupText = findViewById(R.id.target_group_text);
        storagePathText = findViewById(R.id.storage_path_text);

        Button btnOpenSettings = findViewById(R.id.btn_open_accessibility_settings);
        btnOpenSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
                startActivity(intent);
            }
        });

        Button btnRefresh = findViewById(R.id.btn_refresh_info);
        btnRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                refreshInfo();
            }
        });

        refreshInfo();
    }

    private void refreshInfo() {
        String targetGroup = groupFilter.getTargetGroup();
        String storagePath = messageStore.getStoragePath();

        targetGroupText.setText("目标群名: " + targetGroup);
        storagePathText.setText("存储路径: " + storagePath);

        Log.d(TAG, "Target group: " + targetGroup);
        Log.d(TAG, "Storage path: " + storagePath);
    }
}

