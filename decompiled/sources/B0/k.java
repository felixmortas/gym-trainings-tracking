package B0;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p205p1.s;
import p205p1.u;

/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC0884p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f670i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f671j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f673b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a f675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f677f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f679h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f674c = new B();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f678g = new byte[1024];

    public k(String str, H h10, s.a aVar, boolean z10) {
        this.f672a = str;
        this.f673b = h10;
        this.f675d = aVar;
        this.f676e = z10;
    }

    private O c(long j10) {
        O oB = this.f677f.b(0, 3);
        oB.d(new C2212t.b().o0("text/vtt").e0(this.f672a).s0(j10).K());
        this.f677f.r();
        return oB;
    }

    private void e() throws C {
        B b10 = new B(this.f678g);
        p309x1.h.e(b10);
        long jH = 0;
        long jD = 0;
        for (String strS = b10.s(); !TextUtils.isEmpty(strS); strS = b10.s()) {
            if (strS.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f670i.matcher(strS);
                if (!matcher.find()) {
                    throw C.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strS, null);
                }
                Matcher matcher2 = f671j.matcher(strS);
                if (!matcher2.find()) {
                    throw C.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strS, null);
                }
                jD = p309x1.h.d((String) AbstractC2240a.e(matcher.group(1)));
                jH = H.h(Long.parseLong((String) AbstractC2240a.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = p309x1.h.a(b10);
        if (matcherA == null) {
            c(0L);
            return;
        }
        long jD2 = p309x1.h.d((String) AbstractC2240a.e(matcherA.group(1)));
        long jB = this.f673b.b(H.l((jH + jD2) - jD));
        O oC = c(jB - jD2);
        this.f674c.S(this.f678g, this.f679h);
        oC.c(this.f674c, this.f679h);
        oC.a(jB, 1, this.f679h, 0, null);
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f677f = this.f676e ? new u(rVar, this.f675d) : rVar;
        rVar.j(new J.b(-9223372036854775807L));
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        AbstractC2240a.e(this.f677f);
        int length = (int) interfaceC0885q.getLength();
        int i11 = this.f679h;
        byte[] bArr = this.f678g;
        if (i11 == bArr.length) {
            this.f678g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f678g;
        int i12 = this.f679h;
        int i13 = interfaceC0885q.read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f679h + i13;
            this.f679h = i14;
            if (length == -1 || i14 != length) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.c(this.f678g, 0, 6, false);
        this.f674c.S(this.f678g, 6);
        if (p309x1.h.b(this.f674c)) {
            return true;
        }
        interfaceC0885q.c(this.f678g, 6, 3, false);
        this.f674c.S(this.f678g, 9);
        return p309x1.h.b(this.f674c);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
