package M0;

import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.O;
import java.util.ArrayList;
import java.util.List;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final O f4654b = O.d().f(new K6.f() { // from class: M0.c
        @Override // K6.f
        public final Object apply(Object obj) {
            return Long.valueOf(((p205p1.e) obj).f33583b);
        }
    }).a(O.d().g().f(new K6.f() { // from class: M0.d
        @Override // K6.f
        public final Object apply(Object obj) {
            return Long.valueOf(((p205p1.e) obj).f33584c);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4655a = new ArrayList();

    @Override // M0.a
    public AbstractC1768x a(long j10) {
        if (!this.f4655a.isEmpty()) {
            if (j10 >= ((p205p1.e) this.f4655a.get(0)).f33583b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f4655a.size(); i10++) {
                    p205p1.e eVar = (p205p1.e) this.f4655a.get(i10);
                    if (j10 >= eVar.f33583b && j10 < eVar.f33585d) {
                        arrayList.add(eVar);
                    }
                    if (j10 < eVar.f33583b) {
                        break;
                    }
                }
                AbstractC1768x abstractC1768xC = AbstractC1768x.C(f4654b, arrayList);
                AbstractC1768x.a aVarN = AbstractC1768x.n();
                for (int i11 = 0; i11 < abstractC1768xC.size(); i11++) {
                    aVarN.j(((p205p1.e) abstractC1768xC.get(i11)).f33582a);
                }
                return aVarN.k();
            }
        }
        return AbstractC1768x.w();
    }

    @Override // M0.a
    public boolean b(p205p1.e eVar, long j10) {
        AbstractC2240a.a(eVar.f33583b != -9223372036854775807L);
        AbstractC2240a.a(eVar.f33584c != -9223372036854775807L);
        boolean z10 = eVar.f33583b <= j10 && j10 < eVar.f33585d;
        for (int size = this.f4655a.size() - 1; size >= 0; size--) {
            if (eVar.f33583b >= ((p205p1.e) this.f4655a.get(size)).f33583b) {
                this.f4655a.add(size + 1, eVar);
                return z10;
            }
        }
        this.f4655a.add(0, eVar);
        return z10;
    }

    @Override // M0.a
    public long c(long j10) {
        if (this.f4655a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < ((p205p1.e) this.f4655a.get(0)).f33583b) {
            return -9223372036854775807L;
        }
        long jMax = ((p205p1.e) this.f4655a.get(0)).f33583b;
        for (int i10 = 0; i10 < this.f4655a.size(); i10++) {
            long j11 = ((p205p1.e) this.f4655a.get(i10)).f33583b;
            long j12 = ((p205p1.e) this.f4655a.get(i10)).f33585d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // M0.a
    public void clear() {
        this.f4655a.clear();
    }

    @Override // M0.a
    public long d(long j10) {
        long jMin = -9223372036854775807L;
        for (int i10 = 0; i10 < this.f4655a.size(); i10++) {
            long j11 = ((p205p1.e) this.f4655a.get(i10)).f33583b;
            long j12 = ((p205p1.e) this.f4655a.get(i10)).f33585d;
            if (j10 < j11) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // M0.a
    public void e(long j10) {
        int i10 = 0;
        while (i10 < this.f4655a.size()) {
            long j11 = ((p205p1.e) this.f4655a.get(i10)).f33583b;
            if (j10 > j11 && j10 > ((p205p1.e) this.f4655a.get(i10)).f33585d) {
                this.f4655a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
