package Pa;

import Ma.n;
import Ma.o;
import Ma.w;
import Oa.v;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class a extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f5853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5855d;

    a(v vVar, byte[] bArr, List list) {
        super(e(vVar, bArr, list));
        this.f5853b = vVar;
        this.f5855d = bArr;
        this.f5854c = list;
    }

    private static int e(v vVar, byte[] bArr, List list) {
        return n.k(Va.c.f8778a, vVar) + n.f(Va.c.f8780c, bArr) + n.l(Va.c.f8779b, list);
    }

    @Override // Ma.AbstractC0818f
    public void d(w wVar) {
        wVar.o(Va.c.f8778a, this.f5853b);
        wVar.V(Va.c.f8779b, this.f5854c);
        wVar.i0(Va.c.f8780c, this.f5855d);
    }
}
