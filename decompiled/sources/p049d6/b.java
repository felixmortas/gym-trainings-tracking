package p049d6;

import M5.c;
import M5.d;
import M5.f;
import Q5.a;
import Q5.e;
import R5.InterfaceC0858k;
import S5.AbstractC0905q;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC1518f;
import p197o6.AbstractC2263i;
import p197o6.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends e implements M5.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a.g f27459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.AbstractC0132a f27460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a f27461m;

    static {
        a.g gVar = new a.g();
        f27459k = gVar;
        r rVar = new r();
        f27460l = rVar;
        f27461m = new a("Blockstore.API", rVar, gVar);
    }

    public b(Context context) {
        super(context, f27461m, a.d.f6156K, e.a.f6168c);
    }

    @Override // M5.b
    public final AbstractC2263i a(final f fVar) {
        return m(AbstractC1518f.a().d(c.f27465d, c.f27467f).b(new InterfaceC0858k() { // from class: d6.p
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                ((h) ((g) obj).F()).o0(new s(this.f27477a, (j) obj2), fVar);
            }
        }).e(1645).c(false).a());
    }

    @Override // M5.b
    public final AbstractC2263i b(final c cVar) {
        AbstractC0905q.m(cVar, "DeleteBytesRequest cannot be null");
        return m(AbstractC1518f.a().d(c.f27468g).b(new InterfaceC0858k() { // from class: d6.o
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                ((h) ((g) obj).F()).m0(new u(this.f27475a, (j) obj2), cVar);
            }
        }).c(false).e(1669).a());
    }

    @Override // M5.b
    public final AbstractC2263i c(final d dVar) {
        AbstractC0905q.m(dVar, "RetrieveBytesRequest cannot be null");
        return k(AbstractC1518f.a().d(c.f27469h).b(new InterfaceC0858k() { // from class: d6.q
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                ((h) ((g) obj).F()).n0(new t(this.f27479a, (j) obj2), dVar);
            }
        }).c(false).e(1668).a());
    }
}
