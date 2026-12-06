package com.reactnativerestart;

import android.content.SharedPreferences;
import com.facebook.fbreact.specs.NativeRNRestartSpec;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.jakewharton.processphoenix.ProcessPhoenix;

/* JADX INFO: loaded from: classes2.dex */
public class RestartModule extends NativeRNRestartSpec {
    private static final String PREFERENCES_NAME = "react-native-restart";
    private static final String RESTART_REASON_KEY = "restartReason";
    private static String restartReason = null;
    private static boolean restartReasonInitialized = false;

    public RestartModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        initializeRestartReason();
    }

    private SharedPreferences getPreferences() {
        return getReactApplicationContext().getSharedPreferences(PREFERENCES_NAME, 0);
    }

    private void initializeRestartReason() {
        if (restartReasonInitialized) {
            return;
        }
        SharedPreferences preferences = getPreferences();
        if (preferences.contains(RESTART_REASON_KEY)) {
            restartReason = preferences.getString(RESTART_REASON_KEY, null);
            preferences.edit().remove(RESTART_REASON_KEY).commit();
        }
        restartReasonInitialized = true;
    }

    private void restartApp(String str) {
        restartReason = str;
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        if (str == null) {
            editorEdit.remove(RESTART_REASON_KEY);
        } else {
            editorEdit.putString(RESTART_REASON_KEY, str);
        }
        editorEdit.commit();
        ProcessPhoenix.b(getReactApplicationContext());
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void Restart(String str) {
        restartApp(str);
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void getReason(Promise promise) {
        promise.resolve(restartReason);
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void restart(String str) {
        restartApp(str);
    }
}
