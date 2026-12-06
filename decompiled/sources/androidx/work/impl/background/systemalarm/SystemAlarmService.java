package androidx.work.impl.background.systemalarm;

import T1.k;
import Z1.x;
import android.content.Intent;
import androidx.lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends r implements g.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16586d = k.i("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f16587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16588c;

    private void e() {
        g gVar = new g(this);
        this.f16587b = gVar;
        gVar.l(this);
    }

    @Override // androidx.work.impl.background.systemalarm.g.c
    public void b() {
        this.f16588c = true;
        k.e().a(f16586d, "All commands completed in dispatcher");
        x.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f16588c = false;
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f16588c = true;
        this.f16587b.j();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f16588c) {
            k.e().f(f16586d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f16587b.j();
            e();
            this.f16588c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f16587b.a(intent, i11);
        return 3;
    }
}
