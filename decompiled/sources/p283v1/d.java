package p283v1;

import android.text.Layout;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Geo;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2245f;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p191o0.O;
import p191o0.q;
import p205p1.i;
import p205p1.k;
import p205p1.m;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f36367b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f36368c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f36369d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f36370e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f36371f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f36372g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f36373h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f36374i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f36375a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f36376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f36377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f36378c;

        a(float f10, int i10, int i11) {
            this.f36376a = f10;
            this.f36377b = i10;
            this.f36378c = i11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f36379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f36380b;

        b(int i10, int i11) {
            this.f36379a = i10;
            this.f36380b = i11;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f36375a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static g d(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals(SentryLogEvent.JsonKeys.BODY) || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals(Geo.JsonKeys.REGION) || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    private static Layout.Alignment f(String str) {
        String strE = K6.b.e(str);
        strE.getClass();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int g(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f36373h.matcher(attributeValue);
        if (!matcher.matches()) {
            q.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
        boolean z10 = true;
        try {
            int i11 = Integer.parseInt((String) AbstractC2240a.e(matcher.group(1)));
            int i12 = Integer.parseInt((String) AbstractC2240a.e(matcher.group(2)));
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            AbstractC2240a.b(z10, "Invalid cell resolution " + i11 + " " + i12);
            return i12;
        } catch (NumberFormatException unused) {
            q.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
    }

    private static void h(String str, g gVar) throws m {
        Matcher matcher;
        String[] strArrR1 = N.r1(str, "\\s+");
        if (strArrR1.length == 1) {
            matcher = f36369d.matcher(str);
        } else {
            if (strArrR1.length != 2) {
                throw new m("Invalid number of entries for fontSize: " + strArrR1.length + ".");
            }
            matcher = f36369d.matcher(strArrR1[1]);
            q.h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new m("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) AbstractC2240a.e(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                gVar.z(3);
                break;
            case "em":
                gVar.z(2);
                break;
            case "px":
                gVar.z(1);
                break;
            default:
                throw new m("Invalid unit for fontSize: '" + str2 + "'.");
        }
        gVar.y(Float.parseFloat((String) AbstractC2240a.e(matcher.group(1))));
    }

    private static a i(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", RRWebVideoEvent.JsonKeys.FRAME_RATE);
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrR1 = N.r1(attributeValue2, " ");
            AbstractC2240a.b(strArrR1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(strArrR1[0]) / Integer.parseInt(strArrR1[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f36374i;
        int i11 = aVar.f36377b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f36378c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    private static Map j(XmlPullParser xmlPullParser, Map map, int i10, b bVar, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "style")) {
                String strA = O.a(xmlPullParser, "style");
                g gVarO = o(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : p(strA)) {
                        gVarO.a((g) map.get(str));
                    }
                }
                String strG = gVarO.g();
                if (strG != null) {
                    map.put(strG, gVarO);
                }
            } else if (O.f(xmlPullParser, Geo.JsonKeys.REGION)) {
                e eVarM = m(xmlPullParser, i10, bVar);
                if (eVarM != null) {
                    map2.put(eVarM.f36381a, eVarM);
                }
            } else if (O.f(xmlPullParser, "metadata")) {
                k(xmlPullParser, map3);
            }
        } while (!O.d(xmlPullParser, "head"));
        return map;
    }

    private static void k(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "image") && (strA = O.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!O.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0035  */
    private static c l(XmlPullParser xmlPullParser, c cVar, Map map, a aVar) throws m {
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        g gVarO = o(xmlPullParser, null);
        long j10 = -9223372036854775807L;
        long jQ = -9223372036854775807L;
        long jQ2 = -9223372036854775807L;
        long jQ3 = -9223372036854775807L;
        String str = "";
        int i10 = 0;
        String strSubstring = null;
        while (i10 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            long j11 = j10;
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i10++;
                    j10 = j11;
                    break;
                case "dur":
                    jQ3 = q(attributeValue, aVar);
                    break;
                case "end":
                    jQ2 = q(attributeValue, aVar);
                    break;
                case "begin":
                    jQ = q(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrP = p(attributeValue);
                    if (strArrP.length > 0) {
                        strArr = strArrP;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i10++;
            j10 = j11;
        }
        long j12 = j10;
        if (cVar != null) {
            long j13 = cVar.f36357d;
            if (j13 != j12) {
                if (jQ != j12) {
                    jQ += j13;
                }
                if (jQ2 != j12) {
                    jQ2 += j13;
                }
            }
        }
        long j14 = jQ;
        if (jQ2 == j12) {
            if (jQ3 != j12) {
                jQ2 = j14 + jQ3;
            } else if (cVar != null) {
                long j15 = cVar.f36358e;
                if (j15 != j12) {
                    jQ2 = j15;
                }
            }
        }
        return c.c(xmlPullParser.getName(), j14, jQ2, gVarO, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    private static e m(XmlPullParser xmlPullParser, int i10, b bVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i11;
        int i12;
        byte b10 = 0;
        int i13 = 1;
        String strA = O.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = O.a(xmlPullParser, "origin");
        if (strA2 == null) {
            q.h("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f36371f;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = f36372g;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                f10 = Float.parseFloat((String) AbstractC2240a.e(matcher.group(1))) / 100.0f;
                f11 = Float.parseFloat((String) AbstractC2240a.e(matcher.group(2))) / 100.0f;
            } catch (NumberFormatException unused) {
                q.h("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                q.h("TtmlParser", "Ignoring region with unsupported origin: " + strA2);
                return null;
            }
            if (bVar == null) {
                q.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i14 = Integer.parseInt((String) AbstractC2240a.e(matcher2.group(1)));
                int i15 = Integer.parseInt((String) AbstractC2240a.e(matcher2.group(2)));
                float f14 = i14 / bVar.f36379a;
                float f15 = i15 / bVar.f36380b;
                f10 = f14;
                f11 = f15;
            } catch (NumberFormatException unused2) {
                q.h("TtmlParser", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        }
        String strA3 = O.a(xmlPullParser, "extent");
        if (strA3 == null) {
            q.h("TtmlParser", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strA3);
        Matcher matcher4 = pattern2.matcher(strA3);
        if (matcher3.matches()) {
            try {
                f12 = Float.parseFloat((String) AbstractC2240a.e(matcher3.group(1))) / 100.0f;
                f13 = Float.parseFloat((String) AbstractC2240a.e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                q.h("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                q.h("TtmlParser", "Ignoring region with unsupported extent: " + strA2);
                return null;
            }
            if (bVar == null) {
                q.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i16 = Integer.parseInt((String) AbstractC2240a.e(matcher4.group(1)));
                int i17 = Integer.parseInt((String) AbstractC2240a.e(matcher4.group(2)));
                float f16 = i16 / bVar.f36379a;
                f13 = i17 / bVar.f36380b;
                f12 = f16;
            } catch (NumberFormatException unused4) {
                q.h("TtmlParser", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        float f17 = f13;
        String strA4 = O.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strE = K6.b.e(strA4);
            strE.getClass();
            if (strE.equals("center")) {
                f11 += f17 / 2.0f;
                i11 = 1;
            } else if (strE.equals("after")) {
                f11 += f17;
                i11 = 2;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        float f18 = f11;
        float f19 = 1.0f / i10;
        String strA5 = O.a(xmlPullParser, "writingMode");
        if (strA5 != null) {
            String strE2 = K6.b.e(strA5);
            strE2.getClass();
            switch (strE2.hashCode()) {
                case 3694:
                    if (!strE2.equals("tb")) {
                        b10 = -1;
                    }
                    break;
                case 3553396:
                    b10 = !strE2.equals("tblr") ? (byte) -1 : (byte) 1;
                    break;
                case 3553576:
                    b10 = !strE2.equals("tbrl") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i12 = 2;
                    break;
                default:
                    i13 = androidx.customview.widget.a.INVALID_ID;
                case 2:
                    i12 = i13;
                    break;
            }
        } else {
            i13 = androidx.customview.widget.a.INVALID_ID;
            i12 = i13;
        }
        return new e(strA, f10, f18, 0, i11, f12, f17, 1, f19, i12);
    }

    private static float n(String str) {
        Matcher matcher = f36370e.matcher(str);
        if (!matcher.matches()) {
            q.h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) AbstractC2240a.e(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            q.i("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    private static g o(XmlPullParser xmlPullParser, g gVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    gVar = d(gVar).B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    gVar = d(gVar).x(attributeValue);
                    break;
                case "textAlign":
                    gVar = d(gVar).H(f(attributeValue));
                    break;
                case "textDecoration":
                    String strE = K6.b.e(attributeValue);
                    strE.getClass();
                    switch (strE) {
                        case "nounderline":
                            gVar = d(gVar).K(false);
                            break;
                        case "underline":
                            gVar = d(gVar).K(true);
                            break;
                        case "nolinethrough":
                            gVar = d(gVar).C(false);
                            break;
                        case "linethrough":
                            gVar = d(gVar).C(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    gVar = d(gVar).v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        gVar = d(gVar).A(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strE2 = K6.b.e(attributeValue);
                    strE2.getClass();
                    switch (strE2) {
                        case "baseContainer":
                        case "base":
                            gVar = d(gVar).F(2);
                            break;
                        case "container":
                            gVar = d(gVar).F(1);
                            break;
                        case "delimiter":
                            gVar = d(gVar).F(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = d(gVar).F(3);
                            break;
                    }
                    break;
                case "color":
                    gVar = d(gVar);
                    try {
                        gVar.w(AbstractC2245f.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        q.h("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    gVar = d(gVar).G(n(attributeValue));
                    break;
                case "textCombine":
                    String strE3 = K6.b.e(attributeValue);
                    strE3.getClass();
                    if (!strE3.equals("all")) {
                        if (strE3.equals("none")) {
                            gVar = d(gVar).I(false);
                        }
                        break;
                    } else {
                        gVar = d(gVar).I(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        gVar = d(gVar);
                        h(attributeValue, gVar);
                        break;
                    } catch (m unused2) {
                        q.h("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    gVar = d(gVar).J(p283v1.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strE4 = K6.b.e(attributeValue);
                    strE4.getClass();
                    if (!strE4.equals("before")) {
                        if (strE4.equals("after")) {
                            gVar = d(gVar).E(2);
                        }
                        break;
                    } else {
                        gVar = d(gVar).E(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    gVar = d(gVar);
                    try {
                        gVar.u(AbstractC2245f.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        q.h("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    gVar = d(gVar).D(f(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    private static String[] p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : N.r1(strTrim, "\\s+");
    }

    private static long q(String str, a aVar) throws m {
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = f36367b.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) AbstractC2240a.e(matcher.group(1))) * 3600) + (Long.parseLong((String) AbstractC2240a.e(matcher.group(2))) * 60) + Long.parseLong((String) AbstractC2240a.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f36376a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f36377b)) / ((double) aVar.f36376a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f36368c.matcher(str);
        if (!matcher2.matches()) {
            throw new m("Malformed time expression: " + str);
        }
        double d15 = Double.parseDouble((String) AbstractC2240a.e(matcher2.group(1)));
        String str2 = (String) AbstractC2240a.e(matcher2.group(2));
        str2.getClass();
        switch (str2.hashCode()) {
            case 102:
                b10 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b10 = !str2.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b10 = !str2.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b10 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                d10 = aVar.f36376a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aVar.f36378c;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 4:
                d10 = 1000.0d;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            default:
                return (long) (d15 * 1000000.0d);
        }
        d15 *= d11;
        return (long) (d15 * 1000000.0d);
    }

    private static b r(XmlPullParser xmlPullParser) {
        String strA = O.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f36372g.matcher(strA);
        if (!matcher.matches()) {
            q.h("TtmlParser", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) AbstractC2240a.e(matcher.group(1))), Integer.parseInt((String) AbstractC2240a.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            q.h("TtmlParser", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        i.c(b(bArr, i10, i11), bVar, interfaceC2247h);
    }

    @Override // p205p1.s
    public k b(byte[] bArr, int i10, int i11) {
        char c10;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f36375a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            h hVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = 0;
            int iG = 15;
            a aVarI = f36374i;
            b bVarR = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarI = i(xmlPullParserNewPullParser);
                            c10 = 15;
                            iG = g(xmlPullParserNewPullParser, 15);
                            bVarR = r(xmlPullParserNewPullParser);
                        } else {
                            c10 = 15;
                        }
                        a aVar = aVarI;
                        b bVar = bVarR;
                        int i13 = iG;
                        if (e(name)) {
                            if ("head".equals(name)) {
                                j(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarL = l(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarL);
                                    if (cVar != null) {
                                        cVar.a(cVarL);
                                    }
                                } catch (m e10) {
                                    q.i("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            iG = i13;
                            bVarR = bVar;
                            aVarI = aVar;
                        } else {
                            q.f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        iG = i13;
                        bVarR = bVar;
                        aVarI = aVar;
                    } else {
                        c10 = 15;
                        if (eventType == 4) {
                            ((c) AbstractC2240a.e(cVar)).a(c.d(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                hVar = new h((c) AbstractC2240a.e((c) arrayDeque.peek()), map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (k) AbstractC2240a.e(hVar);
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // p205p1.s
    public int c() {
        return 1;
    }
}
