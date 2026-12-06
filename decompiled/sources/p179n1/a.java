package p179n1;

import S0.AbstractC0886s;
import S0.InterfaceC0885q;
import S0.J;
import S0.K;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f32395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f32398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f32404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f32406l;

    private final class b implements J {
        private b() {
        }

        @Override // S0.J
        public J.a e(long j10) {
            return new J.a(new K(j10, N.q((a.this.f32396b + BigInteger.valueOf(a.this.f32398d.c(j10)).multiply(BigInteger.valueOf(a.this.f32397c - a.this.f32396b)).divide(BigInteger.valueOf(a.this.f32400f)).longValue()) - 30000, a.this.f32396b, a.this.f32397c - 1)));
        }

        @Override // S0.J
        public boolean h() {
            return true;
        }

        @Override // S0.J
        public long l() {
            return a.this.f32398d.b(a.this.f32400f);
        }
    }

    public a(i iVar, long j10, long j11, long j12, long j13, boolean z10) {
        AbstractC2240a.a(j10 >= 0 && j11 > j10);
        this.f32398d = iVar;
        this.f32396b = j10;
        this.f32397c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f32400f = j13;
            this.f32399e = 4;
        } else {
            this.f32399e = 0;
        }
        this.f32395a = new f();
    }

    private long i(InterfaceC0885q interfaceC0885q) throws IOException {
        if (this.f32403i == this.f32404j) {
            return -1L;
        }
        long position = interfaceC0885q.getPosition();
        if (!this.f32395a.d(interfaceC0885q, this.f32404j)) {
            long j10 = this.f32403i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f32395a.a(interfaceC0885q, false);
        interfaceC0885q.e();
        long j11 = this.f32402h;
        f fVar = this.f32395a;
        long j12 = fVar.f32425c;
        long j13 = j11 - j12;
        int i10 = fVar.f32430h + fVar.f32431i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f32404j = position;
            this.f32406l = j12;
        } else {
            this.f32403i = interfaceC0885q.getPosition() + ((long) i10);
            this.f32405k = this.f32395a.f32425c;
        }
        long j14 = this.f32404j;
        long j15 = this.f32403i;
        if (j14 - j15 < 100000) {
            this.f32404j = j15;
            return j15;
        }
        long position2 = interfaceC0885q.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f32404j;
        long j17 = this.f32403i;
        return N.q(position2 + ((j13 * (j16 - j17)) / (this.f32406l - this.f32405k)), j17, j16 - 1);
    }

    private void k(InterfaceC0885q interfaceC0885q) throws C {
        while (true) {
            this.f32395a.c(interfaceC0885q);
            this.f32395a.a(interfaceC0885q, false);
            f fVar = this.f32395a;
            if (fVar.f32425c > this.f32402h) {
                interfaceC0885q.e();
                return;
            } else {
                interfaceC0885q.j(fVar.f32430h + fVar.f32431i);
                this.f32403i = interfaceC0885q.getPosition();
                this.f32405k = this.f32395a.f32425c;
            }
        }
    }

    @Override // p179n1.g
    public long a(InterfaceC0885q interfaceC0885q) throws IOException {
        int i10 = this.f32399e;
        if (i10 == 0) {
            long position = interfaceC0885q.getPosition();
            this.f32401g = position;
            this.f32399e = 1;
            long j10 = this.f32397c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jI = i(interfaceC0885q);
                if (jI != -1) {
                    return jI;
                }
                this.f32399e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(interfaceC0885q);
            this.f32399e = 4;
            return -(this.f32405k + 2);
        }
        this.f32400f = j(interfaceC0885q);
        this.f32399e = 4;
        return this.f32401g;
    }

    @Override // p179n1.g
    public void c(long j10) {
        this.f32402h = N.q(j10, 0L, this.f32400f - 1);
        this.f32399e = 2;
        this.f32403i = this.f32396b;
        this.f32404j = this.f32397c;
        this.f32405k = 0L;
        this.f32406l = this.f32400f;
    }

    @Override // p179n1.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f32400f != 0) {
            return new b();
        }
        return null;
    }

    long j(InterfaceC0885q interfaceC0885q) throws C, EOFException {
        this.f32395a.b();
        if (!this.f32395a.c(interfaceC0885q)) {
            throw new EOFException();
        }
        this.f32395a.a(interfaceC0885q, false);
        f fVar = this.f32395a;
        interfaceC0885q.j(fVar.f32430h + fVar.f32431i);
        long j10 = this.f32395a.f32425c;
        while (true) {
            f fVar2 = this.f32395a;
            if ((fVar2.f32424b & 4) == 4 || !fVar2.c(interfaceC0885q) || interfaceC0885q.getPosition() >= this.f32397c || !this.f32395a.a(interfaceC0885q, true)) {
                break;
            }
            f fVar3 = this.f32395a;
            if (!AbstractC0886s.e(interfaceC0885q, fVar3.f32430h + fVar3.f32431i)) {
                break;
            }
            j10 = this.f32395a.f32425c;
        }
        return j10;
    }
}
