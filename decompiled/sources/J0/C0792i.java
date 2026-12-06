package J0;

import com.google.common.collect.AbstractC1768x;
import java.util.List;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0792i implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1768x f4032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4033b;

    /* JADX INFO: renamed from: J0.i$a */
    private static final class a implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0 f4034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC1768x f4035b;

        public a(c0 c0Var, List list) {
            this.f4034a = c0Var;
            this.f4035b = AbstractC1768x.r(list);
        }

        @Override // J0.c0
        public boolean a(androidx.media3.exoplayer.W w10) {
            return this.f4034a.a(w10);
        }

        public AbstractC1768x b() {
            return this.f4035b;
        }

        @Override // J0.c0
        public long d() {
            return this.f4034a.d();
        }

        @Override // J0.c0
        public boolean e() {
            return this.f4034a.e();
        }

        @Override // J0.c0
        public long f() {
            return this.f4034a.f();
        }

        @Override // J0.c0
        public void h(long j10) {
            this.f4034a.h(j10);
        }
    }

    public C0792i(List list, List list2) {
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        AbstractC2240a.a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarN.a(new a((c0) list.get(i10), (List) list2.get(i10)));
        }
        this.f4032a = aVarN.k();
        this.f4033b = -9223372036854775807L;
    }

    @Override // J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        boolean zA;
        boolean z10 = false;
        do {
            long jD = d();
            if (jD == Long.MIN_VALUE) {
                return z10;
            }
            zA = false;
            for (int i10 = 0; i10 < this.f4032a.size(); i10++) {
                long jD2 = ((a) this.f4032a.get(i10)).d();
                boolean z11 = jD2 != Long.MIN_VALUE && jD2 <= w10.f14416a;
                if (jD2 == jD || z11) {
                    zA |= ((a) this.f4032a.get(i10)).a(w10);
                }
            }
            z10 |= zA;
        } while (zA);
        return z10;
    }

    @Override // J0.c0
    public long d() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f4032a.size(); i10++) {
            long jD = ((a) this.f4032a.get(i10)).d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // J0.c0
    public boolean e() {
        for (int i10 = 0; i10 < this.f4032a.size(); i10++) {
            if (((a) this.f4032a.get(i10)).e()) {
                return true;
            }
        }
        return false;
    }

    @Override // J0.c0
    public long f() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f4032a.size(); i10++) {
            a aVar = (a) this.f4032a.get(i10);
            long jF = aVar.f();
            if ((aVar.b().contains(1) || aVar.b().contains(2) || aVar.b().contains(4)) && jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
            if (jF != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jF);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f4033b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f4033b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // J0.c0
    public void h(long j10) {
        for (int i10 = 0; i10 < this.f4032a.size(); i10++) {
            ((a) this.f4032a.get(i10)).h(j10);
        }
    }
}
