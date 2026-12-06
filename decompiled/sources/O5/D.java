package O5;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static D f5440e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f5442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f5443c = new x(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5444d = 1;

    D(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f5442b = scheduledExecutorService;
        this.f5441a = context.getApplicationContext();
    }

    public static synchronized D b(Context context) {
        try {
            if (f5440e == null) {
                p077f6.e.a();
                f5440e = new D(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new Y5.b("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5440e;
    }

    private final synchronized int f() {
        int i10;
        i10 = this.f5444d;
        this.f5444d = i10 + 1;
        return i10;
    }

    private final synchronized AbstractC2263i g(A a10) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(a10.toString()));
            }
            if (!this.f5443c.g(a10)) {
                x xVar = new x(this, null);
                this.f5443c = xVar;
                xVar.g(a10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a10.f5437b.a();
    }

    public final AbstractC2263i c(int i10, Bundle bundle) {
        return g(new z(f(), i10, bundle));
    }

    public final AbstractC2263i d(int i10, Bundle bundle) {
        return g(new C(f(), i10, bundle));
    }
}
