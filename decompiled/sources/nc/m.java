package nc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f32920j = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f32921k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f32922l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f32923m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f32924n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f32930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f32931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f32932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f32933i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f32935b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32937d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f32939f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f32940g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f32941h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f32942i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f32936c = 253402300799999L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f32938e = "/";

        private final a c(String str, boolean z10) {
            String strE = oc.a.e(str);
            if (strE != null) {
                this.f32937d = strE;
                this.f32942i = z10;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public final m a() {
            String str = this.f32934a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f32935b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f32936c;
            String str3 = this.f32937d;
            if (str3 != null) {
                return new m(str, str2, j10, str3, this.f32938e, this.f32939f, this.f32940g, this.f32941h, this.f32942i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        public final a b(String domain) {
            kotlin.jvm.internal.q.g(domain, "domain");
            return c(domain, false);
        }

        public final a d(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            if (!kotlin.jvm.internal.q.b(Rb.m.U0(name).toString(), name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f32934a = name;
            return this;
        }

        public final a e(String value) {
            kotlin.jvm.internal.q.g(value, "value");
            if (!kotlin.jvm.internal.q.b(Rb.m.U0(value).toString(), value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f32935b = value;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        private final boolean b(String str, String str2) {
            if (kotlin.jvm.internal.q.b(str, str2)) {
                return true;
            }
            return Rb.m.w(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !oc.e.i(str);
        }

        private final String f(String str) {
            if (Rb.m.w(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = oc.a.e(Rb.m.q0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i10, int i11) {
            int iA = a(str, i10, i11, false);
            Matcher matcher = m.f32924n.matcher(str);
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int iZ = -1;
            int i15 = -1;
            int i16 = -1;
            while (iA < i11) {
                int iA2 = a(str, iA + 1, i11, true);
                matcher.region(iA, iA2);
                if (i13 == -1 && matcher.usePattern(m.f32924n).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.q.f(strGroup, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.jvm.internal.q.f(strGroup2, "matcher.group(2)");
                    i15 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.jvm.internal.q.f(strGroup3, "matcher.group(3)");
                    i16 = Integer.parseInt(strGroup3);
                } else if (i14 == -1 && matcher.usePattern(m.f32923m).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.jvm.internal.q.f(strGroup4, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup4);
                } else if (iZ == -1 && matcher.usePattern(m.f32922l).matches()) {
                    String strGroup5 = matcher.group(1);
                    kotlin.jvm.internal.q.f(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    kotlin.jvm.internal.q.f(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.f32922l.pattern();
                    kotlin.jvm.internal.q.f(strPattern, "MONTH_PATTERN.pattern()");
                    iZ = Rb.m.Z(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i12 == -1 && matcher.usePattern(m.f32921k).matches()) {
                    String strGroup6 = matcher.group(1);
                    kotlin.jvm.internal.q.f(strGroup6, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i11, false);
            }
            if (70 <= i12 && i12 < 100) {
                i12 += 1900;
            }
            if (i12 >= 0 && i12 < 70) {
                i12 += 2000;
            }
            if (i12 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iZ == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i14 || i14 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i15 < 0 || i15 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i16 < 0 || i16 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(oc.e.f33507f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i12);
            gregorianCalendar.set(2, iZ - 1);
            gregorianCalendar.set(5, i14);
            gregorianCalendar.set(11, i13);
            gregorianCalendar.set(12, i15);
            gregorianCalendar.set(13, i16);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j10;
            } catch (NumberFormatException e10) {
                if (new Rb.j("-?\\d+").d(str)) {
                    return Rb.m.I(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        public final m c(u url, String setCookie) {
            kotlin.jvm.internal.q.g(url, "url");
            kotlin.jvm.internal.q.g(setCookie, "setCookie");
            return d(System.currentTimeMillis(), url, setCookie);
        }

        public final m d(long j10, u url, String setCookie) {
            long j11;
            kotlin.jvm.internal.q.g(url, "url");
            kotlin.jvm.internal.q.g(setCookie, "setCookie");
            int iR = oc.e.r(setCookie, ';', 0, 0, 6, null);
            int iR2 = oc.e.r(setCookie, '=', 0, iR, 2, null);
            m mVar = null;
            if (iR2 == iR) {
                return null;
            }
            String strA0 = oc.e.a0(setCookie, 0, iR2, 1, null);
            if (strA0.length() == 0 || oc.e.y(strA0) != -1) {
                return null;
            }
            String strZ = oc.e.Z(setCookie, iR2 + 1, iR);
            if (oc.e.y(strZ) != -1) {
                return null;
            }
            int i10 = iR + 1;
            int length = setCookie.length();
            String strF = null;
            String str = null;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i10 < length) {
                int iP = oc.e.p(setCookie, ';', i10, length);
                int iP2 = oc.e.p(setCookie, '=', i10, iP);
                String strZ2 = oc.e.Z(setCookie, i10, iP2);
                String strZ3 = iP2 < iP ? oc.e.Z(setCookie, iP2 + 1, iP) : "";
                m mVar2 = mVar;
                if (Rb.m.x(strZ2, "expires", true)) {
                    try {
                        jG = g(strZ3, 0, strZ3.length());
                        z11 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (Rb.m.x(strZ2, "max-age", true)) {
                    jH = h(strZ3);
                    z11 = true;
                } else if (Rb.m.x(strZ2, "domain", true)) {
                    strF = f(strZ3);
                    z13 = false;
                } else if (Rb.m.x(strZ2, "path", true)) {
                    str = strZ3;
                } else if (Rb.m.x(strZ2, "secure", true)) {
                    z12 = true;
                } else if (Rb.m.x(strZ2, "httponly", true)) {
                    z10 = true;
                }
                i10 = iP + 1;
                mVar = mVar2;
            }
            m mVar3 = mVar;
            if (jH == Long.MIN_VALUE) {
                j11 = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j12 = j10 + (jH <= 9223372036854775L ? jH * ((long) 1000) : Long.MAX_VALUE);
                j11 = (j12 < j10 || j12 > 253402300799999L) ? 253402300799999L : j12;
            } else {
                j11 = jG;
            }
            String strI = url.i();
            if (strF == null) {
                strF = strI;
            } else if (!b(strI, strF)) {
                return mVar3;
            }
            if (strI.length() != strF.length() && PublicSuffixDatabase.f33511e.c().c(strF) == null) {
                return mVar3;
            }
            String strSubstring = "/";
            if (str == null || !Rb.m.I(str, "/", false, 2, mVar3)) {
                String strD = url.d();
                int iE0 = Rb.m.e0(strD, '/', 0, false, 6, null);
                if (iE0 != 0) {
                    strSubstring = strD.substring(0, iE0);
                    kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new m(strA0, strZ, j11, strF, str, z12, z10, z11, z13, null);
        }

        public final List e(u url, t headers) {
            kotlin.jvm.internal.q.g(url, "url");
            kotlin.jvm.internal.q.g(headers, "headers");
            List listL = headers.l("Set-Cookie");
            int size = listL.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                m mVarC = c(url, (String) listL.get(i10));
                if (mVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarC);
                }
            }
            if (arrayList == null) {
                return AbstractC2399p.k();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.q.f(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        private b() {
        }
    }

    public /* synthetic */ m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13);
    }

    public final String e() {
        return this.f32925a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.q.b(mVar.f32925a, this.f32925a) && kotlin.jvm.internal.q.b(mVar.f32926b, this.f32926b) && mVar.f32927c == this.f32927c && kotlin.jvm.internal.q.b(mVar.f32928d, this.f32928d) && kotlin.jvm.internal.q.b(mVar.f32929e, this.f32929e) && mVar.f32930f == this.f32930f && mVar.f32931g == this.f32931g && mVar.f32932h == this.f32932h && mVar.f32933i == this.f32933i;
    }

    public final String f(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32925a);
        sb2.append('=');
        sb2.append(this.f32926b);
        if (this.f32932h) {
            if (this.f32927c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(tc.c.b(new Date(this.f32927c)));
            }
        }
        if (!this.f32933i) {
            sb2.append("; domain=");
            if (z10) {
                sb2.append(".");
            }
            sb2.append(this.f32928d);
        }
        sb2.append("; path=");
        sb2.append(this.f32929e);
        if (this.f32930f) {
            sb2.append("; secure");
        }
        if (this.f32931g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString()");
        return string;
    }

    public final String g() {
        return this.f32926b;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f32925a.hashCode()) * 31) + this.f32926b.hashCode()) * 31) + Long.hashCode(this.f32927c)) * 31) + this.f32928d.hashCode()) * 31) + this.f32929e.hashCode()) * 31) + Boolean.hashCode(this.f32930f)) * 31) + Boolean.hashCode(this.f32931g)) * 31) + Boolean.hashCode(this.f32932h)) * 31) + Boolean.hashCode(this.f32933i);
    }

    public String toString() {
        return f(false);
    }

    private m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f32925a = str;
        this.f32926b = str2;
        this.f32927c = j10;
        this.f32928d = str3;
        this.f32929e = str4;
        this.f32930f = z10;
        this.f32931g = z11;
        this.f32932h = z12;
        this.f32933i = z13;
    }
}
