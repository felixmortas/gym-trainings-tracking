package com.facebook.reactnative.androidsdk;

import android.app.Activity;
import android.content.Intent;
import com.facebook.r;
import com.facebook.react.bridge.BaseActivityEventListener;

/* JADX INFO: loaded from: classes2.dex */
public class a extends BaseActivityEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f20451a = r.b.a();

    public r a() {
        return this.f20451a;
    }

    @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        this.f20451a.a(i10, i11, intent);
    }
}
