package p250s7;

import java.util.Iterator;
import java.util.LinkedList;
import p263t7.a;

/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f35679e = new f(g.f35684b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f35681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35683d;

    private f(g gVar, int i10, int i11, int i12) {
        this.f35681b = gVar;
        this.f35680a = i10;
        this.f35682c = i11;
        this.f35683d = i12;
    }

    f a(int i10) {
        int i11;
        g gVarA = this.f35681b;
        int i12 = this.f35680a;
        int i13 = this.f35683d;
        if (i12 == 4 || i12 == 2) {
            int i14 = d.f35672c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f35682c;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i12, i17 + 1, i13 + i11);
        return fVar.f35682c == 2078 ? fVar.b(i10 + 1) : fVar;
    }

    f b(int i10) {
        int i11 = this.f35682c;
        return i11 == 0 ? this : new f(this.f35681b.b(i10 - i11, i11), this.f35680a, 0, this.f35683d);
    }

    int c() {
        return this.f35682c;
    }

    int d() {
        return this.f35683d;
    }

    int e() {
        return this.f35680a;
    }

    boolean f(f fVar) {
        int i10;
        int i11 = this.f35683d + (d.f35672c[this.f35680a][fVar.f35680a] >> 16);
        int i12 = fVar.f35682c;
        if (i12 > 0 && ((i10 = this.f35682c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= fVar.f35683d;
    }

    f g(int i10, int i11) {
        int i12 = this.f35683d;
        g gVarA = this.f35681b;
        int i13 = this.f35680a;
        if (i10 != i13) {
            int i14 = d.f35672c[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new f(gVarA.a(i11, i17), i10, 0, i12 + i17);
    }

    f h(int i10, int i11) {
        g gVar = this.f35681b;
        int i12 = this.f35680a;
        int i13 = i12 == 2 ? 4 : 5;
        return new f(gVar.a(d.f35674e[i12][i10], i13).a(i11, 5), this.f35680a, 0, this.f35683d + i13 + 5);
    }

    a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f35681b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        a aVar = new a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f35671b[this.f35680a], Integer.valueOf(this.f35683d), Integer.valueOf(this.f35682c));
    }
}
