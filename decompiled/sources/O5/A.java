package O5;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p197o6.j f5437b = new p197o6.j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f5439d;

    A(int i10, int i11, Bundle bundle) {
        this.f5436a = i10;
        this.f5438c = i11;
        this.f5439d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(B b10) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + b10.toString());
        }
        this.f5437b.b(b10);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f5437b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f5438c + " id=" + this.f5436a + " oneWay=" + b() + "}";
    }
}
