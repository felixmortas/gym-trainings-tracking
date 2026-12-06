package p205p1;

import K6.f;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.C;
import com.google.common.collect.O;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final O f33586c = O.d().f(new f() { // from class: p1.f
        @Override // K6.f
        public final Object apply(Object obj) {
            return Long.valueOf(g.g(((e) obj).f33583b));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1768x f33587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f33588b;

    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    public g(List list) {
        if (list.size() == 1) {
            e eVar = (e) C.g(list);
            long jG = g(eVar.f33583b);
            if (eVar.f33584c == -9223372036854775807L) {
                this.f33587a = AbstractC1768x.x(eVar.f33582a);
                this.f33588b = new long[]{jG};
                return;
            } else {
                this.f33587a = AbstractC1768x.y(eVar.f33582a, AbstractC1768x.w());
                this.f33588b = new long[]{jG, eVar.f33584c + jG};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f33588b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC1768x abstractC1768xC = AbstractC1768x.C(f33586c, list);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC1768xC.size(); i11++) {
            e eVar2 = (e) abstractC1768xC.get(i11);
            long jG2 = g(eVar2.f33583b);
            long j10 = eVar2.f33584c + jG2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j11 = this.f33588b[i12];
                if (j11 < jG2) {
                    this.f33588b[i10] = jG2;
                    arrayList.add(eVar2.f33582a);
                    i10++;
                } else if (j11 == jG2 && ((AbstractC1768x) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, eVar2.f33582a);
                } else {
                    q.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f33588b[i12] = jG2;
                    arrayList.set(i12, eVar2.f33582a);
                }
            } else {
                this.f33588b[i10] = jG2;
                arrayList.add(eVar2.f33582a);
                i10++;
            }
            if (eVar2.f33584c != -9223372036854775807L) {
                this.f33588b[i10] = j10;
                arrayList.add(AbstractC1768x.w());
                i10++;
            }
        }
        this.f33587a = AbstractC1768x.r(arrayList);
    }

    private static long g(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // p205p1.k
    public int a(long j10) {
        int iD = N.d(this.f33588b, j10, false, false);
        if (iD < this.f33587a.size()) {
            return iD;
        }
        return -1;
    }

    @Override // p205p1.k
    public long c(int i10) {
        AbstractC2240a.a(i10 < this.f33587a.size());
        return this.f33588b[i10];
    }

    @Override // p205p1.k
    public int e() {
        return this.f33587a.size();
    }

    @Override // p205p1.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC1768x b(long j10) {
        int iH = N.h(this.f33588b, j10, true, false);
        return iH == -1 ? AbstractC1768x.w() : (AbstractC1768x) this.f33587a.get(iH);
    }
}
