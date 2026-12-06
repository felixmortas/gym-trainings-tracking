package Dc;

import Cc.AbstractC0719j;
import Cc.AbstractC0721l;
import Cc.InterfaceC0716g;
import Cc.N;
import Cc.a0;
import Rb.AbstractC0864a;
import Rb.m;
import io.sentry.metrics.MetricsBatchProcessor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.I;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p345zb.a.a(((i) obj).b(), ((i) obj2).b());
        }
    }

    static final class b extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ G f1663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f1664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ I f1665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC0716g f1666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ I f1667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ I f1668f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ J f1669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ J f1670h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ J f1671i;

        static final class a extends r implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ J f1672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC0716g f1673b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ J f1674c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ J f1675d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(J j10, InterfaceC0716g interfaceC0716g, J j11, J j12) {
                super(2);
                this.f1672a = j10;
                this.f1673b = interfaceC0716g;
                this.f1674c = j11;
                this.f1675d = j12;
            }

            public final void a(int i10, long j10) throws IOException {
                if (i10 == 1) {
                    J j11 = this.f1672a;
                    if (j11.f30994a != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (j10 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    j11.f30994a = Long.valueOf(this.f1673b.h0());
                    this.f1674c.f30994a = Long.valueOf(this.f1673b.h0());
                    this.f1675d.f30994a = Long.valueOf(this.f1673b.h0());
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                a(((Number) obj).intValue(), ((Number) obj2).longValue());
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(G g10, long j10, I i10, InterfaceC0716g interfaceC0716g, I i11, I i12, J j11, J j12, J j13) {
            super(2);
            this.f1663a = g10;
            this.f1664b = j10;
            this.f1665c = i10;
            this.f1666d = interfaceC0716g;
            this.f1667e = i11;
            this.f1668f = i12;
            this.f1669g = j11;
            this.f1670h = j12;
            this.f1671i = j13;
        }

        public final void a(int i10, long j10) throws IOException {
            if (i10 != 1) {
                if (i10 != 10) {
                    return;
                }
                if (j10 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                this.f1666d.skip(4L);
                InterfaceC0716g interfaceC0716g = this.f1666d;
                j.i(interfaceC0716g, (int) (j10 - 4), new a(this.f1669g, interfaceC0716g, this.f1670h, this.f1671i));
                return;
            }
            G g10 = this.f1663a;
            if (g10.f30991a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            g10.f30991a = true;
            if (j10 < this.f1664b) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            I i11 = this.f1665c;
            long jH0 = i11.f30993a;
            if (jH0 == 4294967295L) {
                jH0 = this.f1666d.h0();
            }
            i11.f30993a = jH0;
            I i12 = this.f1667e;
            i12.f30993a = i12.f30993a == 4294967295L ? this.f1666d.h0() : 0L;
            I i13 = this.f1668f;
            i13.f30993a = i13.f30993a == 4294967295L ? this.f1666d.h0() : 0L;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            a(((Number) obj).intValue(), ((Number) obj2).longValue());
            return H.f36859a;
        }
    }

    static final class c extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0716g f1676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f1677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J f1678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ J f1679d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC0716g interfaceC0716g, J j10, J j11, J j12) {
            super(2);
            this.f1676a = interfaceC0716g;
            this.f1677b = j10;
            this.f1678c = j11;
            this.f1679d = j12;
        }

        public final void a(int i10, long j10) throws IOException {
            if (i10 == 21589) {
                if (j10 < 1) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                byte b10 = this.f1676a.readByte();
                boolean z10 = (b10 & 1) == 1;
                boolean z11 = (b10 & 2) == 2;
                boolean z12 = (b10 & 4) == 4;
                InterfaceC0716g interfaceC0716g = this.f1676a;
                long j11 = z10 ? 5L : 1L;
                if (z11) {
                    j11 += 4;
                }
                if (z12) {
                    j11 += 4;
                }
                if (j10 < j11) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                if (z10) {
                    this.f1677b.f30994a = Integer.valueOf(interfaceC0716g.a1());
                }
                if (z11) {
                    this.f1678c.f30994a = Integer.valueOf(this.f1676a.a1());
                }
                if (z12) {
                    this.f1679d.f30994a = Integer.valueOf(this.f1676a.a1());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            a(((Number) obj).intValue(), ((Number) obj2).longValue());
            return H.f36859a;
        }
    }

    private static final Map b(List list) {
        N nE = N.a.e(N.f1380b, "/", false, 1, null);
        Map mapM = L.m(w.a(nE, new i(nE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (i iVar : AbstractC2399p.y0(list, new a())) {
            if (((i) mapM.put(iVar.b(), iVar)) == null) {
                while (true) {
                    N nK = iVar.b().k();
                    if (nK == null) {
                        break;
                    }
                    i iVar2 = (i) mapM.get(nK);
                    if (iVar2 != null) {
                        iVar2.c().add(iVar.b());
                        break;
                    }
                    i iVar3 = new i(nK, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapM.put(nK, iVar3);
                    iVar3.c().add(iVar.b());
                    iVar = iVar3;
                }
            }
        }
        return mapM;
    }

    public static final Long c(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(k.a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final long d(long j10) {
        return (j10 / ((long) MetricsBatchProcessor.MAX_QUEUE_SIZE)) - 11644473600000L;
    }

    private static final String e(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, AbstractC0864a.a(16));
        q.f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public static final a0 f(N zipPath, AbstractC0721l fileSystem, Function1 predicate) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        q.g(zipPath, "zipPath");
        q.g(fileSystem, "fileSystem");
        q.g(predicate, "predicate");
        AbstractC0719j abstractC0719jI = fileSystem.i(zipPath);
        try {
            long jD0 = abstractC0719jI.d0() - ((long) 22);
            if (jD0 < 0) {
                throw new IOException("not a zip: size=" + abstractC0719jI.d0());
            }
            long jMax = Math.max(jD0 - 65536, 0L);
            do {
                InterfaceC0716g interfaceC0716gD = Cc.H.d(abstractC0719jI.f0(jD0));
                try {
                    if (interfaceC0716gD.a1() == 101010256) {
                        f fVarH = h(interfaceC0716gD);
                        String strS0 = interfaceC0716gD.s0(fVarH.b());
                        interfaceC0716gD.close();
                        long j10 = jD0 - ((long) 20);
                        Throwable th4 = null;
                        if (j10 > 0) {
                            InterfaceC0716g interfaceC0716gD2 = Cc.H.d(abstractC0719jI.f0(j10));
                            try {
                                if (interfaceC0716gD2.a1() == 117853008) {
                                    int iA1 = interfaceC0716gD2.a1();
                                    long jH0 = interfaceC0716gD2.h0();
                                    if (interfaceC0716gD2.a1() != 1 || iA1 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC0716g interfaceC0716gD3 = Cc.H.d(abstractC0719jI.f0(jH0));
                                    try {
                                        int iA2 = interfaceC0716gD3.a1();
                                        if (iA2 != 101075792) {
                                            throw new IOException("bad zip: expected " + e(101075792) + " but was " + e(iA2));
                                        }
                                        fVarH = l(interfaceC0716gD3, fVarH);
                                        H h10 = H.f36859a;
                                        if (interfaceC0716gD3 != null) {
                                            try {
                                                interfaceC0716gD3.close();
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                            }
                                        }
                                        th3 = null;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th6) {
                                        if (interfaceC0716gD3 != null) {
                                            try {
                                                interfaceC0716gD3.close();
                                            } catch (Throwable th7) {
                                                try {
                                                    AbstractC2327e.a(th6, th7);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    fVarH = fVarH;
                                                    if (interfaceC0716gD2 != null) {
                                                        try {
                                                            interfaceC0716gD2.close();
                                                        } catch (Throwable th9) {
                                                            AbstractC2327e.a(th, th9);
                                                        }
                                                    }
                                                    th2 = th;
                                                }
                                            }
                                        }
                                        th3 = th6;
                                        fVarH = fVarH;
                                    }
                                }
                                H h11 = H.f36859a;
                                if (interfaceC0716gD2 != null) {
                                    try {
                                        interfaceC0716gD2.close();
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                                th2 = null;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC0716g interfaceC0716gD4 = Cc.H.d(abstractC0719jI.f0(fVarH.a()));
                        try {
                            long jC = fVarH.c();
                            for (long j11 = 0; j11 < jC; j11++) {
                                i iVarG = g(interfaceC0716gD4);
                                if (iVarG.i() >= fVarH.a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) predicate.invoke(iVarG)).booleanValue()) {
                                    arrayList.add(iVarG);
                                }
                            }
                            H h12 = H.f36859a;
                            if (interfaceC0716gD4 != null) {
                                try {
                                    interfaceC0716gD4.close();
                                } catch (Throwable th12) {
                                    th4 = th12;
                                }
                            }
                        } catch (Throwable th13) {
                            if (interfaceC0716gD4 != null) {
                                try {
                                    interfaceC0716gD4.close();
                                } catch (Throwable th14) {
                                    AbstractC2327e.a(th13, th14);
                                }
                            }
                            th4 = th13;
                        }
                        if (th4 != null) {
                            throw th4;
                        }
                        a0 a0Var = new a0(zipPath, fileSystem, b(arrayList), strS0);
                        if (abstractC0719jI != null) {
                            try {
                                abstractC0719jI.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return a0Var;
                    }
                    interfaceC0716gD.close();
                    jD0--;
                } catch (Throwable th15) {
                    interfaceC0716gD.close();
                    throw th15;
                }
            } while (jD0 >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th16) {
            if (abstractC0719jI == null) {
                throw th16;
            }
            try {
                abstractC0719jI.close();
                throw th16;
            } catch (Throwable th17) {
                AbstractC2327e.a(th16, th17);
                throw th16;
            }
        }
    }

    public static final i g(InterfaceC0716g interfaceC0716g) throws IOException {
        q.g(interfaceC0716g, "<this>");
        int iA1 = interfaceC0716g.a1();
        if (iA1 != 33639248) {
            throw new IOException("bad zip: expected " + e(33639248) + " but was " + e(iA1));
        }
        interfaceC0716g.skip(4L);
        short sG0 = interfaceC0716g.g0();
        int i10 = sG0 & 65535;
        if ((sG0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        int iG0 = interfaceC0716g.g0() & 65535;
        int iG1 = interfaceC0716g.g0() & 65535;
        int iG2 = interfaceC0716g.g0() & 65535;
        long jA1 = ((long) interfaceC0716g.a1()) & 4294967295L;
        I i11 = new I();
        i11.f30993a = ((long) interfaceC0716g.a1()) & 4294967295L;
        I i12 = new I();
        i12.f30993a = ((long) interfaceC0716g.a1()) & 4294967295L;
        int iG3 = interfaceC0716g.g0() & 65535;
        int iG4 = interfaceC0716g.g0() & 65535;
        int iG5 = interfaceC0716g.g0() & 65535;
        interfaceC0716g.skip(8L);
        I i13 = new I();
        i13.f30993a = ((long) interfaceC0716g.a1()) & 4294967295L;
        String strS0 = interfaceC0716g.s0(iG3);
        if (m.M(strS0, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = i12.f30993a == 4294967295L ? 8 : 0L;
        if (i11.f30993a == 4294967295L) {
            j10 += (long) 8;
        }
        if (i13.f30993a == 4294967295L) {
            j10 += (long) 8;
        }
        long j11 = j10;
        J j12 = new J();
        J j13 = new J();
        J j14 = new J();
        G g10 = new G();
        i(interfaceC0716g, iG4, new b(g10, j11, i12, interfaceC0716g, i11, i13, j12, j13, j14));
        if (j11 <= 0 || g10.f30991a) {
            return new i(N.a.e(N.f1380b, "/", false, 1, null).n(strS0), m.w(strS0, "/", false, 2, null), interfaceC0716g.s0(iG5), jA1, i11.f30993a, i12.f30993a, iG0, i13.f30993a, iG2, iG1, (Long) j12.f30994a, (Long) j13.f30994a, (Long) j14.f30994a, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    private static final f h(InterfaceC0716g interfaceC0716g) throws IOException {
        int iG0 = interfaceC0716g.g0() & 65535;
        int iG1 = interfaceC0716g.g0() & 65535;
        long jG0 = interfaceC0716g.g0() & 65535;
        if (jG0 != (interfaceC0716g.g0() & 65535) || iG0 != 0 || iG1 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC0716g.skip(4L);
        return new f(jG0, 4294967295L & ((long) interfaceC0716g.a1()), interfaceC0716g.g0() & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(InterfaceC0716g interfaceC0716g, int i10, Function2 function2) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iG0 = interfaceC0716g.g0() & 65535;
            long jG0 = ((long) interfaceC0716g.g0()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jG0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC0716g.l0(jG0);
            long jW0 = interfaceC0716g.g().W0();
            function2.invoke(Integer.valueOf(iG0), Long.valueOf(jG0));
            long jW1 = (interfaceC0716g.g().W0() + jG0) - jW0;
            if (jW1 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iG0);
            }
            if (jW1 > 0) {
                interfaceC0716g.g().skip(jW1);
            }
            j10 = j11 - jG0;
        }
    }

    public static final i j(InterfaceC0716g interfaceC0716g, i centralDirectoryZipEntry) throws IOException {
        q.g(interfaceC0716g, "<this>");
        q.g(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        i iVarK = k(interfaceC0716g, centralDirectoryZipEntry);
        q.d(iVarK);
        return iVarK;
    }

    private static final i k(InterfaceC0716g interfaceC0716g, i iVar) throws IOException {
        int iA1 = interfaceC0716g.a1();
        if (iA1 != 67324752) {
            throw new IOException("bad zip: expected " + e(67324752) + " but was " + e(iA1));
        }
        interfaceC0716g.skip(2L);
        short sG0 = interfaceC0716g.g0();
        int i10 = sG0 & 65535;
        if ((sG0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        interfaceC0716g.skip(18L);
        long jG0 = ((long) interfaceC0716g.g0()) & 65535;
        int iG0 = interfaceC0716g.g0() & 65535;
        interfaceC0716g.skip(jG0);
        if (iVar == null) {
            interfaceC0716g.skip(iG0);
            return null;
        }
        J j10 = new J();
        J j11 = new J();
        J j12 = new J();
        i(interfaceC0716g, iG0, new c(interfaceC0716g, j10, j11, j12));
        return iVar.a((Integer) j10.f30994a, (Integer) j11.f30994a, (Integer) j12.f30994a);
    }

    private static final f l(InterfaceC0716g interfaceC0716g, f fVar) throws IOException {
        interfaceC0716g.skip(12L);
        int iA1 = interfaceC0716g.a1();
        int iA2 = interfaceC0716g.a1();
        long jH0 = interfaceC0716g.h0();
        if (jH0 != interfaceC0716g.h0() || iA1 != 0 || iA2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC0716g.skip(8L);
        return new f(jH0, interfaceC0716g.h0(), fVar.b());
    }

    public static final void m(InterfaceC0716g interfaceC0716g) {
        q.g(interfaceC0716g, "<this>");
        k(interfaceC0716g, null);
    }
}
