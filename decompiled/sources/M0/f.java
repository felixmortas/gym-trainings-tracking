package M0;

import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.C;
import java.util.ArrayList;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f4656a = new ArrayList();

    private int f(long j10) {
        for (int i10 = 0; i10 < this.f4656a.size(); i10++) {
            if (j10 < ((p205p1.e) this.f4656a.get(i10)).f33583b) {
                return i10;
            }
        }
        return this.f4656a.size();
    }

    @Override // M0.a
    public AbstractC1768x a(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return AbstractC1768x.w();
        }
        p205p1.e eVar = (p205p1.e) this.f4656a.get(iF - 1);
        long j11 = eVar.f33585d;
        return (j11 == -9223372036854775807L || j10 < j11) ? eVar.f33582a : AbstractC1768x.w();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // M0.a
    public boolean b(p205p1.e eVar, long j10) {
        boolean z10;
        AbstractC2240a.a(eVar.f33583b != -9223372036854775807L);
        if (eVar.f33583b <= j10) {
            long j11 = eVar.f33585d;
            if (j11 == -9223372036854775807L || j10 < j11) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        for (int size = this.f4656a.size() - 1; size >= 0; size--) {
            if (eVar.f33583b >= ((p205p1.e) this.f4656a.get(size)).f33583b) {
                this.f4656a.add(size + 1, eVar);
                return z10;
            }
            if (((p205p1.e) this.f4656a.get(size)).f33583b <= j10) {
                z10 = false;
            }
        }
        this.f4656a.add(0, eVar);
        return z10;
    }

    @Override // M0.a
    public long c(long j10) {
        if (this.f4656a.isEmpty() || j10 < ((p205p1.e) this.f4656a.get(0)).f33583b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f4656a.size(); i10++) {
            long j11 = ((p205p1.e) this.f4656a.get(i10)).f33583b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                p205p1.e eVar = (p205p1.e) this.f4656a.get(i10 - 1);
                long j12 = eVar.f33585d;
                return (j12 == -9223372036854775807L || j12 > j10) ? eVar.f33583b : j12;
            }
        }
        p205p1.e eVar2 = (p205p1.e) C.d(this.f4656a);
        long j13 = eVar2.f33585d;
        return (j13 == -9223372036854775807L || j10 < j13) ? eVar2.f33583b : j13;
    }

    @Override // M0.a
    public void clear() {
        this.f4656a.clear();
    }

    @Override // M0.a
    public long d(long j10) {
        if (this.f4656a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((p205p1.e) this.f4656a.get(0)).f33583b) {
            return ((p205p1.e) this.f4656a.get(0)).f33583b;
        }
        for (int i10 = 1; i10 < this.f4656a.size(); i10++) {
            p205p1.e eVar = (p205p1.e) this.f4656a.get(i10);
            if (j10 < eVar.f33583b) {
                long j11 = ((p205p1.e) this.f4656a.get(i10 - 1)).f33585d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= eVar.f33583b) ? eVar.f33583b : j11;
            }
        }
        long j12 = ((p205p1.e) C.d(this.f4656a)).f33585d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // M0.a
    public void e(long j10) {
        int iF = f(j10);
        if (iF > 0) {
            this.f4656a.subList(0, iF).clear();
        }
    }
}
