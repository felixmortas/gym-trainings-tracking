package com.facebook.react.modules.core;

/* JADX INFO: loaded from: classes.dex */
public interface PermissionAwareActivity {
    int checkPermission(String str, int i10, int i11);

    int checkSelfPermission(String str);

    void requestPermissions(String[] strArr, int i10, PermissionListener permissionListener);

    boolean shouldShowRequestPermissionRationale(String str);
}
