package p309x1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p178n0.a;
import p191o0.AbstractC2240a;
import p191o0.N;
import p205p1.k;

/* JADX INFO: loaded from: classes.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f38093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f38094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f38095c;

    public j(List list) {
        this.f38093a = Collections.unmodifiableList(new ArrayList(list));
        this.f38094b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f38094b;
            jArr[i11] = dVar.f38064b;
            jArr[i11 + 1] = dVar.f38065c;
        }
        long[] jArr2 = this.f38094b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f38095c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p205p1.k
    public int a(long j10) {
        int iD = N.d(this.f38095c, j10, false, false);
        if (iD < this.f38095c.length) {
            return iD;
        }
        return -1;
    }

    @Override // p205p1.k
    public List b(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f38093a.size(); i10++) {
            long[] jArr = this.f38094b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = (d) this.f38093a.get(i10);
                a aVar = dVar.f38063a;
                if (aVar.f32345e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: x1.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((d) obj).f38064b, ((d) obj2).f38064b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((d) arrayList2.get(i12)).f38063a.a().h((-1) - i12, 1).a());
        }
        return arrayList;
    }

    @Override // p205p1.k
    public long c(int i10) {
        AbstractC2240a.a(i10 >= 0);
        AbstractC2240a.a(i10 < this.f38095c.length);
        return this.f38095c[i10];
    }

    @Override // p205p1.k
    public int e() {
        return this.f38095c.length;
    }
}
