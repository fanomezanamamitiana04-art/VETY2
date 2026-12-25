package com.vety2.messenger;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.util.Log;

public class VetyAccessibilityService extends AccessibilityService {

    private static final String TAG = "VETY2";

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;

        String packageName = String.valueOf(event.getPackageName());

        if (packageName.equals("com.facebook.orca")) {
            Log.d(TAG, "Messenger detected");
        }
    }

    @Override
    public void onInterrupt() {
        Log.d(TAG, "Accessibility interrupted");
    }
}
