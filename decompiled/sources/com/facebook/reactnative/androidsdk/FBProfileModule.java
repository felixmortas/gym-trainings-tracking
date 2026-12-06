package com.facebook.reactnative.androidsdk;

import com.facebook.a0;
import com.facebook.d0;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.module.annotations.ReactModule;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBProfileModule.NAME)
public class FBProfileModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBProfile";
    private d0 mProfileTracker;

    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Timer f20444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f20445b;

        a(Timer timer, Callback callback) {
            this.f20444a = timer;
            this.f20445b = callback;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f20444a.cancel();
            this.f20445b.invoke(new Object[0]);
        }
    }

    class b extends d0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Timer f20447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Callback f20448e;

        b(Timer timer, Callback callback) {
            this.f20447d = timer;
            this.f20448e = callback;
        }

        @Override // com.facebook.d0
        protected void b(a0 a0Var, a0 a0Var2) {
            this.f20447d.cancel();
            FBProfileModule.this.mProfileTracker.d();
            this.f20448e.invoke(f.m(a0Var2));
        }
    }

    public FBProfileModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void getCurrentProfile(Callback callback) {
        if (a0.j() != null) {
            callback.invoke(f.m(a0.j()));
            return;
        }
        Timer timer = new Timer();
        synchronized (timer) {
            timer.schedule(new a(timer, callback), 30000L);
            this.mProfileTracker = new b(timer, callback);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
