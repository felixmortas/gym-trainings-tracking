package nc;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: nc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2234d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f32747n = new b(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2234d f32748o = new a().d().a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2234d f32749p = new a().f().c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f32751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f32754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f32755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f32756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f32757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f32758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f32759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f32760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f32761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f32762m;

    /* JADX INFO: renamed from: nc.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f32763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f32764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f32765c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f32766d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f32767e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f32768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f32769g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f32770h;

        private final int b(long j10) {
            return j10 > 2147483647L ? ViewDefaults.NUMBER_OF_LINES : (int) j10;
        }

        public final C2234d a() {
            return new C2234d(this.f32763a, this.f32764b, this.f32765c, -1, false, false, false, this.f32766d, this.f32767e, this.f32768f, this.f32769g, this.f32770h, null, null);
        }

        public final a c(int i10, TimeUnit timeUnit) {
            kotlin.jvm.internal.q.g(timeUnit, "timeUnit");
            if (i10 >= 0) {
                this.f32766d = b(timeUnit.toSeconds(i10));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i10).toString());
        }

        public final a d() {
            this.f32763a = true;
            return this;
        }

        public final a e() {
            this.f32764b = true;
            return this;
        }

        public final a f() {
            this.f32768f = true;
            return this;
        }
    }

    /* JADX INFO: renamed from: nc.d$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (Rb.m.M(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:41:0x0106  */
        /* JADX WARN: Code duplicated, block: B:43:0x010e  */
        /* JADX WARN: Code duplicated, block: B:44:0x0114  */
        /* JADX WARN: Code duplicated, block: B:46:0x011c  */
        /* JADX WARN: Code duplicated, block: B:47:0x0122  */
        /* JADX WARN: Code duplicated, block: B:49:0x012a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0130  */
        /* JADX WARN: Code duplicated, block: B:52:0x0138  */
        /* JADX WARN: Code duplicated, block: B:53:0x013f  */
        /* JADX WARN: Code duplicated, block: B:55:0x0147  */
        /* JADX WARN: Code duplicated, block: B:56:0x014f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0157  */
        /* JADX WARN: Code duplicated, block: B:59:0x015d  */
        /* JADX WARN: Code duplicated, block: B:61:0x0166  */
        /* JADX WARN: Code duplicated, block: B:62:0x016e  */
        /* JADX WARN: Code duplicated, block: B:64:0x0176  */
        /* JADX WARN: Code duplicated, block: B:65:0x017e  */
        /* JADX WARN: Code duplicated, block: B:67:0x0186  */
        public final C2234d b(t tVar) {
            int iA;
            int iA2;
            boolean z10;
            String string;
            int i10;
            String str;
            String string2;
            t headers = tVar;
            kotlin.jvm.internal.q.g(headers, "headers");
            int size = headers.size();
            boolean z11 = true;
            boolean z12 = true;
            int i11 = 0;
            String str2 = null;
            boolean z13 = false;
            boolean z14 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i11 < size) {
                String strC = headers.c(i11);
                String strI = headers.i(i11);
                if (Rb.m.x(strC, "Cache-Control", z11)) {
                    if (str2 == null) {
                        str2 = strI;
                    }
                    iA = 0;
                    while (iA < strI.length()) {
                        iA2 = a(strI, "=,;", iA);
                        String strSubstring = strI.substring(iA, iA2);
                        z10 = z11;
                        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = Rb.m.U0(strSubstring).toString();
                        if (iA2 != strI.length()) {
                            i10 = size;
                            if (strI.charAt(iA2) == ',' && strI.charAt(iA2) != ';') {
                                int iD = oc.e.D(strI, iA2 + 1);
                                if (iD >= strI.length() || strI.charAt(iD) != '\"') {
                                    str = strI;
                                    iA = a(str, ",;", iD);
                                    String strSubstring2 = str.substring(iD, iA);
                                    kotlin.jvm.internal.q.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string2 = Rb.m.U0(strSubstring2).toString();
                                } else {
                                    int i12 = iD + 1;
                                    String str3 = strI;
                                    int iY5 = Rb.m.Y(str3, '\"', i12, false, 4, null);
                                    str = str3;
                                    String strSubstring3 = str.substring(i12, iY5);
                                    kotlin.jvm.internal.q.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iA = iY5 + 1;
                                    string2 = strSubstring3;
                                }
                            }
                            if (Rb.m.x("no-cache", string, z10)) {
                                z11 = z10;
                                z13 = z11;
                            } else if (Rb.m.x("no-store", string, z10)) {
                                z11 = z10;
                                z14 = z11;
                            } else {
                                if (Rb.m.x("max-age", string, z10)) {
                                    iY = oc.e.Y(string2, -1);
                                } else if (Rb.m.x("s-maxage", string, z10)) {
                                    iY2 = oc.e.Y(string2, -1);
                                } else if (Rb.m.x("private", string, z10)) {
                                    z11 = z10;
                                    z15 = z11;
                                } else if (Rb.m.x("public", string, z10)) {
                                    z11 = z10;
                                    z16 = z11;
                                } else if (Rb.m.x("must-revalidate", string, z10)) {
                                    z11 = z10;
                                    z17 = z11;
                                } else if (Rb.m.x("max-stale", string, z10)) {
                                    iY3 = oc.e.Y(string2, ViewDefaults.NUMBER_OF_LINES);
                                } else if (Rb.m.x("min-fresh", string, z10)) {
                                    iY4 = oc.e.Y(string2, -1);
                                } else if (Rb.m.x("only-if-cached", string, z10)) {
                                    z11 = z10;
                                    z18 = z11;
                                } else if (Rb.m.x("no-transform", string, z10)) {
                                    z11 = z10;
                                    z19 = z11;
                                } else if (Rb.m.x("immutable", string, z10)) {
                                    z11 = z10;
                                    z20 = z11;
                                }
                                z11 = z10;
                            }
                            strI = str;
                            size = i10;
                        } else {
                            i10 = size;
                        }
                        str = strI;
                        iA = iA2 + 1;
                        string2 = null;
                        if (Rb.m.x("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (Rb.m.x("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (Rb.m.x("max-age", string, z10)) {
                                iY = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("s-maxage", string, z10)) {
                                iY2 = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (Rb.m.x("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (Rb.m.x("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (Rb.m.x("max-stale", string, z10)) {
                                iY3 = oc.e.Y(string2, ViewDefaults.NUMBER_OF_LINES);
                            } else if (Rb.m.x("min-fresh", string, z10)) {
                                iY4 = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (Rb.m.x("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (Rb.m.x("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strI = str;
                        size = i10;
                    }
                    i11++;
                    headers = tVar;
                    z11 = z11;
                    size = size;
                } else {
                    if (Rb.m.x(strC, "Pragma", z11)) {
                    }
                    i11++;
                    headers = tVar;
                    z11 = z11;
                    size = size;
                }
                z12 = false;
                iA = 0;
                while (iA < strI.length()) {
                    iA2 = a(strI, "=,;", iA);
                    String strSubstring4 = strI.substring(iA, iA2);
                    z10 = z11;
                    kotlin.jvm.internal.q.f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = Rb.m.U0(strSubstring4).toString();
                    if (iA2 != strI.length()) {
                        i10 = size;
                        if (strI.charAt(iA2) == ',') {
                        }
                        if (Rb.m.x("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (Rb.m.x("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (Rb.m.x("max-age", string, z10)) {
                                iY = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("s-maxage", string, z10)) {
                                iY2 = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (Rb.m.x("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (Rb.m.x("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (Rb.m.x("max-stale", string, z10)) {
                                iY3 = oc.e.Y(string2, ViewDefaults.NUMBER_OF_LINES);
                            } else if (Rb.m.x("min-fresh", string, z10)) {
                                iY4 = oc.e.Y(string2, -1);
                            } else if (Rb.m.x("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (Rb.m.x("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (Rb.m.x("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strI = str;
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    str = strI;
                    iA = iA2 + 1;
                    string2 = null;
                    if (Rb.m.x("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (Rb.m.x("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (Rb.m.x("max-age", string, z10)) {
                            iY = oc.e.Y(string2, -1);
                        } else if (Rb.m.x("s-maxage", string, z10)) {
                            iY2 = oc.e.Y(string2, -1);
                        } else if (Rb.m.x("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (Rb.m.x("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (Rb.m.x("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (Rb.m.x("max-stale", string, z10)) {
                            iY3 = oc.e.Y(string2, ViewDefaults.NUMBER_OF_LINES);
                        } else if (Rb.m.x("min-fresh", string, z10)) {
                            iY4 = oc.e.Y(string2, -1);
                        } else if (Rb.m.x("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (Rb.m.x("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (Rb.m.x("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strI = str;
                    size = i10;
                }
                i11++;
                headers = tVar;
                z11 = z11;
                size = size;
            }
            return new C2234d(z13, z14, iY, iY2, z15, z16, z17, iY3, iY4, z18, z19, z20, !z12 ? null : str2, null);
        }

        private b() {
        }
    }

    public /* synthetic */ C2234d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    public final boolean a() {
        return this.f32754e;
    }

    public final boolean b() {
        return this.f32755f;
    }

    public final int c() {
        return this.f32752c;
    }

    public final int d() {
        return this.f32757h;
    }

    public final int e() {
        return this.f32758i;
    }

    public final boolean f() {
        return this.f32756g;
    }

    public final boolean g() {
        return this.f32750a;
    }

    public final boolean h() {
        return this.f32751b;
    }

    public final boolean i() {
        return this.f32759j;
    }

    public String toString() {
        String str = this.f32762m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f32750a) {
            sb2.append("no-cache, ");
        }
        if (this.f32751b) {
            sb2.append("no-store, ");
        }
        if (this.f32752c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f32752c);
            sb2.append(", ");
        }
        if (this.f32753d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f32753d);
            sb2.append(", ");
        }
        if (this.f32754e) {
            sb2.append("private, ");
        }
        if (this.f32755f) {
            sb2.append("public, ");
        }
        if (this.f32756g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f32757h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f32757h);
            sb2.append(", ");
        }
        if (this.f32758i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f32758i);
            sb2.append(", ");
        }
        if (this.f32759j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f32760k) {
            sb2.append("no-transform, ");
        }
        if (this.f32761l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "StringBuilder().apply(builderAction).toString()");
        this.f32762m = string;
        return string;
    }

    private C2234d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f32750a = z10;
        this.f32751b = z11;
        this.f32752c = i10;
        this.f32753d = i11;
        this.f32754e = z12;
        this.f32755f = z13;
        this.f32756g = z14;
        this.f32757h = i12;
        this.f32758i = i13;
        this.f32759j = z15;
        this.f32760k = z16;
        this.f32761l = z17;
        this.f32762m = str;
    }
}
