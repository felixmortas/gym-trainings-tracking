package R5;

import P5.C0838b;
import S5.AbstractC0905q;
import S5.C0893e;
import S5.V;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends p171m6.d implements Q5.f.b, Q5.f.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Q5.a.AbstractC0132a f6424h = p158l6.d.f31827c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f6426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q5.a.AbstractC0132a f6427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f6428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0893e f6429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p158l6.e f6430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private F f6431g;

    public G(Context context, Handler handler, C0893e c0893e) {
        Q5.a.AbstractC0132a abstractC0132a = f6424h;
        this.f6425a = context;
        this.f6426b = handler;
        this.f6429e = (C0893e) AbstractC0905q.m(c0893e, "ClientSettings must not be null");
        this.f6428d = c0893e.g();
        this.f6427c = abstractC0132a;
    }

    static /* bridge */ /* synthetic */ void n0(G g10, p171m6.l lVar) {
        C0838b c0838bD = lVar.d();
        if (c0838bD.w()) {
            V v10 = (V) AbstractC0905q.l(lVar.j());
            C0838b c0838bD2 = v10.d();
            if (!c0838bD2.w()) {
                String strValueOf = String.valueOf(c0838bD2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                g10.f6431g.b(c0838bD2);
                g10.f6430f.disconnect();
                return;
            }
            g10.f6431g.a(v10.j(), g10.f6428d);
        } else {
            g10.f6431g.b(c0838bD);
        }
        g10.f6430f.disconnect();
    }

    @Override // R5.InterfaceC0856i
    public final void a(C0838b c0838b) {
        this.f6431g.b(c0838b);
    }

    @Override // R5.InterfaceC0851d
    public final void b(Bundle bundle) {
        this.f6430f.f(this);
    }

    @Override // R5.InterfaceC0851d
    public final void c(int i10) {
        this.f6431g.d(i10);
    }

    @Override // p171m6.f
    public final void c0(p171m6.l lVar) {
        this.f6426b.post(new E(this, lVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Q5.a$f, l6.e] */
    public final void o0(F f10) {
        p158l6.e eVar = this.f6430f;
        if (eVar != null) {
            eVar.disconnect();
        }
        this.f6429e.l(Integer.valueOf(System.identityHashCode(this)));
        Q5.a.AbstractC0132a abstractC0132a = this.f6427c;
        Context context = this.f6425a;
        Handler handler = this.f6426b;
        C0893e c0893e = this.f6429e;
        this.f6430f = abstractC0132a.c(context, handler.getLooper(), c0893e, c0893e.h(), this, this);
        this.f6431g = f10;
        Set set = this.f6428d;
        if (set == null || set.isEmpty()) {
            this.f6426b.post(new D(this));
        } else {
            this.f6430f.a();
        }
    }

    public final void p0() {
        p158l6.e eVar = this.f6430f;
        if (eVar != null) {
            eVar.disconnect();
        }
    }
}
