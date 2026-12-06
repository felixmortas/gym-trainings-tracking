package sc;

import kotlin.jvm.internal.q;
import nc.D;
import nc.v;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35712a = new a();

    private a() {
    }

    @Override // nc.v
    public D intercept(v.a chain) {
        q.g(chain, "chain");
        tc.g gVar = (tc.g) chain;
        return tc.g.c(gVar, 0, gVar.d().s(gVar), null, 0, 0, 0, 61, null).a(gVar.h());
    }
}
