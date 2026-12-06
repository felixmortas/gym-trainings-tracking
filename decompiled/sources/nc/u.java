package nc;

import Cc.C0714e;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f32970k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f32971l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f32977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f32978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f32980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f32981j;

    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0599a f32982i = new C0599a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32983a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32986d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f32988f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f32989g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f32990h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f32984b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f32985c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f32987e = -1;

        /* JADX INFO: renamed from: nc.u$a$a, reason: collision with other inner class name */
        public static final class C0599a {
            public /* synthetic */ C0599a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i10, int i11) {
                try {
                    int i12 = Integer.parseInt(b.b(u.f32970k, str, i10, i11, "", false, false, false, false, null, 248, null));
                    if (1 > i12 || i12 >= 65536) {
                        return -1;
                    }
                    return i12;
                } catch (NumberFormatException unused) {
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i10, int i11) {
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '[') {
                        do {
                            i10++;
                            if (i10 >= i11) {
                                break;
                            }
                        } while (str.charAt(i10) != ']');
                    } else if (cCharAt == ':') {
                        return i10;
                    }
                    i10++;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i10, int i11) {
                if (i11 - i10 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i10);
                if ((kotlin.jvm.internal.q.i(cCharAt, 97) >= 0 && kotlin.jvm.internal.q.i(cCharAt, 122) <= 0) || (kotlin.jvm.internal.q.i(cCharAt, 65) >= 0 && kotlin.jvm.internal.q.i(cCharAt, 90) <= 0)) {
                    while (true) {
                        i10++;
                        if (i10 >= i11) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i10);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i10;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i10, int i11) {
                int i12 = 0;
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i12++;
                    i10++;
                }
                return i12;
            }

            private C0599a() {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f32988f = arrayList;
            arrayList.add("");
        }

        private final int b() {
            int i10 = this.f32987e;
            if (i10 != -1) {
                return i10;
            }
            b bVar = u.f32970k;
            String str = this.f32983a;
            kotlin.jvm.internal.q.d(str);
            return bVar.c(str);
        }

        private final boolean f(String str) {
            return kotlin.jvm.internal.q.b(str, ".") || Rb.m.x(str, "%2e", true);
        }

        private final boolean g(String str) {
            return kotlin.jvm.internal.q.b(str, "..") || Rb.m.x(str, "%2e.", true) || Rb.m.x(str, ".%2e", true) || Rb.m.x(str, "%2e%2e", true);
        }

        private final void j() {
            List list = this.f32988f;
            if (((String) list.remove(list.size() - 1)).length() != 0 || this.f32988f.isEmpty()) {
                this.f32988f.add("");
            } else {
                List list2 = this.f32988f;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void l(String str, int i10, int i11, boolean z10, boolean z11) {
            String strB = b.b(u.f32970k, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, 240, null);
            if (f(strB)) {
                return;
            }
            if (g(strB)) {
                j();
                return;
            }
            List list = this.f32988f;
            if (((CharSequence) list.get(list.size() - 1)).length() == 0) {
                List list2 = this.f32988f;
                list2.set(list2.size() - 1, strB);
            } else {
                this.f32988f.add(strB);
            }
            if (z10) {
                this.f32988f.add("");
            }
        }

        private final void n(String str, int i10, int i11) {
            if (i10 == i11) {
                return;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f32988f.clear();
                this.f32988f.add("");
                i10++;
            } else {
                List list = this.f32988f;
                list.set(list.size() - 1, "");
            }
            int i12 = i10;
            while (i12 < i11) {
                int iQ = oc.e.q(str, "/\\", i12, i11);
                boolean z10 = iQ < i11;
                str = str;
                l(str, i12, iQ, z10, true);
                i12 = z10 ? iQ + 1 : iQ;
            }
        }

        public final u a() {
            ArrayList arrayList;
            String str = this.f32983a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = u.f32970k;
            String strH = b.h(bVar, this.f32984b, 0, 0, false, 7, null);
            String strH2 = b.h(bVar, this.f32985c, 0, 0, false, 7, null);
            String str2 = this.f32986d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = b();
            List list = this.f32988f;
            ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(u.f32970k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f32989g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(AbstractC2399p.u(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? b.h(u.f32970k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f32990h;
            return new u(str, strH, strH2, str2, iB, arrayList2, arrayList, str4 != null ? b.h(u.f32970k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a c(String str) {
            b bVar;
            String strB;
            this.f32989g = (str == null || (strB = b.b((bVar = u.f32970k), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.j(strB);
            return this;
        }

        public final List d() {
            return this.f32988f;
        }

        public final a e(String host) {
            kotlin.jvm.internal.q.g(host, "host");
            String strE = oc.a.e(b.h(u.f32970k, host, 0, 0, false, 7, null));
            if (strE != null) {
                this.f32986d = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        public final a h(u uVar, String str) {
            String str2;
            int iQ;
            int i10;
            boolean z10;
            int i11;
            int i12;
            char c10;
            int i13;
            String input = str;
            kotlin.jvm.internal.q.g(input, "input");
            int iA = oc.e.A(input, 0, 0, 3, null);
            int iC = oc.e.C(input, iA, 0, 2, null);
            C0599a c0599a = f32982i;
            int iG = c0599a.g(input, iA, iC);
            boolean z11 = true;
            byte b10 = -1;
            if (iG != -1) {
                if (Rb.m.F(input, "https:", iA, true)) {
                    this.f32983a = "https";
                    iA += 6;
                } else {
                    if (!Rb.m.F(input, "http:", iA, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iG);
                        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.f32983a = "http";
                    iA += 5;
                }
            } else {
                if (uVar == null) {
                    if (input.length() > 6) {
                        str2 = Rb.m.a1(input, 6) + "...";
                    } else {
                        str2 = input;
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.f32983a = uVar.r();
            }
            int iH = c0599a.h(input, iA, iC);
            byte b11 = 63;
            byte b12 = 35;
            if (iH >= 2 || uVar == null || !kotlin.jvm.internal.q.b(uVar.r(), this.f32983a)) {
                int i14 = iA + iH;
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    iQ = oc.e.q(input, "@/\\?#", i14, iC);
                    byte bCharAt = iQ != iC ? input.charAt(iQ) : b10;
                    if (bCharAt == b10 || bCharAt == b12 || bCharAt == 47 || bCharAt == 92 || bCharAt == b11) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z12) {
                            z10 = z11;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f32985c);
                            sb3.append("%40");
                            input = str;
                            i11 = iQ;
                            sb3.append(b.b(u.f32970k, input, i14, iQ, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f32985c = sb3.toString();
                        } else {
                            int iP = oc.e.p(input, ':', i14, iQ);
                            b bVar = u.f32970k;
                            z10 = z11;
                            String strB = b.b(bVar, input, i14, iP, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z13) {
                                strB = this.f32984b + "%40" + strB;
                            }
                            this.f32984b = strB;
                            if (iP != iQ) {
                                i12 = iQ;
                                this.f32985c = b.b(bVar, str, iP + 1, i12, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z12 = z10;
                            } else {
                                i12 = iQ;
                            }
                            input = str;
                            i11 = i12;
                            z13 = z10;
                        }
                        i14 = i11 + 1;
                        iC = iC;
                        z11 = z10;
                        b11 = 63;
                        b10 = -1;
                        b12 = 35;
                    }
                }
                i10 = iC;
                C0599a c0599a2 = f32982i;
                int iF = c0599a2.f(input, i14, iQ);
                int i15 = iF + 1;
                if (i15 < iQ) {
                    this.f32986d = oc.a.e(b.h(u.f32970k, input, i14, iF, false, 4, null));
                    int iE = c0599a2.e(input, i15, iQ);
                    this.f32987e = iE;
                    if (iE == -1) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i15, iQ);
                        kotlin.jvm.internal.q.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    b bVar2 = u.f32970k;
                    this.f32986d = oc.a.e(b.h(bVar2, input, i14, iF, false, 4, null));
                    String str3 = this.f32983a;
                    kotlin.jvm.internal.q.d(str3);
                    this.f32987e = bVar2.c(str3);
                }
                if (this.f32986d == null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i14, iF);
                    kotlin.jvm.internal.q.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iA = iQ;
            } else {
                this.f32984b = uVar.g();
                this.f32985c = uVar.c();
                this.f32986d = uVar.i();
                this.f32987e = uVar.n();
                this.f32988f.clear();
                this.f32988f.addAll(uVar.e());
                if (iA == iC || input.charAt(iA) == '#') {
                    c(uVar.f());
                }
                i10 = iC;
            }
            int i16 = i10;
            int iQ2 = oc.e.q(input, "?#", iA, i16);
            n(input, iA, iQ2);
            if (iQ2 >= i16 || input.charAt(iQ2) != '?') {
                c10 = '#';
                i13 = iQ2;
            } else {
                c10 = '#';
                int iP2 = oc.e.p(input, '#', iQ2, i16);
                b bVar3 = u.f32970k;
                this.f32989g = bVar3.j(b.b(bVar3, input, iQ2 + 1, iP2, " \"'<>#", true, false, true, false, null, 208, null));
                i13 = iP2;
            }
            if (i13 < i16 && input.charAt(i13) == c10) {
                this.f32990h = b.b(u.f32970k, input, i13 + 1, i16, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a i(String password) {
            kotlin.jvm.internal.q.g(password, "password");
            this.f32985c = b.b(u.f32970k, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a k(int i10) {
            if (1 <= i10 && i10 < 65536) {
                this.f32987e = i10;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i10).toString());
        }

        public final a m() {
            String str = this.f32986d;
            this.f32986d = str != null ? new Rb.j("[\"<>^`{|}]").e(str, "") : null;
            int size = this.f32988f.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list = this.f32988f;
                list.set(i10, b.b(u.f32970k, (String) list.get(i10), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f32989g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = (String) list2.get(i11);
                    list2.set(i11, str2 != null ? b.b(u.f32970k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f32990h;
            this.f32990h = str3 != null ? b.b(u.f32970k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a o(String scheme) {
            kotlin.jvm.internal.q.g(scheme, "scheme");
            if (Rb.m.x(scheme, "http", true)) {
                this.f32983a = "http";
                return this;
            }
            if (Rb.m.x(scheme, "https", true)) {
                this.f32983a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        public final void p(String str) {
            this.f32990h = str;
        }

        public final void q(String str) {
            kotlin.jvm.internal.q.g(str, "<set-?>");
            this.f32985c = str;
        }

        public final void r(String str) {
            kotlin.jvm.internal.q.g(str, "<set-?>");
            this.f32984b = str;
        }

        public final void s(String str) {
            this.f32986d = str;
        }

        public final void t(int i10) {
            this.f32987e = i10;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f32983a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f32984b.length() > 0 || this.f32985c.length() > 0) {
                sb2.append(this.f32984b);
                if (this.f32985c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f32985c);
                }
                sb2.append('@');
            }
            String str2 = this.f32986d;
            if (str2 != null) {
                kotlin.jvm.internal.q.d(str2);
                if (Rb.m.M(str2, ':', false, 2, null)) {
                    sb2.append('[');
                    sb2.append(this.f32986d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f32986d);
                }
            }
            if (this.f32987e != -1 || this.f32983a != null) {
                int iB = b();
                String str3 = this.f32983a;
                if (str3 != null) {
                    b bVar = u.f32970k;
                    kotlin.jvm.internal.q.d(str3);
                    if (iB != bVar.c(str3)) {
                        sb2.append(':');
                        sb2.append(iB);
                    }
                } else {
                    sb2.append(':');
                    sb2.append(iB);
                }
            }
            b bVar2 = u.f32970k;
            bVar2.i(this.f32988f, sb2);
            if (this.f32989g != null) {
                sb2.append('?');
                List list = this.f32989g;
                kotlin.jvm.internal.q.d(list);
                bVar2.k(list, sb2);
            }
            if (this.f32990h != null) {
                sb2.append('#');
                sb2.append(this.f32990h);
            }
            String string = sb2.toString();
            kotlin.jvm.internal.q.f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        public final void u(String str) {
            this.f32983a = str;
        }

        public final a v(String username) {
            kotlin.jvm.internal.q.g(username, "username");
            this.f32984b = b.b(u.f32970k, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            if ((i12 & 16) != 0) {
                z11 = false;
            }
            if ((i12 & 32) != 0) {
                z12 = false;
            }
            if ((i12 & 64) != 0) {
                z13 = false;
            }
            if ((i12 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                charset = null;
            }
            return bVar.a(str, i10, i11, str2, z10, z11, z12, z13, charset);
        }

        private final boolean e(String str, int i10, int i11) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && oc.e.I(str.charAt(i10 + 1)) != -1 && oc.e.I(str.charAt(i12)) != -1;
        }

        public static /* synthetic */ String h(b bVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return bVar.g(str, i10, i11, z10);
        }

        private final void l(C0714e c0714e, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
            int iCharCount = i10;
            C0714e c0714e2 = null;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z12) {
                        c0714e.N(z10 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z13)) {
                            if (!Rb.m.M(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z10 && (!z11 || e(str, iCharCount, i11))))) {
                                c0714e.E1(iCodePointAt);
                            }
                        }
                        if (c0714e2 == null) {
                            c0714e2 = new C0714e();
                        }
                        if (charset == null || kotlin.jvm.internal.q.b(charset, StandardCharsets.UTF_8)) {
                            c0714e2.E1(iCodePointAt);
                        } else {
                            c0714e2.A1(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!c0714e2.F0()) {
                            byte b10 = c0714e2.readByte();
                            c0714e.G0(37);
                            c0714e.G0(u.f32971l[((b10 & 255) >> 4) & 15]);
                            c0714e.G0(u.f32971l[b10 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void m(C0714e c0714e, String str, int i10, int i11, boolean z10) {
            int i12;
            while (i10 < i11) {
                int iCodePointAt = str.codePointAt(i10);
                if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                    int I10 = oc.e.I(str.charAt(i10 + 1));
                    int I11 = oc.e.I(str.charAt(i12));
                    if (I10 == -1 || I11 == -1) {
                        c0714e.E1(iCodePointAt);
                        i10 += Character.charCount(iCodePointAt);
                    } else {
                        c0714e.G0((I10 << 4) + I11);
                        i10 = Character.charCount(iCodePointAt) + i12;
                    }
                } else if (iCodePointAt == 43 && z10) {
                    c0714e.G0(32);
                    i10++;
                } else {
                    c0714e.E1(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                }
            }
        }

        public final String a(String str, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
            kotlin.jvm.internal.q.g(str, "<this>");
            kotlin.jvm.internal.q.g(encodeSet, "encodeSet");
            int iCharCount = i10;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || Rb.m.M(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z10 || (z11 && !e(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                    C0714e c0714e = new C0714e();
                    c0714e.S(str, i10, iCharCount);
                    l(c0714e, str, iCharCount, i11, encodeSet, z10, z11, z12, z13, charset);
                    return c0714e.c1();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int c(String scheme) {
            kotlin.jvm.internal.q.g(scheme, "scheme");
            if (kotlin.jvm.internal.q.b(scheme, "http")) {
                return 80;
            }
            return kotlin.jvm.internal.q.b(scheme, "https") ? 443 : -1;
        }

        public final u d(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            return new a().h(null, str).a();
        }

        public final u f(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i10, int i11, boolean z10) {
            kotlin.jvm.internal.q.g(str, "<this>");
            for (int i12 = i10; i12 < i11; i12++) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    C0714e c0714e = new C0714e();
                    c0714e.S(str, i10, i12);
                    m(c0714e, str, i12, i11, z10);
                    return c0714e.c1();
                }
            }
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void i(List list, StringBuilder out) {
            kotlin.jvm.internal.q.g(list, "<this>");
            kotlin.jvm.internal.q.g(out, "out");
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                out.append('/');
                out.append((String) list.get(i10));
            }
        }

        public final List j(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                String str2 = str;
                int iY = Rb.m.Y(str2, '&', i10, false, 4, null);
                if (iY == -1) {
                    iY = str2.length();
                }
                int iY2 = Rb.m.Y(str2, '=', i10, false, 4, null);
                if (iY2 == -1 || iY2 > iY) {
                    String strSubstring = str2.substring(i10, iY);
                    kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i10, iY2);
                    kotlin.jvm.internal.q.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iY2 + 1, iY);
                    kotlin.jvm.internal.q.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iY + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder out) {
            kotlin.jvm.internal.q.g(list, "<this>");
            kotlin.jvm.internal.q.g(out, "out");
            Ob.e eVarO = Ob.k.o(Ob.k.q(0, list.size()), 2);
            int iE = eVarO.e();
            int iF = eVarO.f();
            int iG = eVarO.g();
            if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
                return;
            }
            while (true) {
                String str = (String) list.get(iE);
                String str2 = (String) list.get(iE + 1);
                if (iE > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (iE == iF) {
                    return;
                } else {
                    iE += iG;
                }
            }
        }

        private b() {
        }
    }

    public u(String scheme, String username, String password, String host, int i10, List pathSegments, List list, String str, String url) {
        kotlin.jvm.internal.q.g(scheme, "scheme");
        kotlin.jvm.internal.q.g(username, "username");
        kotlin.jvm.internal.q.g(password, "password");
        kotlin.jvm.internal.q.g(host, "host");
        kotlin.jvm.internal.q.g(pathSegments, "pathSegments");
        kotlin.jvm.internal.q.g(url, "url");
        this.f32972a = scheme;
        this.f32973b = username;
        this.f32974c = password;
        this.f32975d = host;
        this.f32976e = i10;
        this.f32977f = pathSegments;
        this.f32978g = list;
        this.f32979h = str;
        this.f32980i = url;
        this.f32981j = kotlin.jvm.internal.q.b(scheme, "https");
    }

    public static final u h(String str) {
        return f32970k.d(str);
    }

    public static final u m(String str) {
        return f32970k.f(str);
    }

    public final String b() {
        if (this.f32979h == null) {
            return null;
        }
        String strSubstring = this.f32980i.substring(Rb.m.Y(this.f32980i, '#', 0, false, 6, null) + 1);
        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.f32974c.length() == 0) {
            return "";
        }
        String strSubstring = this.f32980i.substring(Rb.m.Y(this.f32980i, ':', this.f32972a.length() + 3, false, 4, null) + 1, Rb.m.Y(this.f32980i, '@', 0, false, 6, null));
        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iY = Rb.m.Y(this.f32980i, '/', this.f32972a.length() + 3, false, 4, null);
        String str = this.f32980i;
        String strSubstring = this.f32980i.substring(iY, oc.e.q(str, "?#", iY, str.length()));
        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List e() {
        int iY = Rb.m.Y(this.f32980i, '/', this.f32972a.length() + 3, false, 4, null);
        String str = this.f32980i;
        int iQ = oc.e.q(str, "?#", iY, str.length());
        ArrayList arrayList = new ArrayList();
        while (iY < iQ) {
            int i10 = iY + 1;
            int iP = oc.e.p(this.f32980i, '/', i10, iQ);
            String strSubstring = this.f32980i.substring(i10, iP);
            kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iY = iP;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && kotlin.jvm.internal.q.b(((u) obj).f32980i, this.f32980i);
    }

    public final String f() {
        if (this.f32978g == null) {
            return null;
        }
        int iY = Rb.m.Y(this.f32980i, '?', 0, false, 6, null) + 1;
        String str = this.f32980i;
        String strSubstring = this.f32980i.substring(iY, oc.e.p(str, '#', iY, str.length()));
        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.f32973b.length() == 0) {
            return "";
        }
        int length = this.f32972a.length() + 3;
        String str = this.f32980i;
        String strSubstring = this.f32980i.substring(length, oc.e.q(str, ":@", length, str.length()));
        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public int hashCode() {
        return this.f32980i.hashCode();
    }

    public final String i() {
        return this.f32975d;
    }

    public final boolean j() {
        return this.f32981j;
    }

    public final a k() {
        a aVar = new a();
        aVar.u(this.f32972a);
        aVar.r(g());
        aVar.q(c());
        aVar.s(this.f32975d);
        aVar.t(this.f32976e != f32970k.c(this.f32972a) ? this.f32976e : -1);
        aVar.d().clear();
        aVar.d().addAll(e());
        aVar.c(f());
        aVar.p(b());
        return aVar;
    }

    public final a l(String link) {
        kotlin.jvm.internal.q.g(link, "link");
        try {
            return new a().h(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int n() {
        return this.f32976e;
    }

    public final String o() {
        if (this.f32978g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f32970k.k(this.f32978g, sb2);
        return sb2.toString();
    }

    public final String p() {
        a aVarL = l("/...");
        kotlin.jvm.internal.q.d(aVarL);
        return aVarL.v("").i("").a().toString();
    }

    public final u q(String link) {
        kotlin.jvm.internal.q.g(link, "link");
        a aVarL = l(link);
        if (aVarL != null) {
            return aVarL.a();
        }
        return null;
    }

    public final String r() {
        return this.f32972a;
    }

    public final URI s() {
        String string = k().m().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                URI uriCreate = URI.create(new Rb.j("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").e(string, ""));
                kotlin.jvm.internal.q.f(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final URL t() {
        try {
            return new URL(this.f32980i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String toString() {
        return this.f32980i;
    }
}
