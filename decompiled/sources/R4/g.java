package R4;

import android.os.Bundle;
import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import kotlin.jvm.internal.q;
import p286v4.C2298a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1508v f6387a;

    public g(InterfaceC1508v interfaceC1508v) {
        this.f6387a = interfaceC1508v;
    }

    public void a(C2298a appCall) {
        q.g(appCall, "appCall");
        InterfaceC1508v interfaceC1508v = this.f6387a;
        if (interfaceC1508v != null) {
            interfaceC1508v.a();
        }
    }

    public void b(C2298a appCall, C1512z error) {
        q.g(appCall, "appCall");
        q.g(error, "error");
        InterfaceC1508v interfaceC1508v = this.f6387a;
        if (interfaceC1508v != null) {
            interfaceC1508v.b(error);
        }
    }

    public abstract void c(C2298a c2298a, Bundle bundle);
}
