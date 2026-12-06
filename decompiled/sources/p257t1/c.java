package p257t1;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.amazon.a.a.o.b.f;
import com.facebook.react.uimanager.Spacing;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f35851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f35852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f35858j;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f35863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f35864f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f35865g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f35866h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f35867i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f35868j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f35869k;

        private a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f35859a = i10;
            this.f35860b = i11;
            this.f35861c = i12;
            this.f35862d = i13;
            this.f35863e = i14;
            this.f35864f = i15;
            this.f35865g = i16;
            this.f35866h = i17;
            this.f35867i = i18;
            this.f35868j = i19;
            this.f35869k = i20;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), f.f17904a);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            for (int i20 = 0; i20 < strArrSplit.length; i20++) {
                String strE = K6.b.e(strArrSplit[i20].trim());
                strE.getClass();
                switch (strE) {
                    case "italic":
                        i16 = i20;
                        break;
                    case "underline":
                        i17 = i20;
                        break;
                    case "strikeout":
                        i18 = i20;
                        break;
                    case "primarycolour":
                        i12 = i20;
                        break;
                    case "bold":
                        i15 = i20;
                        break;
                    case "name":
                        i10 = i20;
                        break;
                    case "fontsize":
                        i14 = i20;
                        break;
                    case "borderstyle":
                        i19 = i20;
                        break;
                    case "alignment":
                        i11 = i20;
                        break;
                    case "outlinecolour":
                        i13 = i20;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit.length);
            }
            return null;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f35870c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f35871d = Pattern.compile(N.H("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f35872e = Pattern.compile(N.H("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f35873f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f35875b;

        private b(int i10, PointF pointF) {
            this.f35874a = i10;
            this.f35875b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f35873f.matcher(str);
            if (matcher.find()) {
                return c.e((String) AbstractC2240a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f35870c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) AbstractC2240a.e(matcher.group(1));
                try {
                    PointF pointFC = c(str2);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i10 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i10, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f35871d.matcher(str);
            Matcher matcher2 = f35872e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    q.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) AbstractC2240a.e(strGroup)).trim()), Float.parseFloat(((String) AbstractC2240a.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f35870c.matcher(str).replaceAll("");
        }
    }

    private c(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f35849a = str;
        this.f35850b = i10;
        this.f35851c = num;
        this.f35852d = num2;
        this.f35853e = f10;
        this.f35854f = z10;
        this.f35855g = z11;
        this.f35856h = z12;
        this.f35857i = z13;
        this.f35858j = i11;
    }

    public static c b(String str, a aVar) {
        AbstractC2240a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), f.f17904a);
        int length = strArrSplit.length;
        int i10 = aVar.f35869k;
        if (length != i10) {
            q.h("SsaStyle", N.H("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f35859a].trim();
            int i11 = aVar.f35860b;
            int iE = i11 != -1 ? e(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f35861c;
            Integer numH = i12 != -1 ? h(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f35862d;
            Integer numH2 = i13 != -1 ? h(strArrSplit[i13].trim()) : null;
            int i14 = aVar.f35863e;
            float fI = i14 != -1 ? i(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = aVar.f35864f;
            boolean z10 = false;
            boolean z11 = true;
            if (i15 != -1 && f(strArrSplit[i15].trim())) {
                z10 = true;
            }
            int i16 = aVar.f35865g;
            if (i16 == -1 || !f(strArrSplit[i16].trim())) {
                z11 = false;
            }
            int i17 = aVar.f35866h;
            if (i17 == -1 || !f(strArrSplit[i17].trim())) {
                z11 = false;
            }
            int i18 = aVar.f35867i;
            boolean z12 = i18 != -1 && f(strArrSplit[i18].trim());
            int i19 = aVar.f35868j;
            return new c(strTrim, iE, numH, numH2, fI, z10, z11, z11, z12, i19 != -1 ? g(strArrSplit[i19].trim()) : -1);
        } catch (RuntimeException e10) {
            q.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    private static boolean c(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i10) {
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (c(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        q.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            q.i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (d(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        q.h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC2240a.a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(com.google.common.primitives.f.d(((j10 >> 24) & 255) ^ 255), com.google.common.primitives.f.d(j10 & 255), com.google.common.primitives.f.d((j10 >> 8) & 255), com.google.common.primitives.f.d((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            q.i("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            q.i("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }
}
