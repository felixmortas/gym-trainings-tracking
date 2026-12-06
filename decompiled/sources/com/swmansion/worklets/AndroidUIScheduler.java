package com.swmansion.worklets;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidUIScheduler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f27099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f27100b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f27101c = new Runnable() { // from class: com.swmansion.worklets.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f27104a.d();
        }
    };

    @DoNotStrip
    private final HybridData mHybridData = initHybrid();

    class a extends GuardedRunnable {
        a(JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            AndroidUIScheduler.this.f27101c.run();
        }
    }

    public AndroidUIScheduler(ReactApplicationContext reactApplicationContext) {
        this.f27099a = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        synchronized (this.f27100b) {
            try {
                if (this.f27100b.get()) {
                    triggerUI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private native HybridData initHybrid();

    @DoNotStrip
    private void scheduleTriggerOnUI() {
        UiThreadUtil.runOnUiThread(new a(this.f27099a.getExceptionHandler()));
    }

    public void c() {
        synchronized (this.f27100b) {
            this.f27100b.set(false);
            invalidate();
        }
    }

    public native void invalidate();

    public native void triggerUI();
}
