package p096gb;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.C;
import p081fa.B;
import p081fa.InterfaceC1986a;
import p081fa.u;
import p081fa.v;
import p081fa.x;
import p081fa.y;
import p081fa.z;
import p202ob.e;

/* JADX INFO: loaded from: classes2.dex */
class L implements u, y, v, z, x, B, InterfaceC1986a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f28737e = Logger.getLogger(L.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f28739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f28740c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f28738a = new C(f28737e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f28741d = new AtomicBoolean(false);

    L(E e10, e eVar) {
        this.f28739b = e10;
        this.f28740c = eVar;
    }

    @Override // p081fa.u, java.lang.AutoCloseable
    public void close() {
        if (this.f28741d.compareAndSet(false, true)) {
            this.f28739b.k(this.f28740c);
            return;
        }
        this.f28738a.c(Level.WARNING, this.f28740c + " has called close() multiple times.");
    }

    public String toString() {
        return "SdkObservableInstrument{callback=" + this.f28740c + "}";
    }
}
