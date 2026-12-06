package kc;

import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
final class Q extends M {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final jc.v f30896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f30897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f30898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f30899n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(jc.b json, jc.v value) {
        super(json, value, null, null, 12, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(value, "value");
        this.f30896k = value;
        List listF0 = AbstractC2399p.F0(s0().keySet());
        this.f30897l = listF0;
        this.f30898m = listF0.size() * 2;
        this.f30899n = -1;
    }

    @Override // kc.M, ic.S
    protected String a0(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return (String) this.f30897l.get(i10 / 2);
    }

    @Override // kc.M, kc.AbstractC2156c, p111hc.c
    public void c(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
    }

    @Override // kc.M, kc.AbstractC2156c
    protected jc.i e0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        return this.f30899n % 2 == 0 ? jc.j.c(tag) : (jc.i) p306wb.L.i(s0(), tag);
    }

    @Override // kc.M, p111hc.c
    public int q(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        int i10 = this.f30899n;
        if (i10 >= this.f30898m - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f30899n = i11;
        return i11;
    }

    @Override // kc.M, kc.AbstractC2156c
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public jc.v s0() {
        return this.f30896k;
    }
}
