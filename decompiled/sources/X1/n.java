package X1;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f9321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f9322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f9323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f9324d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(Context context, p003a2.b taskExecutor) {
        this(context, taskExecutor, null, null, null, null, 60, null);
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
    }

    public final h a() {
        return this.f9321a;
    }

    public final c b() {
        return this.f9322b;
    }

    public final h c() {
        return this.f9323c;
    }

    public final h d() {
        return this.f9324d;
    }

    public n(Context context, p003a2.b taskExecutor, h batteryChargingTracker, c batteryNotLowTracker, h networkStateTracker, h storageNotLowTracker) {
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
        q.g(batteryChargingTracker, "batteryChargingTracker");
        q.g(batteryNotLowTracker, "batteryNotLowTracker");
        q.g(networkStateTracker, "networkStateTracker");
        q.g(storageNotLowTracker, "storageNotLowTracker");
        this.f9321a = batteryChargingTracker;
        this.f9322b = batteryNotLowTracker;
        this.f9323c = networkStateTracker;
        this.f9324d = storageNotLowTracker;
    }

    public /* synthetic */ n(Context context, p003a2.b bVar, h hVar, c cVar, h hVar2, h hVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        h aVar;
        c cVar2;
        h hVarA;
        h lVar;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            q.f(applicationContext, "context.applicationContext");
            aVar = new a(applicationContext, bVar);
        } else {
            aVar = hVar;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            q.f(applicationContext2, "context.applicationContext");
            cVar2 = new c(applicationContext2, bVar);
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            q.f(applicationContext3, "context.applicationContext");
            hVarA = k.a(applicationContext3, bVar);
        } else {
            hVarA = hVar2;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            q.f(applicationContext4, "context.applicationContext");
            lVar = new l(applicationContext4, bVar);
        } else {
            lVar = hVar3;
        }
        this(context, bVar, aVar, cVar2, hVarA, lVar);
    }
}
