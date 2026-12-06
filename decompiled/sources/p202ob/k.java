package p202ob;

import X9.g;
import Ya.f;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.C;
import p081fa.A;
import p081fa.w;
import p163lb.e;
import p189nb.a;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements A, w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f33493f = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f33494a = new C(f33493f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f33495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile a f33498e;

    private k(f fVar, e eVar, List list) {
        this.f33495b = fVar;
        this.f33496c = eVar;
        this.f33497d = list;
    }

    public static k b(f fVar, e eVar, List list) {
        return new k(fVar, eVar, list);
    }

    private void e() {
        this.f33494a.c(Level.FINE, "Measurement recorded for instrument " + this.f33496c.d() + " outside callback registered to instrument. Dropping measurement.");
    }

    @Override // p081fa.A
    public void a(long j10, g gVar) {
        a aVar = this.f33498e;
        if (aVar == null) {
            e();
            return;
        }
        for (a aVar2 : this.f33497d) {
            if (aVar2.d().equals(aVar)) {
                aVar2.e(gVar, j10);
            }
        }
    }

    e c() {
        return this.f33496c;
    }

    List d() {
        return this.f33497d;
    }
}
