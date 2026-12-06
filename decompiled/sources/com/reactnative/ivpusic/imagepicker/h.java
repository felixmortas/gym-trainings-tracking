package com.reactnative.ivpusic.imagepicker;

import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Promise f26259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicInteger f26262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WritableArray f26263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26264f;

    h() {
    }

    private synchronized boolean a() {
        if (this.f26264f) {
            Log.w("image-crop-picker", "Skipping result, already sent...");
            return false;
        }
        if (this.f26259a != null) {
            return true;
        }
        Log.w("image-crop-picker", "Trying to notify success but promise is not set");
        return false;
    }

    synchronized void b(String str, String str2) {
        if (a()) {
            Log.e("image-crop-picker", "Promise rejected. " + str2);
            this.f26259a.reject(str, str2);
            this.f26264f = true;
        }
    }

    synchronized void c(String str, Throwable th) {
        if (a()) {
            Log.e("image-crop-picker", "Promise rejected. " + th.getMessage());
            this.f26259a.reject(str, th);
            this.f26264f = true;
        }
    }

    synchronized void d(WritableMap writableMap) {
        try {
            if (a()) {
                if (this.f26261c) {
                    this.f26263e.pushMap(writableMap);
                    if (this.f26262d.addAndGet(1) == this.f26260b) {
                        this.f26259a.resolve(this.f26263e);
                        this.f26264f = true;
                    }
                } else {
                    this.f26259a.resolve(writableMap);
                    this.f26264f = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void e(int i10) {
        this.f26260b = i10;
        this.f26262d = new AtomicInteger(0);
    }

    synchronized void f(Promise promise, boolean z10) {
        this.f26259a = promise;
        this.f26261c = z10;
        this.f26264f = false;
        this.f26260b = 0;
        this.f26262d = new AtomicInteger(0);
        if (z10) {
            this.f26263e = new WritableNativeArray();
        }
    }
}
