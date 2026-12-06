package p013ac;

import Ab.g;
import Tb.AbstractC0937k0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends AbstractC0937k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f10449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f10451h = s1();

    public f(int i10, int i11, long j10, String str) {
        this.f10447d = i10;
        this.f10448e = i11;
        this.f10449f = j10;
        this.f10450g = str;
    }

    private final a s1() {
        return new a(this.f10447d, this.f10448e, this.f10449f, this.f10450g);
    }

    @Override // Tb.G
    public void o1(g gVar, Runnable runnable) {
        a.v(this.f10451h, runnable, null, false, 6, null);
    }

    @Override // Tb.G
    public void p1(g gVar, Runnable runnable) {
        a.v(this.f10451h, runnable, null, true, 2, null);
    }

    public final void t1(Runnable runnable, i iVar, boolean z10) {
        this.f10451h.o(runnable, iVar, z10);
    }
}
