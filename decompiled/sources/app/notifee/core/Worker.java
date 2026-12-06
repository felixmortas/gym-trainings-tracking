package app.notifee.core;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.google.common.util.concurrent.p;
import p031c2.E0;

/* JADX INFO: loaded from: classes.dex */
public class Worker extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.concurrent.futures.c.a f16789e;

    @Keep
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(androidx.concurrent.futures.c.a aVar) {
        this.f16789e = aVar;
        String strN = g().n("workType");
        if (strN == null) {
            Logger.d("Worker", "received task with no input key type.");
            aVar.b(c.a.c());
            return "Worker.startWork operation cancelled - no input.";
        }
        if (strN.equals("app.notifee.core.BlockStateBroadcastReceiver.WORKER")) {
            Logger.d("Worker", "received task with type " + strN);
            BlockStateBroadcastReceiver.d(g(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        if (strN.equals("app.notifee.core.NotificationManager.TRIGGER")) {
            E0.t(g(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        Logger.d("Worker", "unknown work type received: " + strN);
        aVar.b(c.a.c());
        return "Worker.startWork operation cancelled - unknown work type.";
    }

    @Override // androidx.work.c
    public void m() {
        androidx.concurrent.futures.c.a aVar = this.f16789e;
        if (aVar != null) {
            aVar.b(c.a.a());
        }
        this.f16789e = null;
    }

    @Override // androidx.work.c
    public p o() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0228c() { // from class: c2.h
            @Override // androidx.concurrent.futures.c.InterfaceC0228c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f17135a.r(aVar);
            }
        });
    }
}
