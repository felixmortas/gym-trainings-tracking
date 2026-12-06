package p002a1;

import com.google.common.collect.AbstractC1768x;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p152l0.C;
import p191o0.O;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f10218a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f10219b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f10220c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) {
        try {
            return b(str);
        } catch (NumberFormatException | C | XmlPullParserException unused) {
            q.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!O.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C.a("Couldn't find xmp metadata", null);
        }
        AbstractC1768x abstractC1768xW = AbstractC1768x.w();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (O.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                abstractC1768xW = c(xmlPullParserNewPullParser);
            } else if (O.f(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC1768xW = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (O.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC1768xW = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!O.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC1768xW.isEmpty()) {
            return null;
        }
        return new c(jE, abstractC1768xW);
    }

    private static AbstractC1768x c(XmlPullParser xmlPullParser) {
        for (String str : f10220c) {
            String strA = O.a(xmlPullParser, str);
            if (strA != null) {
                return AbstractC1768x.y(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return AbstractC1768x.w();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f10218a) {
            String strA = O.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f10219b) {
            String strA = O.a(xmlPullParser, str);
            if (strA != null) {
                long j10 = Long.parseLong(strA);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    private static AbstractC1768x f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (O.f(xmlPullParser, str3)) {
                String strA = O.a(xmlPullParser, str2 + ":Mime");
                String strA2 = O.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = O.a(xmlPullParser, str2 + ":Length");
                String strA4 = O.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return AbstractC1768x.w();
                }
                aVarN.a(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!O.d(xmlPullParser, str4));
        return aVarN.k();
    }
}
