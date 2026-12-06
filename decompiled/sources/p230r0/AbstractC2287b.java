package p230r0;

import java.util.ArrayList;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: r0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2287b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f34911b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f34912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f34913d;

    protected AbstractC2287b(boolean z10) {
        this.f34910a = z10;
    }

    @Override // p230r0.g
    public final void m(C c10) {
        AbstractC2240a.e(c10);
        if (this.f34911b.contains(c10)) {
            return;
        }
        this.f34911b.add(c10);
        this.f34912c++;
    }

    protected final void o(int i10) {
        k kVar = (k) N.i(this.f34913d);
        for (int i11 = 0; i11 < this.f34912c; i11++) {
            ((C) this.f34911b.get(i11)).f(this, kVar, this.f34910a, i10);
        }
    }

    protected final void p() {
        k kVar = (k) N.i(this.f34913d);
        for (int i10 = 0; i10 < this.f34912c; i10++) {
            ((C) this.f34911b.get(i10)).g(this, kVar, this.f34910a);
        }
        this.f34913d = null;
    }

    protected final void q(k kVar) {
        for (int i10 = 0; i10 < this.f34912c; i10++) {
            ((C) this.f34911b.get(i10)).e(this, kVar, this.f34910a);
        }
    }

    protected final void r(k kVar) {
        this.f34913d = kVar;
        for (int i10 = 0; i10 < this.f34912c; i10++) {
            ((C) this.f34911b.get(i10)).a(this, kVar, this.f34910a);
        }
    }
}
