package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends Service implements InterfaceC1211o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f14158a = new H(this);

    @Override // androidx.lifecycle.InterfaceC1211o
    public AbstractC1203g getLifecycle() {
        return this.f14158a.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.q.g(intent, "intent");
        this.f14158a.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f14158a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f14158a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i10) {
        this.f14158a.e();
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
