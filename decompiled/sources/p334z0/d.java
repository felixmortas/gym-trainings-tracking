package p334z0;

import K6.b;
import O0.n;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.amazon.a.a.o.b.f;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.F;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.reactcommunity.rndatetimepicker.Common;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p152l0.AbstractC2202i;
import p152l0.B;
import p152l0.C;
import p152l0.C2208o;
import p152l0.C2212t;
import p152l0.w;
import p166m1.o;
import p191o0.AbstractC2240a;
import p191o0.J;
import p191o0.N;
import p191o0.O;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public class d extends DefaultHandler implements n.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f38982b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f38983c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f38984d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f38985e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f38986a;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f38987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC1768x f38988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k f38989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f38990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f38991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f38992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f38993g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f38994h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List f38995i;

        public a(C2212t c2212t, List list, k kVar, String str, ArrayList arrayList, ArrayList arrayList2, List list2, List list3, long j10) {
            this.f38987a = c2212t;
            this.f38988b = AbstractC1768x.r(list);
            this.f38989c = kVar;
            this.f38990d = str;
            this.f38991e = arrayList;
            this.f38992f = arrayList2;
            this.f38994h = list2;
            this.f38995i = list3;
            this.f38993g = j10;
        }
    }

    public d() {
        try {
            this.f38986a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    protected static int D(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f38996a) && (str = eVar.f38997b) != null) {
                Matcher matcher = f38983c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                q.h("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.f38997b);
            }
        }
        return -1;
    }

    protected static int E(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f38996a) && (str = eVar.f38997b) != null) {
                Matcher matcher = f38984d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                q.h("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.f38997b);
            }
        }
        return -1;
    }

    protected static long H(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : N.b1(attributeValue);
    }

    protected static e I(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR1 = r0(xmlPullParser, "value", null);
        String strR2 = r0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!O.d(xmlPullParser, str));
        return new e(strR0, strR1, strR2);
    }

    protected static int J(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strE = b.e(attributeValue);
        strE.getClass();
        switch (strE) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f800":
                return 5;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU <= 0 || iU >= 33) {
            return -1;
        }
        return iU;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long M(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : N.c1(attributeValue);
    }

    protected static String N(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            String str = eVar.f38996a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.f38997b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.f38997b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float R(XmlPullParser xmlPullParser, String str, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f10 : Float.parseFloat(attributeValue);
    }

    protected static float S(XmlPullParser xmlPullParser, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, RRWebVideoEvent.JsonKeys.FRAME_RATE);
        if (attributeValue != null) {
            Matcher matcher = f38982b.matcher(attributeValue);
            if (matcher.matches()) {
                int i10 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i10 / Integer.parseInt(strGroup) : i10;
            }
        }
        return f10;
    }

    protected static int U(XmlPullParser xmlPullParser, String str, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i10 : Integer.parseInt(attributeValue);
    }

    protected static long W(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (b.a("http://dashif.org/guidelines/last-segment-number", eVar.f38996a)) {
                return Long.parseLong(eVar.f38997b);
            }
        }
        return -1L;
    }

    protected static long X(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Long.parseLong(attributeValue);
    }

    protected static int Z(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU >= 0) {
            int[] iArr = f38985e;
            if (iU < iArr.length) {
                return iArr[iU];
            }
        }
        return -1;
    }

    private long b(List list, long j10, long j11, int i10, long j12) {
        int iL = i10 >= 0 ? i10 + 1 : (int) N.l(j12 - j10, j11);
        for (int i11 = 0; i11 < iL; i11++) {
            list.add(m(j10, j11));
            j10 += j11;
        }
        return j10;
    }

    private static int p(int i10, int i11) {
        if (i10 == -1) {
            return i11;
        }
        if (i11 == -1) {
            return i10;
        }
        AbstractC2240a.g(i10 == i11);
        return i10;
    }

    private static String q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        AbstractC2240a.g(str.equals(str2));
        return str;
    }

    private static void r(ArrayList arrayList) {
        String str;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                str = null;
                break;
            }
            C2208o.b bVar = (C2208o.b) arrayList.get(i10);
            if (AbstractC2202i.f31311c.equals(bVar.f31354b) && (str = bVar.f31355c) != null) {
                arrayList.remove(i10);
                break;
            }
            i10++;
        }
        if (str == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C2208o.b bVar2 = (C2208o.b) arrayList.get(i11);
            if (AbstractC2202i.f31310b.equals(bVar2.f31354b) && bVar2.f31355c == null) {
                arrayList.set(i11, new C2208o.b(AbstractC2202i.f31311c, str, bVar2.f31356d, bVar2.f31357e));
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static void s(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2208o.b bVar = (C2208o.b) arrayList.get(size);
            if (!bVar.o()) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (((C2208o.b) arrayList.get(i10)).d(bVar)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    protected static String s0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                w(xmlPullParser);
            }
        } while (!O.d(xmlPullParser, str));
        return text;
    }

    private static long t(long j10, long j11) {
        if (j11 != -9223372036854775807L) {
            j10 = j11;
        }
        if (j10 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j10;
    }

    private static String u(String str, String str2) {
        if (B.o(str)) {
            return B.c(str2);
        }
        if (B.s(str)) {
            return B.n(str2);
        }
        if (B.r(str) || B.p(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = B.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    private boolean v(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (O.e(xmlPullParser)) {
            int i10 = 1;
            while (i10 != 0) {
                xmlPullParser.next();
                if (O.e(xmlPullParser)) {
                    i10++;
                } else if (O.c(xmlPullParser)) {
                    i10--;
                }
            }
        }
    }

    protected int A(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", null);
        strR0.getClass();
        int iK = -1;
        switch (strR0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iK = K(xmlPullParser);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iK = U(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iK = J(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iK = Z(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iK = L(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!O.d(xmlPullParser, "AudioChannelConfiguration"));
        return iK;
    }

    protected long B(XmlPullParser xmlPullParser, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j10;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List C(XmlPullParser xmlPullParser, List list, boolean z10) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : z10 ? 1 : androidx.customview.widget.a.INVALID_ID;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i11 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strS0 = s0(xmlPullParser, "BaseURL");
        if (J.c(strS0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strS0;
            }
            return F.j(new b(strS0, attributeValue3, i10, i11));
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            b bVar = (b) list.get(i12);
            String strE = J.e(bVar.f38965a, strS0);
            String str = attributeValue3 == null ? strE : attributeValue3;
            if (z10) {
                i10 = bVar.f38967c;
                i11 = bVar.f38968d;
                str = bVar.f38966b;
            }
            arrayList.add(new b(strE, str, i10, i11));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    protected Pair F(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        UUID uuid;
        String attributeValue;
        String str;
        String text;
        ?? A10;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            String strE = b.e(attributeValue2);
            strE.getClass();
            switch (strE) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = AbstractC2202i.f31311c;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = AbstractC2202i.f31313e;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = AbstractC2202i.f31312d;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = O.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !StringUtils.PROPER_NIL_UUID.equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            uuidArr[i10] = UUID.fromString(strArrSplit[i10]);
                        }
                        uuid = AbstractC2202i.f31310b;
                        byte[] bArrB = o.b(uuid, uuidArr, null);
                        text = null;
                        A10 = bArrB;
                        break;
                    } else {
                        q.h("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        str = null;
                        text = str;
                        A10 = str;
                        break;
                    }
                    break;
                default:
                    uuid = null;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    A10 = str;
                    break;
            }
        } else {
            uuid = null;
            attributeValue = null;
            str = attributeValue;
            text = str;
            A10 = str;
        }
        do {
            xmlPullParser.next();
            if ((O.f(xmlPullParser, "clearkey:Laurl") || O.f(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                A10 = A10;
                text = xmlPullParser.getText();
            } else if (O.f(xmlPullParser, "ms:laurl")) {
                A10 = A10;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (A10 == 0 && O.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidF = o.f(bArrDecode);
                if (uuidF == null) {
                    q.h("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidF;
                    A10 = 0;
                    text = text;
                } else {
                    A10 = bArrDecode;
                    uuid = uuidF;
                    text = text;
                }
            } else if (A10 == 0) {
                UUID uuid2 = AbstractC2202i.f31313e;
                if (uuid2.equals(uuid) && O.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    A10 = o.a(uuid2, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    w(xmlPullParser);
                    A10 = A10;
                    text = text;
                }
            } else {
                w(xmlPullParser);
                A10 = A10;
                text = text;
            }
        } while (!O.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new C2208o.b(uuid, text, "video/mp4", A10) : null);
    }

    protected int G(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if (RRWebVideoEvent.EVENT_TAG.equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair O(XmlPullParser xmlPullParser, String str, String str2, long j10, long j11, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "id", 0L);
        long jX2 = X(xmlPullParser, "duration", -9223372036854775807L);
        long jX3 = X(xmlPullParser, "presentationTime", 0L);
        long jH1 = N.h1(jX2, 1000L, j10);
        long jH2 = N.h1(jX3 - j11, 1000000L, j10);
        String strR0 = r0(xmlPullParser, "messageData", null);
        byte[] bArrP = P(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jH2);
        if (strR0 != null) {
            bArrP = N.z0(strR0);
        }
        return Pair.create(lValueOf, d(str, str2, jX, jH1, bArrP));
    }

    protected byte[] P(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, K6.d.f4284c.name());
        xmlPullParser.nextToken();
        while (!O.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i10), xmlPullParser.getAttributeName(i10), xmlPullParser.getAttributeValue(i10));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case Spacing.BLOCK /* 9 */:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected f Q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long j10;
        String str;
        String str2;
        XmlPullParser xmlPullParser2;
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR1 = r0(xmlPullParser, "value", "");
        long jX = X(xmlPullParser, "timescale", 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Event")) {
                j10 = jX;
                str = strR1;
                str2 = strR0;
                xmlPullParser2 = xmlPullParser;
                arrayList.add(O(xmlPullParser2, str2, str, j10, jX2, byteArrayOutputStream));
            } else {
                j10 = jX;
                str = strR1;
                str2 = strR0;
                xmlPullParser2 = xmlPullParser;
                w(xmlPullParser2);
            }
            if (O.d(xmlPullParser2, "EventStream")) {
                break;
            }
            xmlPullParser = xmlPullParser2;
            strR0 = str2;
            strR1 = str;
            jX = j10;
        }
        long[] jArr = new long[arrayList.size()];
        p044d1.a[] aVarArr = new p044d1.a[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            jArr[i10] = ((Long) pair.first).longValue();
            aVarArr[i10] = (p044d1.a) pair.second;
        }
        return e(str2, str, j10, jArr, aVarArr);
    }

    protected i T(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "sourceURL", "range");
    }

    protected w V(XmlPullParser xmlPullParser) {
        return new w(xmlPullParser.getAttributeValue(null, "lang"), s0(xmlPullParser, "Label"));
    }

    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019e  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9 A[LOOP:0: B:24:0x00a5->B:82:0x01d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x0196 A[SYNTHETIC] */
    protected c Y(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Throwable th;
        long j10;
        d dVar = this;
        boolean zV = dVar.v(dVar.b0(xmlPullParser, "profiles", new String[0]));
        long jH = H(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jM = M(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jM2 = M(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jM3 = zEquals ? M(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jM4 = zEquals ? M(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jM5 = zEquals ? M(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jH2 = H(xmlPullParser, "publishTime", -9223372036854775807L);
        long j11 = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListJ = F.j(new b(uri.toString(), uri.toString(), zV ? 1 : androidx.customview.widget.a.INVALID_ID, 1));
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        long j12 = zEquals ? -9223372036854775807L : 0L;
        ArrayList arrayList9 = arrayListJ;
        long jB = j11;
        boolean z10 = false;
        boolean z11 = false;
        h hVarC0 = null;
        o oVarW0 = null;
        Uri uriF = null;
        l lVarQ0 = null;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "BaseURL")) {
                if (!z11) {
                    jB = dVar.B(xmlPullParser, jB);
                    z11 = true;
                }
                arrayList = arrayList9;
                arrayList2 = arrayList7;
                arrayList8.addAll(dVar.C(xmlPullParser, arrayList, zV));
            } else {
                arrayList = arrayList9;
                arrayList2 = arrayList7;
                if (O.f(xmlPullParser, "ProgramInformation")) {
                    hVarC0 = c0(xmlPullParser);
                } else if (O.f(xmlPullParser, "UTCTiming")) {
                    oVarW0 = w0(xmlPullParser);
                } else if (O.f(xmlPullParser, "Location")) {
                    uriF = J.f(uri.toString(), xmlPullParser.nextText());
                } else {
                    if (O.f(xmlPullParser, "ServiceDescription")) {
                        lVarQ0 = q0(xmlPullParser);
                    } else {
                        if (!O.f(xmlPullParser, "Period") || z10) {
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList2;
                            arrayList9 = arrayList;
                            j12 = j12;
                            jB = jB;
                            w(xmlPullParser);
                        } else {
                            if (arrayList8.isEmpty()) {
                                arrayList3 = arrayList8;
                                arrayList5 = arrayList;
                                arrayList6 = arrayList2;
                                arrayList9 = arrayList5;
                            } else {
                                arrayList5 = arrayList8;
                                arrayList3 = arrayList5;
                                arrayList9 = arrayList;
                                arrayList6 = arrayList2;
                            }
                            Pair pairA0 = a0(xmlPullParser, arrayList5, j12, jB, jH, jM4, zV);
                            g gVar = (g) pairA0.first;
                            ArrayList arrayList10 = arrayList6;
                            if (gVar.f39005b != -9223372036854775807L) {
                                long jLongValue = ((Long) pairA0.second).longValue();
                                long j13 = jLongValue == -9223372036854775807L ? -9223372036854775807L : gVar.f39005b + jLongValue;
                                arrayList4 = arrayList10;
                                arrayList4.add(gVar);
                                j12 = j13;
                            } else {
                                if (!zEquals) {
                                    throw C.c("Unable to determine start of period " + arrayList10.size(), null);
                                }
                                arrayList4 = arrayList10;
                                z10 = true;
                            }
                        }
                        jB = jB;
                        j12 = j12;
                    }
                    if (O.d(xmlPullParser, "MPD")) {
                        if (jM != -9223372036854775807L) {
                            th = null;
                            j10 = jM;
                        } else if (j12 != -9223372036854775807L) {
                            j10 = j12;
                            th = null;
                        } else {
                            if (!zEquals) {
                                throw C.c("Unable to determine duration of static manifest.", null);
                            }
                            th = null;
                            j10 = jM;
                        }
                        if (arrayList4.isEmpty()) {
                            throw C.c("No periods found.", th);
                        }
                        return g(jH, j10, jM2, zEquals, jM3, jM4, jM5, jH2, hVarC0, oVarW0, lVarQ0, uriF, arrayList4);
                    }
                    dVar = this;
                    jM3 = jM3;
                    jM4 = jM4;
                    jM5 = jM5;
                    jH2 = jH2;
                    hVarC0 = hVarC0;
                    oVarW0 = oVarW0;
                    jM2 = jM2;
                    zEquals = zEquals;
                    arrayList8 = arrayList3;
                    arrayList7 = arrayList4;
                }
            }
            arrayList3 = arrayList8;
            arrayList4 = arrayList2;
            arrayList9 = arrayList;
            if (O.d(xmlPullParser, "MPD")) {
                if (jM != -9223372036854775807L) {
                    th = null;
                    j10 = jM;
                } else if (j12 != -9223372036854775807L) {
                    j10 = j12;
                    th = null;
                } else {
                    if (!zEquals) {
                        throw C.c("Unable to determine duration of static manifest.", null);
                    }
                    th = null;
                    j10 = jM;
                }
                if (arrayList4.isEmpty()) {
                    return g(jH, j10, jM2, zEquals, jM3, jM4, jM5, jH2, hVarC0, oVarW0, lVarQ0, uriF, arrayList4);
                }
                throw C.c("No periods found.", th);
            }
            dVar = this;
            jM3 = jM3;
            jM4 = jM4;
            jM5 = jM5;
            jH2 = jH2;
            hVarC0 = hVarC0;
            oVarW0 = oVarW0;
            jM2 = jM2;
            zEquals = zEquals;
            arrayList8 = arrayList3;
            arrayList7 = arrayList4;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4411. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    protected android.util.Pair a0(org.xmlpull.v1.XmlPullParser r33, java.util.List r34, long r35, long r37, long r39, long r41, boolean r43) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p334z0.d.a0(org.xmlpull.v1.XmlPullParser, java.util.List, long, long, long, long, boolean):android.util.Pair");
    }

    protected String[] b0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(f.f17904a);
    }

    protected p334z0.a c(long j10, int i10, List list, List list2, List list3, List list4) {
        return new p334z0.a(j10, i10, list, list2, list3, list4);
    }

    protected h c0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strR0 = r0(xmlPullParser, "moreInformationURL", null);
        String strR1 = r0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (O.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (O.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                w(xmlPullParser);
            }
            String str = strNextText2;
            String str2 = strNextText;
            String str3 = strNextText3;
            if (O.d(xmlPullParser, "ProgramInformation")) {
                return new h(str2, str, str3, strR0, strR1);
            }
            strNextText = str2;
            strNextText2 = str;
            strNextText3 = str3;
        }
    }

    protected p044d1.a d(String str, String str2, long j10, long j11, byte[] bArr) {
        return new p044d1.a(str, str2, j11, j10, bArr);
    }

    protected i d0(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j11 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
            }
        } else {
            j10 = 0;
        }
        return i(attributeValue, j10, j11);
    }

    protected f e(String str, String str2, long j10, long[] jArr, p044d1.a[] aVarArr) {
        return new f(str, str2, j10, jArr, aVarArr);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0214 A[LOOP:0: B:3:0x006c->B:56:0x0214, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x01c7 A[EDGE_INSN: B:57:0x01c7->B:46:0x01c7 BREAK  A[LOOP:0: B:3:0x006c->B:56:0x0214], SYNTHETIC] */
    protected a e0(XmlPullParser xmlPullParser, List list, String str, String str2, int i10, int i11, float f10, int i12, int i13, String str3, List list2, List list3, List list4, List list5, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int iA;
        k kVarJ0;
        long j15;
        k kVarL0;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        int iU = U(xmlPullParser2, "bandwidth", -1);
        String strR0 = r0(xmlPullParser2, "mimeType", str);
        String strR1 = r0(xmlPullParser2, "codecs", str2);
        int iU2 = U(xmlPullParser2, "width", i10);
        int iU3 = U(xmlPullParser2, "height", i11);
        float fS = S(xmlPullParser2, f10);
        int iU4 = U(xmlPullParser2, "audioSamplingRate", i13);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(list4);
        ArrayList arrayList10 = new ArrayList(list5);
        int i14 = i12;
        long j16 = j13;
        String str4 = null;
        boolean z11 = false;
        k kVar2 = kVar;
        long jB = j12;
        ArrayList arrayList11 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            if (O.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB = B(xmlPullParser2, jB);
                    z11 = true;
                }
                arrayList11.addAll(C(xmlPullParser2, list, z10));
                xmlPullParser2 = xmlPullParser2;
                arrayList6 = arrayList11;
                j16 = j16;
                iU = iU;
                iA = i14;
                str4 = str4;
                z11 = z11;
                arrayList = arrayList8;
                kVarJ0 = kVar2;
                j15 = jB;
            } else {
                arrayList = arrayList8;
                if (O.f(xmlPullParser2, "AudioChannelConfiguration")) {
                    kVarJ0 = kVar2;
                    iA = A(xmlPullParser);
                } else {
                    if (O.f(xmlPullParser2, "SegmentBase")) {
                        iA = i14;
                        kVarJ0 = j0(xmlPullParser2, (k.e) kVar2);
                    } else {
                        if (O.f(xmlPullParser2, "SegmentList")) {
                            long jB2 = B(xmlPullParser2, j16);
                            arrayList4 = arrayList11;
                            arrayList2 = arrayList10;
                            iU = iU;
                            arrayList = arrayList;
                            kVarL0 = k0(xmlPullParser2, (k.b) kVar2, j10, j11, jB, jB2, j14);
                            arrayList3 = arrayList9;
                            j16 = jB2;
                        } else {
                            ArrayList arrayList12 = arrayList11;
                            arrayList2 = arrayList10;
                            iU = iU;
                            arrayList = arrayList;
                            ArrayList arrayList13 = arrayList9;
                            if (O.f(xmlPullParser2, "SegmentTemplate")) {
                                long jB3 = B(xmlPullParser2, j16);
                                long j17 = jB;
                                kVarL0 = l0(xmlPullParser2, (k.c) kVar2, list5, j10, j11, j17, jB3, j14);
                                jB = j17;
                                arrayList3 = arrayList13;
                                j16 = jB3;
                                arrayList4 = arrayList12;
                            } else {
                                xmlPullParser2 = xmlPullParser2;
                                arrayList7 = arrayList7;
                                if (O.f(xmlPullParser2, "ContentProtection")) {
                                    Pair pairF = F(xmlPullParser);
                                    Object obj = pairF.first;
                                    if (obj != null) {
                                        str4 = (String) obj;
                                    }
                                    Object obj2 = pairF.second;
                                    if (obj2 != null) {
                                        arrayList7.add((C2208o.b) obj2);
                                    }
                                    arrayList3 = arrayList13;
                                } else if (O.f(xmlPullParser2, "InbandEventStream")) {
                                    arrayList.add(I(xmlPullParser2, "InbandEventStream"));
                                    arrayList3 = arrayList13;
                                } else {
                                    if (O.f(xmlPullParser2, "EssentialProperty")) {
                                        arrayList3 = arrayList13;
                                        arrayList3.add(I(xmlPullParser2, "EssentialProperty"));
                                    } else {
                                        arrayList3 = arrayList13;
                                        if (O.f(xmlPullParser2, "SupplementalProperty")) {
                                            arrayList10 = arrayList2;
                                            arrayList10.add(I(xmlPullParser2, "SupplementalProperty"));
                                        } else {
                                            arrayList10 = arrayList2;
                                            w(xmlPullParser2);
                                        }
                                    }
                                    j16 = j16;
                                    iA = i14;
                                    str4 = str4;
                                    z11 = z11;
                                    kVarJ0 = kVar2;
                                    j15 = jB;
                                    arrayList5 = arrayList12;
                                }
                                arrayList10 = arrayList2;
                                j16 = j16;
                                iA = i14;
                                str4 = str4;
                                z11 = z11;
                                kVarJ0 = kVar2;
                                j15 = jB;
                                arrayList5 = arrayList12;
                            }
                        }
                        iA = i14;
                        str4 = str4;
                        z11 = z11;
                        kVarJ0 = kVarL0;
                        j15 = jB;
                        arrayList10 = arrayList2;
                        arrayList5 = arrayList4;
                    }
                    if (O.d(xmlPullParser2, "Representation")) {
                        break;
                    }
                    ArrayList arrayList14 = arrayList10;
                    arrayList9 = arrayList3;
                    arrayList7 = arrayList7;
                    arrayList8 = arrayList;
                    kVar2 = kVarJ0;
                    jB = j15;
                    iU = iU;
                    j16 = j16;
                    z11 = z11;
                    str4 = str4;
                    arrayList10 = arrayList14;
                    i14 = iA;
                    arrayList11 = arrayList5;
                    xmlPullParser2 = xmlPullParser;
                }
                j15 = jB;
                arrayList6 = arrayList11;
            }
            arrayList7 = arrayList7;
            arrayList3 = arrayList9;
            arrayList5 = arrayList6;
            if (O.d(xmlPullParser2, "Representation")) {
                break;
                break;
            }
            ArrayList arrayList15 = arrayList10;
            arrayList9 = arrayList3;
            arrayList7 = arrayList7;
            arrayList8 = arrayList;
            kVar2 = kVarJ0;
            jB = j15;
            iU = iU;
            j16 = j16;
            z11 = z11;
            str4 = str4;
            arrayList10 = arrayList15;
            i14 = iA;
            arrayList11 = arrayList5;
            xmlPullParser2 = xmlPullParser;
        }
        ArrayList arrayList16 = arrayList7;
        List list6 = arrayList10;
        C2212t c2212tF = f(attributeValue, strR0, iU2, iU3, fS, iA, iU4, iU, str3, list2, list3, strR1, arrayList3, list6);
        if (kVarJ0 == null) {
            kVarJ0 = new k.e();
        }
        boolean zIsEmpty = arrayList5.isEmpty();
        List list7 = arrayList5;
        if (zIsEmpty) {
            list7 = list;
        }
        return new a(c2212tF, list7, kVarJ0, str4, arrayList16, arrayList, arrayList3, list6, -1L);
    }

    protected C2212t f(String str, String str2, int i10, int i11, float f10, int i12, int i13, int i14, String str3, List list, List list2, String str4, List list3, List list4) {
        String str5 = str4;
        String strU = u(str2, str5);
        if ("audio/eac3".equals(strU)) {
            strU = N(list4);
            if ("audio/eac3-joc".equals(strU)) {
                str5 = "ec+3";
            }
        }
        int iP0 = p0(list);
        int iI0 = i0(list) | f0(list2) | h0(list3) | h0(list4);
        Pair pairT0 = t0(list3);
        C2212t.b bVarE0 = new C2212t.b().a0(str).Q(str2).o0(strU).O(str5).j0(i14).q0(iP0).m0(iI0).e0(str3);
        int iE = -1;
        C2212t.b bVarU0 = bVarE0.t0(pairT0 != null ? ((Integer) pairT0.first).intValue() : -1).u0(pairT0 != null ? ((Integer) pairT0.second).intValue() : -1);
        if (B.s(strU)) {
            bVarU0.v0(i10).Y(i11).X(f10);
        } else if (B.o(strU)) {
            bVarU0.N(i12).p0(i13);
        } else if (B.r(strU)) {
            if ("application/cea-608".equals(strU)) {
                iE = D(list2);
            } else if ("application/cea-708".equals(strU)) {
                iE = E(list2);
            }
            bVarU0.L(iE);
        } else if (B.p(strU)) {
            bVarU0.v0(i10).Y(i11);
        }
        return bVarU0.K();
    }

    protected int f0(List list) {
        int iU0;
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            e eVar = (e) list.get(i11);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f38996a)) {
                iU0 = g0(eVar.f38997b);
            } else {
                if (b.a("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.f38996a)) {
                    iU0 = u0(eVar.f38997b);
                }
            }
            i10 |= iU0;
        }
        return i10;
    }

    protected c g(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List list) {
        return new c(j10, j11, j12, z10, j13, j14, j15, j16, hVar, oVar, lVar, uri, list);
    }

    protected int g0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
                return CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
            case "description":
                return 512;
            case "enhanced-audio-intelligibility":
                return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return 256;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    protected g h(String str, long j10, List list, List list2, e eVar) {
        return new g(str, j10, list, list2, eVar);
    }

    protected int h0(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (b.a("http://dashif.org/guidelines/trickmode", ((e) list.get(i11)).f38996a)) {
                i10 = 16384;
            }
        }
        return i10;
    }

    protected i i(String str, long j10, long j11) {
        return new i(str, j10, j11);
    }

    protected int i0(List list) {
        int iG0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f38996a)) {
                iG0 |= g0(eVar.f38997b);
            }
        }
        return iG0;
    }

    protected j j(a aVar, String str, List list, String str2, ArrayList arrayList, ArrayList arrayList2) {
        C2212t.b bVarA = aVar.f38987a.a();
        if (str == null || !list.isEmpty()) {
            bVarA.d0(list);
        } else {
            bVarA.c0(str);
        }
        String str3 = aVar.f38990d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList arrayList3 = aVar.f38991e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            s(arrayList3);
            bVarA.U(new C2208o(str3, arrayList3));
        }
        ArrayList arrayList4 = aVar.f38992f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.f38993g, bVarA.K(), aVar.f38988b, aVar.f38989c, arrayList4, aVar.f38994h, aVar.f38995i, null);
    }

    protected k.e j0(XmlPullParser xmlPullParser, k.e eVar) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", eVar != null ? eVar.f39033b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f39034c : 0L);
        long j10 = eVar != null ? eVar.f39047d : 0L;
        long j11 = eVar != null ? eVar.f39048e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
        }
        long j12 = j11;
        i iVarT = eVar != null ? eVar.f39032a : null;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
            } else {
                w(xmlPullParser);
            }
            i iVar = iVarT;
            if (O.d(xmlPullParser, "SegmentBase")) {
                return n(iVar, jX, jX2, j10, j12);
            }
            iVarT = iVar;
        }
    }

    protected k.b k(i iVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
        return new k.b(iVar, j10, j11, j12, j13, list, j14, list2, N.U0(j15), N.U0(j16));
    }

    protected k.b k0(XmlPullParser xmlPullParser, k.b bVar, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long j15;
        long jX = X(xmlPullParser, "timescale", bVar != null ? bVar.f39033b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f39034c : 0L);
        long jX3 = X(xmlPullParser, "duration", bVar != null ? bVar.f39036e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", bVar != null ? bVar.f39035d : 1L);
        long jT = t(j12, j13);
        List arrayList = null;
        i iVarT = null;
        List listM0 = null;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
                j15 = jX;
            } else if (O.f(xmlPullParser, "SegmentTimeline")) {
                j15 = jX;
                listM0 = m0(xmlPullParser, j15, j11);
            } else {
                j15 = jX;
                if (O.f(xmlPullParser, "SegmentURL")) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(n0(xmlPullParser));
                } else {
                    w(xmlPullParser);
                }
            }
            if (O.d(xmlPullParser, "SegmentList")) {
                break;
            }
            jX = j15;
        }
        if (bVar != null) {
            if (iVarT == null) {
                iVarT = bVar.f39032a;
            }
            if (listM0 == null) {
                listM0 = bVar.f39037f;
            }
            if (arrayList == null) {
                arrayList = bVar.f39041j;
            }
        }
        return k(iVarT, j15, jX2, jX4, jX3, listM0, jT, arrayList, j14, j10);
    }

    protected k.c l(i iVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, n nVar, n nVar2, long j16, long j17) {
        return new k.c(iVar, j10, j11, j12, j13, j14, list, j15, nVar, nVar2, N.U0(j16), N.U0(j17));
    }

    protected k.c l0(XmlPullParser xmlPullParser, k.c cVar, List list, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long j15;
        d dVar = this;
        long jX = X(xmlPullParser, "timescale", cVar != null ? cVar.f39033b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f39034c : 0L);
        long jX3 = X(xmlPullParser, "duration", cVar != null ? cVar.f39036e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", cVar != null ? cVar.f39035d : 1L);
        long jW = W(list);
        long jT = t(j12, j13);
        n nVarV0 = dVar.v0(xmlPullParser, "media", cVar != null ? cVar.f39043k : null);
        n nVarV1 = dVar.v0(xmlPullParser, "initialization", cVar != null ? cVar.f39042j : null);
        i iVarT = null;
        List listM0 = null;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Initialization")) {
                iVarT = T(xmlPullParser);
                j15 = jX;
            } else if (O.f(xmlPullParser, "SegmentTimeline")) {
                j15 = jX;
                listM0 = dVar.m0(xmlPullParser, j15, j11);
            } else {
                j15 = jX;
                w(xmlPullParser);
            }
            if (O.d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
            dVar = this;
            jT = jT;
            jW = jW;
            jX4 = jX4;
            jX2 = jX2;
            jX = j15;
        }
        if (cVar != null) {
            if (iVarT == null) {
                iVarT = cVar.f39032a;
            }
            if (listM0 == null) {
                listM0 = cVar.f39037f;
            }
        }
        return l(iVarT, j15, jX2, jX4, jW, jX3, listM0, jT, nVarV1, nVarV0, j14, j10);
    }

    protected k.d m(long j10, long j11) {
        return new k.d(j10, j11);
    }

    protected List m0(XmlPullParser xmlPullParser, long j10, long j11) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jB = 0;
        long jX = -9223372036854775807L;
        boolean z10 = false;
        int iU = 0;
        do {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "S")) {
                long jX2 = X(xmlPullParser, "t", -9223372036854775807L);
                if (z10) {
                    ArrayList arrayList2 = arrayList;
                    jB = b(arrayList2, jB, jX, iU, jX2);
                    arrayList = arrayList2;
                }
                if (jX2 != -9223372036854775807L) {
                    jB = jX2;
                }
                jX = X(xmlPullParser, "d", -9223372036854775807L);
                iU = U(xmlPullParser, "r", 0);
                z10 = true;
            } else {
                w(xmlPullParser);
            }
        } while (!O.d(xmlPullParser, "SegmentTimeline"));
        if (z10) {
            b(arrayList, jB, jX, iU, N.h1(j11, j10, 1000L));
        }
        return arrayList;
    }

    protected k.e n(i iVar, long j10, long j11, long j12, long j13) {
        return new k.e(iVar, j10, j11, j12, j13);
    }

    protected i n0(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "media", "mediaRange");
    }

    protected o o(String str, String str2) {
        return new o(str, str2);
    }

    protected int o0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int p0(List list) {
        int iO0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (b.a("urn:mpeg:dash:role:2011", eVar.f38996a)) {
                iO0 |= o0(eVar.f38997b);
            }
        }
        return iO0;
    }

    protected l q0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jX = -9223372036854775807L;
        long jX2 = -9223372036854775807L;
        long jX3 = -9223372036854775807L;
        float fR = -3.4028235E38f;
        float fR2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (O.f(xmlPullParser, "Latency")) {
                jX = X(xmlPullParser, TouchesHelper.TARGET_KEY, -9223372036854775807L);
                jX2 = X(xmlPullParser, "min", -9223372036854775807L);
                jX3 = X(xmlPullParser, "max", -9223372036854775807L);
            } else if (O.f(xmlPullParser, "PlaybackRate")) {
                fR = R(xmlPullParser, "min", -3.4028235E38f);
                fR2 = R(xmlPullParser, "max", -3.4028235E38f);
            }
            long j10 = jX;
            long j11 = jX2;
            long j12 = jX3;
            float f10 = fR;
            float f11 = fR2;
            if (O.d(xmlPullParser, "ServiceDescription")) {
                return new l(j10, j11, j12, f10, f11);
            }
            jX = j10;
            jX2 = j11;
            jX3 = j12;
            fR = f10;
            fR2 = f11;
        }
    }

    protected Pair t0(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ((b.a("http://dashif.org/thumbnail_tile", eVar.f38996a) || b.a("http://dashif.org/guidelines/thumbnail_tile", eVar.f38996a)) && (str = eVar.f38997b) != null) {
                String[] strArrR1 = N.r1(str, "x");
                if (strArrR1.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrR1[0])), Integer.valueOf(Integer.parseInt(strArrR1[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    protected int u0(String str) {
        if (str == null) {
            return 0;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                if (str.equals("1")) {
                    b10 = 0;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b10 = 1;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    b10 = 2;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b10 = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b10 = 4;
                }
                break;
        }
        switch (b10) {
            case 0:
                return 512;
            case 1:
                return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    protected n v0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected o w0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // O0.n.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) throws C {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f38986a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return Y(xmlPullParserNewPullParser, uri);
            }
            throw C.c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e10) {
            throw C.c(null, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0396 A[LOOP:0: B:3:0x0093->B:74:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0346 A[EDGE_INSN: B:75:0x0346->B:68:0x0346 BREAK  A[LOOP:0: B:3:0x0093->B:74:0x0396], SYNTHETIC] */
    protected p334z0.a y(XmlPullParser xmlPullParser, List list, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        long j15;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int iP;
        long j16;
        int i10;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jX = X(xmlPullParser2, "id", -1L);
        int iG = G(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int iU = U(xmlPullParser2, "width", -1);
        int iU2 = U(xmlPullParser2, "height", -1);
        float fS = S(xmlPullParser2, -1.0f);
        int iU3 = U(xmlPullParser2, "audioSamplingRate", -1);
        String str2 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, Common.LABEL);
        List arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        List list2 = arrayList4;
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = arrayList6;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        long j17 = j12;
        String str3 = attributeValue;
        String str4 = attributeValue2;
        int i11 = iU;
        int i12 = iU2;
        float f10 = fS;
        String str5 = attributeValue3;
        int iP2 = iG;
        boolean z11 = false;
        int iA = -1;
        String str6 = null;
        k kVarK0 = kVar;
        ArrayList arrayList14 = arrayList12;
        long jB = j11;
        while (true) {
            xmlPullParser2.next();
            float f11 = f10;
            if (O.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB = B(xmlPullParser2, jB);
                    z11 = true;
                }
                long j18 = jB;
                arrayList13.addAll(C(xmlPullParser2, list, z10));
                arrayList13 = arrayList13;
                arrayList5 = arrayList5;
                arrayList11 = arrayList11;
                kVarK0 = kVarK0;
                arrayList10 = arrayList10;
                arrayList14 = arrayList14;
                f11 = f11;
                arrayList9 = arrayList9;
                iA = iA;
                iU3 = iU3;
                arrayList8 = arrayList8;
                list2 = list2;
                j15 = j18;
            } else {
                j15 = jB;
                if (O.f(xmlPullParser2, "ContentProtection")) {
                    Pair pairF = F(xmlPullParser);
                    Object obj = pairF.first;
                    if (obj != null) {
                        str6 = (String) obj;
                    }
                    Object obj2 = pairF.second;
                    if (obj2 != null) {
                        arrayList5.add((C2208o.b) obj2);
                    }
                } else {
                    if (O.f(xmlPullParser2, "ContentComponent")) {
                        String strQ = q(str5, xmlPullParser2.getAttributeValue(null, str2));
                        iP2 = p(iP2, G(xmlPullParser));
                        str5 = strQ;
                    } else {
                        if (O.f(xmlPullParser2, "Role")) {
                            arrayList8.add(I(xmlPullParser2, "Role"));
                        } else if (O.f(xmlPullParser2, "AudioChannelConfiguration")) {
                            arrayList13 = arrayList13;
                            arrayList5 = arrayList5;
                            arrayList11 = arrayList11;
                            list2 = list2;
                            arrayList10 = arrayList10;
                            arrayList14 = arrayList14;
                            f11 = f11;
                            iA = A(xmlPullParser);
                            arrayList9 = arrayList9;
                            iU3 = iU3;
                            arrayList2 = arrayList7;
                            kVarK0 = kVarK0;
                            j15 = j15;
                            str2 = str2;
                            arrayList8 = arrayList8;
                        } else if (O.f(xmlPullParser2, "Accessibility")) {
                            arrayList7.add(I(xmlPullParser2, "Accessibility"));
                        } else if (O.f(xmlPullParser2, "EssentialProperty")) {
                            arrayList9.add(I(xmlPullParser2, "EssentialProperty"));
                        } else if (O.f(xmlPullParser2, "SupplementalProperty")) {
                            arrayList11.add(I(xmlPullParser2, "SupplementalProperty"));
                        } else {
                            if (O.f(xmlPullParser2, "Representation")) {
                                arrayList13 = arrayList13;
                                List list3 = !arrayList13.isEmpty() ? arrayList13 : list;
                                XmlPullParser xmlPullParser3 = xmlPullParser2;
                                ArrayList arrayList15 = arrayList9;
                                int i13 = i12;
                                int i14 = iP2;
                                str2 = str2;
                                String str7 = str4;
                                String str8 = str5;
                                int i15 = i11;
                                a aVarE0 = e0(xmlPullParser3, list3, str3, str7, i15, i13, f11, iA, iU3, str8, arrayList8, arrayList7, arrayList15, arrayList11, kVarK0, j13, j10, j15, j17, j14, z10);
                                str3 = str3;
                                i11 = i15;
                                i12 = i13;
                                str = str8;
                                arrayList8 = arrayList8;
                                arrayList9 = arrayList15;
                                kVarK0 = kVarK0;
                                f11 = f11;
                                arrayList2 = arrayList7;
                                arrayList3 = arrayList11;
                                j15 = j15;
                                str4 = str7;
                                iA = iA;
                                iU3 = iU3;
                                iP = p(i14, B.k(aVarE0.f38987a.f31420n));
                                arrayList = arrayList14;
                                arrayList.add(aVarE0);
                                xmlPullParser2 = xmlPullParser3;
                            } else {
                                ArrayList arrayList16 = arrayList14;
                                iA = iA;
                                arrayList = arrayList16;
                                arrayList13 = arrayList13;
                                str = str5;
                                arrayList5 = arrayList5;
                                list2 = list2;
                                kVarK0 = kVarK0;
                                arrayList10 = arrayList10;
                                f11 = f11;
                                XmlPullParser xmlPullParser4 = xmlPullParser2;
                                arrayList9 = arrayList9;
                                arrayList8 = arrayList8;
                                arrayList2 = arrayList7;
                                arrayList3 = arrayList11;
                                j15 = j15;
                                iP = iP2;
                                iU3 = iU3;
                                str2 = str2;
                                j16 = j17;
                                if (O.f(xmlPullParser4, "SegmentBase")) {
                                    xmlPullParser2 = xmlPullParser4;
                                    kVarK0 = j0(xmlPullParser4, (k.e) kVarK0);
                                    j17 = j16;
                                } else if (O.f(xmlPullParser4, "SegmentList")) {
                                    long jB2 = B(xmlPullParser4, j16);
                                    arrayList14 = arrayList;
                                    xmlPullParser2 = xmlPullParser;
                                    kVarK0 = k0(xmlPullParser2, (k.b) kVarK0, j13, j10, j15, jB2, j14);
                                    arrayList11 = arrayList3;
                                    str5 = str;
                                    iP2 = iP;
                                    arrayList10 = arrayList10;
                                    j17 = jB2;
                                    list2 = list2;
                                } else {
                                    i10 = iP;
                                    xmlPullParser2 = xmlPullParser4;
                                    arrayList14 = arrayList;
                                    if (O.f(xmlPullParser2, "SegmentTemplate")) {
                                        long jB3 = B(xmlPullParser2, j16);
                                        arrayList11 = arrayList3;
                                        k kVarL0 = l0(xmlPullParser2, (k.c) kVarK0, arrayList11, j13, j10, j15, jB3, j14);
                                        j15 = j15;
                                        kVarK0 = kVarL0;
                                        str5 = str;
                                        iP2 = i10;
                                        list2 = list2;
                                        arrayList10 = arrayList10;
                                        j17 = jB3;
                                    } else {
                                        arrayList11 = arrayList3;
                                        if (O.f(xmlPullParser2, "InbandEventStream")) {
                                            arrayList10 = arrayList10;
                                            arrayList10.add(I(xmlPullParser2, "InbandEventStream"));
                                            list2 = list2;
                                        } else {
                                            arrayList10 = arrayList10;
                                            if (O.f(xmlPullParser2, "Label")) {
                                                list2 = list2;
                                                list2.add(V(xmlPullParser));
                                            } else {
                                                list2 = list2;
                                                if (O.e(xmlPullParser2)) {
                                                    z(xmlPullParser);
                                                }
                                            }
                                        }
                                        long j19 = j16;
                                        iP2 = i10;
                                        j17 = j19;
                                        str5 = str;
                                    }
                                }
                            }
                            arrayList14 = arrayList;
                            arrayList11 = arrayList3;
                            str5 = str;
                            list2 = list2;
                            arrayList10 = arrayList10;
                            iP2 = iP;
                        }
                        arrayList13 = arrayList13;
                        str = str5;
                        arrayList5 = arrayList5;
                        arrayList11 = arrayList11;
                        kVarK0 = kVarK0;
                        arrayList10 = arrayList10;
                        arrayList14 = arrayList14;
                        f11 = f11;
                        arrayList9 = arrayList9;
                        iA = iA;
                        iU3 = iU3;
                        arrayList8 = arrayList8;
                        list2 = list2;
                        j15 = j15;
                        str2 = str2;
                        arrayList2 = arrayList7;
                        long j20 = j17;
                        i10 = iP2;
                        j16 = j20;
                        long j110 = j16;
                        iP2 = i10;
                        j17 = j110;
                        str5 = str;
                    }
                    if (O.d(xmlPullParser2, "AdaptationSet")) {
                        break;
                    }
                    iU3 = iU3;
                    arrayList7 = arrayList2;
                    arrayList8 = arrayList8;
                    str2 = str2;
                    arrayList11 = arrayList11;
                    kVarK0 = kVarK0;
                    jB = j15;
                    list2 = list2;
                    f10 = f11;
                    arrayList9 = arrayList9;
                    iA = iA;
                    arrayList5 = arrayList5;
                    arrayList14 = arrayList14;
                    arrayList10 = arrayList10;
                    arrayList13 = arrayList13;
                }
            }
            arrayList2 = arrayList7;
            if (O.d(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            iU3 = iU3;
            arrayList7 = arrayList2;
            arrayList8 = arrayList8;
            str2 = str2;
            arrayList11 = arrayList11;
            kVarK0 = kVarK0;
            jB = j15;
            list2 = list2;
            f10 = f11;
            arrayList9 = arrayList9;
            iA = iA;
            arrayList5 = arrayList5;
            arrayList14 = arrayList14;
            arrayList10 = arrayList10;
            arrayList13 = arrayList13;
        }
        List arrayList17 = new ArrayList(arrayList14.size());
        int i16 = 0;
        while (i16 < arrayList14.size()) {
            ArrayList arrayList18 = arrayList10;
            List list4 = list2;
            String str9 = attributeValue4;
            arrayList17.add(j((a) arrayList14.get(i16), str9, list4, str6, arrayList5, arrayList18));
            i16++;
            attributeValue4 = str9;
            list2 = list4;
            arrayList10 = arrayList18;
        }
        return c(jX, iP2, arrayList17, arrayList2, arrayList9, arrayList11);
    }

    protected void z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        w(xmlPullParser);
    }
}
