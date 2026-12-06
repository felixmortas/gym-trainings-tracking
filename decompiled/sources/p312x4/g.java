package p312x4;

import A4.a;
import B4.e;
import com.facebook.M;
import p286v4.C2315s;
import p338z4.c;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f38211a = new g();

    private g() {
    }

    public static final void d() {
        if (M.q()) {
            C2315s.a(C2315s.b.CrashReport, new C2315s.a() { // from class: x4.d
                @Override // p286v4.C2315s.a
                public final void a(boolean z10) {
                    g.e(z10);
                }
            });
            C2315s.a(C2315s.b.ErrorReport, new C2315s.a() { // from class: x4.e
                @Override // p286v4.C2315s.a
                public final void a(boolean z10) {
                    g.f(z10);
                }
            });
            C2315s.a(C2315s.b.AnrReport, new C2315s.a() { // from class: x4.f
                @Override // p286v4.C2315s.a
                public final void a(boolean z10) {
                    g.g(z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(boolean z10) {
        if (z10) {
            c.f39130b.c();
            if (C2315s.g(C2315s.b.CrashShield)) {
                b.b();
                a.a();
            }
            if (C2315s.g(C2315s.b.ThreadCheck)) {
                C4.a.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(boolean z10) {
        if (z10) {
            e.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(boolean z10) {
        if (z10) {
            p325y4.e.c();
        }
    }
}
