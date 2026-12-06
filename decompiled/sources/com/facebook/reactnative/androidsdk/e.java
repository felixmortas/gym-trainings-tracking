package com.facebook.reactnative.androidsdk;

import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements InterfaceC1508v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Promise f20458a;

    public e(Promise promise) {
        this.f20458a = promise;
    }

    @Override // com.facebook.InterfaceC1508v
    public void a() {
        if (this.f20458a != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("isCancelled", true);
            this.f20458a.resolve(writableMapCreateMap);
            this.f20458a = null;
        }
    }

    @Override // com.facebook.InterfaceC1508v
    public void b(C1512z c1512z) {
        Promise promise = this.f20458a;
        if (promise != null) {
            promise.reject(c1512z);
            this.f20458a = null;
        }
    }
}
