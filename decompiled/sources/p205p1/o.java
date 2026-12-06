package p205p1;

import S0.E;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.O;
import S0.r;
import com.google.common.primitives.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class o implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f33592a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2212t f33594c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f33598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f33599h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f33593b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f33597f = N.f33114f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f33596e = new B();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33595d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f33600i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f33601j = N.f33115g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33602k = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f33603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f33604b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f33603a, bVar.f33603a);
        }

        private b(long j10, byte[] bArr) {
            this.f33603a = j10;
            this.f33604b = bArr;
        }
    }

    public o(s sVar, C2212t c2212t) {
        this.f33592a = sVar;
        this.f33594c = c2212t.a().o0("application/x-media3-cues").O(c2212t.f31420n).S(sVar.c()).K();
    }

    public static /* synthetic */ void c(o oVar, e eVar) {
        oVar.getClass();
        b bVar = new b(eVar.f33583b, oVar.f33593b.a(eVar.f33582a, eVar.f33584c));
        oVar.f33595d.add(bVar);
        long j10 = oVar.f33602k;
        if (j10 == -9223372036854775807L || eVar.f33583b >= j10) {
            oVar.l(bVar);
        }
    }

    private void e() throws C {
        try {
            long j10 = this.f33602k;
            this.f33592a.a(this.f33597f, 0, this.f33599h, j10 != -9223372036854775807L ? s.b.c(j10) : s.b.b(), new InterfaceC2247h() { // from class: p1.n
                @Override // p191o0.InterfaceC2247h
                public final void accept(Object obj) {
                    o.c(this.f33591a, (e) obj);
                }
            });
            Collections.sort(this.f33595d);
            this.f33601j = new long[this.f33595d.size()];
            for (int i10 = 0; i10 < this.f33595d.size(); i10++) {
                this.f33601j[i10] = ((b) this.f33595d.get(i10)).f33603a;
            }
            this.f33597f = N.f33114f;
        } catch (RuntimeException e10) {
            throw C.a("SubtitleParser failed.", e10);
        }
    }

    private boolean g(InterfaceC0885q interfaceC0885q) {
        byte[] bArr = this.f33597f;
        if (bArr.length == this.f33599h) {
            this.f33597f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f33597f;
        int i10 = this.f33599h;
        int i11 = interfaceC0885q.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f33599h += i11;
        }
        long length = interfaceC0885q.getLength();
        return (length != -1 && ((long) this.f33599h) == length) || i11 == -1;
    }

    private boolean h(InterfaceC0885q interfaceC0885q) {
        return interfaceC0885q.b((interfaceC0885q.getLength() > (-1L) ? 1 : (interfaceC0885q.getLength() == (-1L) ? 0 : -1)) != 0 ? f.d(interfaceC0885q.getLength()) : 1024) == -1;
    }

    private void k() {
        long j10 = this.f33602k;
        for (int iH = j10 == -9223372036854775807L ? 0 : N.h(this.f33601j, j10, true, true); iH < this.f33595d.size(); iH++) {
            l((b) this.f33595d.get(iH));
        }
    }

    private void l(b bVar) {
        AbstractC2240a.i(this.f33598g);
        int length = bVar.f33604b.length;
        this.f33596e.R(bVar.f33604b);
        this.f33598g.c(this.f33596e, length);
        this.f33598g.a(bVar.f33603a, 1, length, 0, null);
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        int i10 = this.f33600i;
        AbstractC2240a.g((i10 == 0 || i10 == 5) ? false : true);
        this.f33602k = j11;
        if (this.f33600i == 2) {
            this.f33600i = 1;
        }
        if (this.f33600i == 4) {
            this.f33600i = 3;
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        AbstractC2240a.g(this.f33600i == 0);
        O oB = rVar.b(0, 3);
        this.f33598g = oB;
        oB.d(this.f33594c);
        rVar.r();
        rVar.j(new E(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f33600i = 1;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        int i11 = this.f33600i;
        AbstractC2240a.g((i11 == 0 || i11 == 5) ? false : true);
        if (this.f33600i == 1) {
            int iD = interfaceC0885q.getLength() != -1 ? f.d(interfaceC0885q.getLength()) : 1024;
            if (iD > this.f33597f.length) {
                this.f33597f = new byte[iD];
            }
            this.f33599h = 0;
            this.f33600i = 2;
        }
        if (this.f33600i == 2 && g(interfaceC0885q)) {
            e();
            this.f33600i = 4;
        }
        if (this.f33600i == 3 && h(interfaceC0885q)) {
            k();
            this.f33600i = 4;
        }
        return this.f33600i == 4 ? -1 : 0;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return true;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
        if (this.f33600i == 5) {
            return;
        }
        this.f33592a.reset();
        this.f33600i = 5;
    }
}
