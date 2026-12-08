package com.hackfire.holyzalith;

import android.app.Activity;
import android.os.Bundle;

/**
 * Minimal launcher entry point so Zalith's plugin scanner can discover this APK.
 */
public class PluginEntryActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();
    }
}
