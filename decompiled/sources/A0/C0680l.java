package A0;

import android.net.Uri;
import com.google.common.collect.c0;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: A0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0680l implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f203a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l0.x.f f204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r0.g.a f206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O0.k f208f;

    private u b(l0.x.f fVar) {
        r0.g.a aVarC = this.f206d;
        if (aVarC == null) {
            aVarC = new r0.m.b().c(this.f207e);
        }
        Uri uri = fVar.f31546c;
        J j10 = new J(uri == null ? null : uri.toString(), fVar.f31551h, aVarC);
        c0 it = fVar.f31548e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j10.e((String) entry.getKey(), (String) entry.getValue());
        }
        C0676h.b bVarF = new C0676h.b().g(fVar.f31544a, I.f109d).d(fVar.f31549f).e(fVar.f31550g).f(com.google.common.primitives.f.m(fVar.f31553j));
        O0.k kVar = this.f208f;
        if (kVar != null) {
            bVarF.c(kVar);
        }
        C0676h c0676hA = bVarF.a(j10);
        c0676hA.F(0, fVar.c());
        return c0676hA;
    }

    @Override // A0.w
    public u a(p152l0.x xVar) {
        u uVar;
        AbstractC2240a.e(xVar.f31494b);
        l0.x.f fVar = xVar.f31494b.f31589c;
        if (fVar == null) {
            return u.f229a;
        }
        synchronized (this.f203a) {
            try {
                if (!p191o0.N.c(fVar, this.f204b)) {
                    this.f204b = fVar;
                    this.f205c = b(fVar);
                }
                uVar = (u) AbstractC2240a.e(this.f205c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }
}
