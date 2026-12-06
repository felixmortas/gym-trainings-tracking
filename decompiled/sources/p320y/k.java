package p320y;

import java.util.ArrayList;
import p307x.f;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f38397h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f38400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f38401d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f38403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f38404g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38398a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38399b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f38402e = new ArrayList();

    public k(m mVar, int i10) {
        this.f38400c = null;
        this.f38401d = null;
        int i11 = f38397h;
        this.f38403f = i11;
        f38397h = i11 + 1;
        this.f38400c = mVar;
        this.f38401d = mVar;
        this.f38404g = i10;
    }

    private long c(f fVar, long j10) {
        m mVar = fVar.f38376d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f38383k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f38383k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f38376d != mVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f38378f) + j10));
                }
            }
        }
        if (fVar != mVar.f38416i) {
            return jMin;
        }
        long j11 = j10 - mVar.j();
        return Math.min(Math.min(jMin, c(mVar.f38415h, j11)), j11 - ((long) mVar.f38415h.f38378f));
    }

    private long d(f fVar, long j10) {
        m mVar = fVar.f38376d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f38383k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f38383k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f38376d != mVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f38378f) + j10));
                }
            }
        }
        if (fVar != mVar.f38415h) {
            return jMax;
        }
        long j11 = j10 + mVar.j();
        return Math.max(Math.max(jMax, d(mVar.f38416i, j11)), j11 - ((long) mVar.f38416i.f38378f));
    }

    public void a(m mVar) {
        this.f38402e.add(mVar);
        this.f38401d = mVar;
    }

    public long b(f fVar, int i10) {
        long j10;
        int i11;
        m mVar = this.f38400c;
        if (mVar instanceof c) {
            if (((c) mVar).f38413f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(mVar instanceof j)) {
                return 0L;
            }
        } else if (!(mVar instanceof l)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f37597e : fVar.f37599f).f38415h;
        f fVar3 = (i10 == 0 ? fVar.f37597e : fVar.f37599f).f38416i;
        boolean zContains = mVar.f38415h.f38384l.contains(fVar2);
        boolean zContains2 = this.f38400c.f38416i.f38384l.contains(fVar3);
        long j11 = this.f38400c.j();
        if (zContains && zContains2) {
            long jD = d(this.f38400c.f38415h, 0L);
            long jC = c(this.f38400c.f38416i, 0L);
            long j12 = jD - j11;
            m mVar2 = this.f38400c;
            int i12 = mVar2.f38416i.f38378f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = mVar2.f38415h.f38378f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fO = mVar2.f38409b.o(i10);
            float f10 = fO > 0.0f ? (long) ((j13 / fO) + (j12 / (1.0f - fO))) : 0L;
            long j14 = ((long) ((f10 * fO) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fO)) + 0.5f));
            m mVar3 = this.f38400c;
            j10 = ((long) mVar3.f38415h.f38378f) + j14;
            i11 = mVar3.f38416i.f38378f;
        } else {
            if (zContains) {
                f fVar4 = this.f38400c.f38415h;
                return Math.max(d(fVar4, fVar4.f38378f), ((long) this.f38400c.f38415h.f38378f) + j11);
            }
            if (zContains2) {
                f fVar5 = this.f38400c.f38416i;
                return Math.max(-c(fVar5, fVar5.f38378f), ((long) (-this.f38400c.f38416i.f38378f)) + j11);
            }
            m mVar4 = this.f38400c;
            j10 = ((long) mVar4.f38415h.f38378f) + mVar4.j();
            i11 = this.f38400c.f38416i.f38378f;
        }
        return j10 - ((long) i11);
    }
}
