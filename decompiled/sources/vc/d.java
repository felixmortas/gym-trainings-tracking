package vc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.H;
import Cc.InterfaceC0716g;
import Cc.X;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f36932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c[] f36933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f36934c;

    static {
        d dVar = new d();
        f36932a = dVar;
        c cVar = new c(c.f36928j, "");
        C0717h c0717h = c.f36925g;
        c cVar2 = new c(c0717h, "GET");
        c cVar3 = new c(c0717h, "POST");
        C0717h c0717h2 = c.f36926h;
        c cVar4 = new c(c0717h2, "/");
        c cVar5 = new c(c0717h2, "/index.html");
        C0717h c0717h3 = c.f36927i;
        c cVar6 = new c(c0717h3, "http");
        c cVar7 = new c(c0717h3, "https");
        C0717h c0717h4 = c.f36924f;
        f36933b = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(c0717h4, "200"), new c(c0717h4, "204"), new c(c0717h4, "206"), new c(c0717h4, "304"), new c(c0717h4, "400"), new c(c0717h4, "404"), new c(c0717h4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c(DiagnosticsTracker.HOST_KEY, ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f36934c = dVar.d();
    }

    private d() {
    }

    private final Map d() {
        c[] cVarArr = f36933b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            c[] cVarArr2 = f36933b;
            if (!linkedHashMap.containsKey(cVarArr2[i10].f36929a)) {
                linkedHashMap.put(cVarArr2[i10].f36929a, Integer.valueOf(i10));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        q.f(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final C0717h a(C0717h name) throws IOException {
        q.g(name, "name");
        int iH = name.H();
        for (int i10 = 0; i10 < iH; i10++) {
            byte bI = name.i(i10);
            if (65 <= bI && bI < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.N());
            }
        }
        return name;
    }

    public final Map b() {
        return f36934c;
    }

    public final c[] c() {
        return f36933b;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f36935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f36937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC0716g f36938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c[] f36939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f36940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f36942h;

        public a(X source, int i10, int i11) {
            q.g(source, "source");
            this.f36935a = i10;
            this.f36936b = i11;
            this.f36937c = new ArrayList();
            this.f36938d = H.d(source);
            c[] cVarArr = new c[8];
            this.f36939e = cVarArr;
            this.f36940f = cVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f36936b;
            int i11 = this.f36942h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            AbstractC2392i.q(this.f36939e, null, 0, 0, 6, null);
            this.f36940f = this.f36939e.length - 1;
            this.f36941g = 0;
            this.f36942h = 0;
        }

        private final int c(int i10) {
            return this.f36940f + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f36939e.length;
                while (true) {
                    length--;
                    i11 = this.f36940f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f36939e[length];
                    q.d(cVar);
                    int i13 = cVar.f36931c;
                    i10 -= i13;
                    this.f36942h -= i13;
                    this.f36941g--;
                    i12++;
                }
                c[] cVarArr = this.f36939e;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f36941g);
                this.f36940f += i12;
            }
            return i12;
        }

        private final C0717h f(int i10) throws IOException {
            if (h(i10)) {
                return d.f36932a.c()[i10].f36929a;
            }
            int iC = c(i10 - d.f36932a.c().length);
            if (iC >= 0) {
                c[] cVarArr = this.f36939e;
                if (iC < cVarArr.length) {
                    c cVar = cVarArr[iC];
                    q.d(cVar);
                    return cVar.f36929a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void g(int i10, c cVar) {
            this.f36937c.add(cVar);
            int i11 = cVar.f36931c;
            if (i10 != -1) {
                c cVar2 = this.f36939e[c(i10)];
                q.d(cVar2);
                i11 -= cVar2.f36931c;
            }
            int i12 = this.f36936b;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f36942h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f36941g + 1;
                c[] cVarArr = this.f36939e;
                if (i13 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f36940f = this.f36939e.length - 1;
                    this.f36939e = cVarArr2;
                }
                int i14 = this.f36940f;
                this.f36940f = i14 - 1;
                this.f36939e[i14] = cVar;
                this.f36941g++;
            } else {
                this.f36939e[i10 + c(i10) + iD] = cVar;
            }
            this.f36942h += i11;
        }

        private final boolean h(int i10) {
            return i10 >= 0 && i10 <= d.f36932a.c().length - 1;
        }

        private final int i() {
            return oc.e.d(this.f36938d.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        private final void l(int i10) throws IOException {
            if (h(i10)) {
                this.f36937c.add(d.f36932a.c()[i10]);
                return;
            }
            int iC = c(i10 - d.f36932a.c().length);
            if (iC >= 0) {
                c[] cVarArr = this.f36939e;
                if (iC < cVarArr.length) {
                    List list = this.f36937c;
                    c cVar = cVarArr[iC];
                    q.d(cVar);
                    list.add(cVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void n(int i10) {
            g(-1, new c(f(i10), j()));
        }

        private final void o() {
            g(-1, new c(d.f36932a.a(j()), j()));
        }

        private final void p(int i10) throws IOException {
            this.f36937c.add(new c(f(i10), j()));
        }

        private final void q() throws IOException {
            this.f36937c.add(new c(d.f36932a.a(j()), j()));
        }

        public final List e() {
            List listF0 = AbstractC2399p.F0(this.f36937c);
            this.f36937c.clear();
            return listF0;
        }

        public final C0717h j() {
            int i10 = i();
            boolean z10 = (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128;
            long jM = m(i10, 127);
            if (!z10) {
                return this.f36938d.v0(jM);
            }
            C0714e c0714e = new C0714e();
            k.f37092a.b(this.f36938d, jM, c0714e);
            return c0714e.U0();
        }

        public final void k() throws IOException {
            while (!this.f36938d.F0()) {
                int iD = oc.e.d(this.f36938d.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.f36936b = iM;
                    if (iM < 0 || iM > this.f36935a) {
                        throw new IOException("Invalid dynamic table size update " + this.f36936b);
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final int m(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int i14 = i();
                if ((i14 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (i14 & 127) << i13;
                i13 += 7;
            }
        }

        public /* synthetic */ a(X x10, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(x10, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f36944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0714e f36945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f36946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f36947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c[] f36949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f36950h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f36951i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f36952j;

        public b(int i10, boolean z10, C0714e out) {
            q.g(out, "out");
            this.f36943a = i10;
            this.f36944b = z10;
            this.f36945c = out;
            this.f36946d = ViewDefaults.NUMBER_OF_LINES;
            this.f36948f = i10;
            c[] cVarArr = new c[8];
            this.f36949g = cVarArr;
            this.f36950h = cVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f36948f;
            int i11 = this.f36952j;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            AbstractC2392i.q(this.f36949g, null, 0, 0, 6, null);
            this.f36950h = this.f36949g.length - 1;
            this.f36951i = 0;
            this.f36952j = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f36949g.length;
                while (true) {
                    length--;
                    i11 = this.f36950h;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f36949g[length];
                    q.d(cVar);
                    i10 -= cVar.f36931c;
                    int i13 = this.f36952j;
                    c cVar2 = this.f36949g[length];
                    q.d(cVar2);
                    this.f36952j = i13 - cVar2.f36931c;
                    this.f36951i--;
                    i12++;
                }
                c[] cVarArr = this.f36949g;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f36951i);
                c[] cVarArr2 = this.f36949g;
                int i14 = this.f36950h;
                Arrays.fill(cVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f36950h += i12;
            }
            return i12;
        }

        private final void d(c cVar) {
            int i10 = cVar.f36931c;
            int i11 = this.f36948f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f36952j + i10) - i11);
            int i12 = this.f36951i + 1;
            c[] cVarArr = this.f36949g;
            if (i12 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f36950h = this.f36949g.length - 1;
                this.f36949g = cVarArr2;
            }
            int i13 = this.f36950h;
            this.f36950h = i13 - 1;
            this.f36949g[i13] = cVar;
            this.f36951i++;
            this.f36952j += i10;
        }

        public final void e(int i10) {
            this.f36943a = i10;
            int iMin = Math.min(i10, 16384);
            int i11 = this.f36948f;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.f36946d = Math.min(this.f36946d, iMin);
            }
            this.f36947e = true;
            this.f36948f = iMin;
            a();
        }

        public final void f(C0717h data) {
            q.g(data, "data");
            if (this.f36944b) {
                k kVar = k.f37092a;
                if (kVar.d(data) < data.H()) {
                    C0714e c0714e = new C0714e();
                    kVar.c(data, c0714e);
                    C0717h c0717hU0 = c0714e.U0();
                    h(c0717hU0.H(), 127, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    this.f36945c.H(c0717hU0);
                    return;
                }
            }
            h(data.H(), 127, 0);
            this.f36945c.H(data);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        public final void g(List headerBlock) {
            int length;
            int length2;
            q.g(headerBlock, "headerBlock");
            if (this.f36947e) {
                int i10 = this.f36946d;
                if (i10 < this.f36948f) {
                    h(i10, 31, 32);
                }
                this.f36947e = false;
                this.f36946d = ViewDefaults.NUMBER_OF_LINES;
                h(this.f36948f, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = (c) headerBlock.get(i11);
                C0717h c0717hL = cVar.f36929a.L();
                C0717h c0717h = cVar.f36930b;
                d dVar = d.f36932a;
                Integer num = (Integer) dVar.b().get(c0717hL);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (q.b(dVar.c()[iIntValue].f36930b, c0717h)) {
                        length = length2;
                    } else if (q.b(dVar.c()[length2].f36930b, c0717h)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f36949g.length;
                    for (int i12 = this.f36950h + 1; i12 < length3; i12++) {
                        c cVar2 = this.f36949g[i12];
                        q.d(cVar2);
                        if (q.b(cVar2.f36929a, c0717hL)) {
                            c cVar3 = this.f36949g[i12];
                            q.d(cVar3);
                            if (q.b(cVar3.f36930b, c0717h)) {
                                length2 = d.f36932a.c().length + (i12 - this.f36950h);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f36950h) + d.f36932a.c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                } else if (length == -1) {
                    this.f36945c.G0(64);
                    f(c0717hL);
                    f(c0717h);
                    d(cVar);
                } else if (!c0717hL.I(c.f36923e) || q.b(c.f36928j, c0717hL)) {
                    h(length, 63, 64);
                    f(c0717h);
                    d(cVar);
                } else {
                    h(length, 15, 0);
                    f(c0717h);
                }
            }
        }

        public final void h(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f36945c.G0(i10 | i12);
                return;
            }
            this.f36945c.G0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f36945c.G0(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f36945c.G0(i13);
        }

        public /* synthetic */ b(int i10, boolean z10, C0714e c0714e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, c0714e);
        }
    }
}
