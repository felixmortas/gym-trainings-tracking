package oc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.K;
import Cc.V;
import Cc.X;
import Ob.g;
import Ob.k;
import Rb.C0867d;
import Rb.j;
import Rb.m;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.revenuecat.purchases.common.Constants;
import io.sentry.util.HttpUtils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC2180b;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import nc.C;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.r;
import nc.t;
import nc.u;
import nc.z;
import p293vb.AbstractC2327e;
import p293vb.H;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.I;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f33502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f33503b = t.f32967b.h(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f33504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C f33505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final K f33506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TimeZone f33507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final j f33508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f33509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f33510i;

    static {
        byte[] bArr = new byte[0];
        f33502a = bArr;
        f33504c = E.b.i(E.Companion, bArr, null, 1, null);
        f33505d = C.a.o(C.Companion, bArr, null, 0, 0, 7, null);
        K.a aVar = K.f1375d;
        C0717h.a aVar2 = C0717h.f1452d;
        f33506e = aVar.d(aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe"), aVar2.b("0000ffff"), aVar2.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        q.d(timeZone);
        f33507f = timeZone;
        f33508g = new j("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f33509h = false;
        String name = z.class.getName();
        q.f(name, "OkHttpClient::class.java.name");
        f33510i = m.r0(m.q0(name, "okhttp3."), "Client");
    }

    public static /* synthetic */ int A(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return z(str, i10, i11);
    }

    public static final int B(String str, int i10, int i11) {
        q.g(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 != i10) {
                    i12--;
                }
            }
        }
        return i10;
    }

    public static /* synthetic */ int C(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return B(str, i10, i11);
    }

    public static final int D(String str, int i10) {
        q.g(str, "<this>");
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final String[] E(String[] strArr, String[] other, Comparator comparator) {
        q.g(strArr, "<this>");
        q.g(other, "other");
        q.g(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean F(wc.a aVar, File file) throws IOException {
        q.g(aVar, "<this>");
        q.g(file, "file");
        V vF = aVar.f(file);
        try {
            try {
                aVar.h(file);
                Gb.c.a(vF, null);
                return true;
            } catch (IOException unused) {
                H h10 = H.f36859a;
                Gb.c.a(vF, null);
                aVar.h(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(vF, th);
                throw th2;
            }
        }
    }

    public static final boolean G(Socket socket, InterfaceC0716g source) {
        q.g(socket, "<this>");
        q.g(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.F0();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean H(String name) {
        q.g(name, "name");
        return m.x(name, "Authorization", true) || m.x(name, HttpUtils.COOKIE_HEADER_NAME, true) || m.x(name, "Proxy-Authorization", true) || m.x(name, "Set-Cookie", true);
    }

    public static final int I(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final Charset J(InterfaceC0716g interfaceC0716g, Charset charset) {
        q.g(interfaceC0716g, "<this>");
        q.g(charset, "default");
        int iO0 = interfaceC0716g.o0(f33506e);
        if (iO0 == -1) {
            return charset;
        }
        if (iO0 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            q.f(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iO0 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            q.f(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iO0 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            q.f(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iO0 == 3) {
            return C0867d.f6523a.a();
        }
        if (iO0 == 4) {
            return C0867d.f6523a.b();
        }
        throw new AssertionError();
    }

    public static final int K(InterfaceC0716g interfaceC0716g) {
        q.g(interfaceC0716g, "<this>");
        return d(interfaceC0716g.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) | (d(interfaceC0716g.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) << 16) | (d(interfaceC0716g.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) << 8);
    }

    public static final int L(C0714e c0714e, byte b10) throws EOFException {
        q.g(c0714e, "<this>");
        int i10 = 0;
        while (!c0714e.F0() && c0714e.X(0L) == b10) {
            i10++;
            c0714e.readByte();
        }
        return i10;
    }

    public static final boolean M(X x10, int i10, TimeUnit timeUnit) {
        q.g(x10, "<this>");
        q.g(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = x10.timeout().e() ? x10.timeout().c() - jNanoTime : Long.MAX_VALUE;
        x10.timeout().d(Math.min(jC, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            C0714e c0714e = new C0714e();
            while (x10.read(c0714e, 8192L) != -1) {
                c0714e.a();
            }
            if (jC == Long.MAX_VALUE) {
                x10.timeout().a();
                return true;
            }
            x10.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                x10.timeout().a();
                return false;
            }
            x10.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                x10.timeout().a();
            } else {
                x10.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ThreadFactory N(final String name, final boolean z10) {
        q.g(name, "name");
        return new ThreadFactory() { // from class: oc.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return e.O(name, z10, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread O(String name, boolean z10, Runnable runnable) {
        q.g(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z10);
        return thread;
    }

    public static final List P(t tVar) {
        q.g(tVar, "<this>");
        g gVarQ = k.q(0, tVar.size());
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(gVarQ, 10));
        Iterator it = gVarQ.iterator();
        while (it.hasNext()) {
            int iB = ((I) it).b();
            arrayList.add(new vc.c(tVar.c(iB), tVar.i(iB)));
        }
        return arrayList;
    }

    public static final t Q(List list) {
        q.g(list, "<this>");
        t.a aVar = new t.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vc.c cVar = (vc.c) it.next();
            aVar.c(cVar.a().N(), cVar.b().N());
        }
        return aVar.e();
    }

    public static final String R(int i10) {
        String hexString = Integer.toHexString(i10);
        q.f(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String S(long j10) {
        String hexString = Long.toHexString(j10);
        q.f(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String T(u uVar, boolean z10) {
        String strI;
        q.g(uVar, "<this>");
        if (m.N(uVar.i(), Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR, false, 2, null)) {
            strI = '[' + uVar.i() + ']';
        } else {
            strI = uVar.i();
        }
        if (!z10 && uVar.n() == u.f32970k.c(uVar.r())) {
            return strI;
        }
        return strI + ':' + uVar.n();
    }

    public static /* synthetic */ String U(u uVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return T(uVar, z10);
    }

    public static final List V(List list) {
        q.g(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2399p.H0(list));
        q.f(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final Map W(Map map) {
        q.g(map, "<this>");
        if (map.isEmpty()) {
            return L.h();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        q.f(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final long X(String str, long j10) {
        q.g(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int Y(String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > 2147483647L) {
                    return ViewDefaults.NUMBER_OF_LINES;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final String Z(String str, int i10, int i11) {
        q.g(str, "<this>");
        int iZ = z(str, i10, i11);
        String strSubstring = str.substring(iZ, B(str, iZ, i11));
        q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String a0(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return Z(str, i10, i11);
    }

    public static final Throwable b0(Exception exc, List suppressed) {
        q.g(exc, "<this>");
        q.g(suppressed, "suppressed");
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            AbstractC2327e.a(exc, (Exception) it.next());
        }
        return exc;
    }

    public static final void c(List list, Object obj) {
        q.g(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static final void c0(InterfaceC0715f interfaceC0715f, int i10) {
        q.g(interfaceC0715f, "<this>");
        interfaceC0715f.G0((i10 >>> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
        interfaceC0715f.G0((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
        interfaceC0715f.G0(i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
    }

    public static final int d(byte b10, int i10) {
        return b10 & i10;
    }

    public static final int e(short s10, int i10) {
        return s10 & i10;
    }

    public static final long f(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final r.c g(final r rVar) {
        q.g(rVar, "<this>");
        return new r.c() { // from class: oc.c
            @Override // nc.r.c
            public final r a(InterfaceC2235e interfaceC2235e) {
                return e.h(rVar, interfaceC2235e);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r h(r this_asFactory, InterfaceC2235e it) {
        q.g(this_asFactory, "$this_asFactory");
        q.g(it, "it");
        return this_asFactory;
    }

    public static final boolean i(String str) {
        q.g(str, "<this>");
        return f33508g.d(str);
    }

    public static final boolean j(u uVar, u other) {
        q.g(uVar, "<this>");
        q.g(other, "other");
        return q.b(uVar.i(), other.i()) && uVar.n() == other.n() && q.b(uVar.r(), other.r());
    }

    public static final int k(String name, long j10, TimeUnit timeUnit) {
        q.g(name, "name");
        if (j10 < 0) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small.").toString());
    }

    public static final void l(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void m(Closeable closeable) {
        q.g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void n(Socket socket) {
        q.g(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!q.b(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] o(String[] strArr, String value) {
        q.g(strArr, "<this>");
        q.g(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        q.f(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[AbstractC2392i.H(strArr2)] = value;
        return strArr2;
    }

    public static final int p(String str, char c10, int i10, int i11) {
        q.g(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int q(String str, String delimiters, int i10, int i11) {
        q.g(str, "<this>");
        q.g(delimiters, "delimiters");
        while (i10 < i11) {
            if (m.M(delimiters, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int r(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return p(str, c10, i10, i11);
    }

    public static final boolean s(X x10, int i10, TimeUnit timeUnit) {
        q.g(x10, "<this>");
        q.g(timeUnit, "timeUnit");
        try {
            return M(x10, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String t(String format, Object... args) {
        q.g(format, "format");
        q.g(args, "args");
        N n10 = N.f30998a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        q.f(str, "format(locale, format, *args)");
        return str;
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        q.g(strArr, "<this>");
        q.g(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itA = AbstractC2180b.a(strArr2);
                while (itA.hasNext()) {
                    if (comparator.compare(str, (String) itA.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long v(D d10) {
        q.g(d10, "<this>");
        String strB = d10.X().b("Content-Length");
        if (strB != null) {
            return X(strB, -1L);
        }
        return -1L;
    }

    public static final List w(Object... elements) {
        q.g(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2399p.n(Arrays.copyOf(objArr, objArr.length)));
        q.f(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int x(String[] strArr, String value, Comparator comparator) {
        q.g(strArr, "<this>");
        q.g(value, "value");
        q.g(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], value) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int y(String str) {
        q.g(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (q.i(cCharAt, 31) <= 0 || q.i(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int z(String str, int i10, int i11) {
        q.g(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }
}
