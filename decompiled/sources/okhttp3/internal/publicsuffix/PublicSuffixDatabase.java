package okhttp3.internal.publicsuffix;

import Cc.C0725p;
import Cc.H;
import Cc.InterfaceC0716g;
import Gb.c;
import Rb.m;
import com.amazon.a.a.o.c.a.b;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import oc.e;
import p306wb.AbstractC2399p;
import xc.j;

/* JADX INFO: loaded from: classes3.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f33511e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f33512f = {42};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f33513g = AbstractC2399p.e("*");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PublicSuffixDatabase f33514h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f33515a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CountDownLatch f33516b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f33517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f33518d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            int iD;
            boolean z10;
            int iD2;
            int length = bArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = (i12 + length) / 2;
                while (i13 > -1 && bArr[i13] != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iD = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iD = e.d(bArr2[i17][i18], SetSpanOperation.SPAN_MAX_PRIORITY);
                        z10 = z12;
                    }
                    iD2 = iD - e.d(bArr[i14 + i19], SetSpanOperation.SPAN_MAX_PRIORITY);
                    if (iD2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iD2 >= 0) {
                    if (iD2 <= 0) {
                        int i20 = i16 - i19;
                        int length2 = bArr2[i17].length - i18;
                        int length3 = bArr2.length;
                        for (int i21 = i17 + 1; i21 < length3; i21++) {
                            length2 += bArr2[i21].length;
                        }
                        if (length2 >= i20) {
                            if (length2 <= i20) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                q.f(UTF_8, "UTF_8");
                                return new String(bArr, i14, i16, UTF_8);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                length = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f33514h;
        }

        private a() {
        }
    }

    private final List b(List list) {
        String str;
        String strB;
        String str2;
        List listK;
        List listK2;
        if (this.f33515a.get() || !this.f33515a.compareAndSet(false, true)) {
            try {
                this.f33516b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (this.f33517c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str3 = (String) list.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            q.f(UTF_8, "UTF_8");
            byte[] bytes = str3.getBytes(UTF_8);
            q.f(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strB = null;
                break;
            }
            a aVar = f33511e;
            byte[] bArr2 = this.f33517c;
            if (bArr2 == null) {
                q.v("publicSuffixListBytes");
                bArr2 = null;
            }
            strB = aVar.b(bArr2, bArr, i11);
            if (strB != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str2 = null;
                break;
            }
            bArr3[i12] = f33512f;
            a aVar2 = f33511e;
            byte[] bArr4 = this.f33517c;
            if (bArr4 == null) {
                q.v("publicSuffixListBytes");
                bArr4 = null;
            }
            String strB2 = aVar2.b(bArr4, bArr3, i12);
            if (strB2 != null) {
                str2 = strB2;
                break;
            }
            i12++;
        }
        if (str2 != null) {
            int i13 = size - 1;
            for (int i14 = 0; i14 < i13; i14++) {
                a aVar3 = f33511e;
                byte[] bArr5 = this.f33518d;
                if (bArr5 == null) {
                    q.v("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strB3 = aVar3.b(bArr5, bArr, i14);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
            }
        }
        if (str != null) {
            return m.y0('!' + str, new char[]{b.f17916a}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f33513g;
        }
        if (strB == null || (listK = m.y0(strB, new char[]{b.f17916a}, false, 0, 6, null)) == null) {
            listK = AbstractC2399p.k();
        }
        if (str2 == null || (listK2 = m.y0(str2, new char[]{b.f17916a}, false, 0, 6, null)) == null) {
            listK2 = AbstractC2399p.k();
        }
        return listK.size() > listK2.size() ? listK : listK2;
    }

    private final void d() {
        try {
            J j10 = new J();
            J j11 = new J();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                InterfaceC0716g interfaceC0716gD = H.d(new C0725p(H.l(resourceAsStream)));
                try {
                    j10.f30994a = interfaceC0716gD.c0(interfaceC0716gD.readInt());
                    j11.f30994a = interfaceC0716gD.c0(interfaceC0716gD.readInt());
                    p293vb.H h10 = p293vb.H.f36859a;
                    c.a(interfaceC0716gD, null);
                    synchronized (this) {
                        Object obj = j10.f30994a;
                        q.d(obj);
                        this.f33517c = (byte[]) obj;
                        Object obj2 = j11.f30994a;
                        q.d(obj2);
                        this.f33518d = (byte[]) obj2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(interfaceC0716gD, th);
                        throw th2;
                    }
                }
            }
            this.f33516b.countDown();
        } catch (Throwable th3) {
            this.f33516b.countDown();
            throw th3;
        }
    }

    private final void e() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    j.f38346a.g().k("Failed to read public suffix list", 5, e10);
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z10) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    private final List f(String str) {
        List listY0 = m.y0(str, new char[]{b.f17916a}, false, 0, 6, null);
        return q.b(AbstractC2399p.m0(listY0), "") ? AbstractC2399p.Y(listY0, 1) : listY0;
    }

    public final String c(String domain) {
        int size;
        int size2;
        q.g(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        q.f(unicodeDomain, "unicodeDomain");
        List listF = f(unicodeDomain);
        List listB = b(listF);
        if (listF.size() == listB.size() && ((String) listB.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB.get(0)).charAt(0) == '!') {
            size = listF.size();
            size2 = listB.size();
        } else {
            size = listF.size();
            size2 = listB.size() + 1;
        }
        return Qb.j.q(Qb.j.j(AbstractC2399p.T(f(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
