package I0;

import O0.n;
import S0.AbstractC0869a;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p152l0.C;
import p152l0.C2208o;
import p152l0.C2212t;
import p166m1.o;
import p166m1.t;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2244e;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class b implements n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f3550a;

    /* JADX INFO: renamed from: I0.b$b, reason: collision with other inner class name */
    public static class C0077b extends C {
        public C0077b(String str) {
            super("Missing required field: " + str, null, true, 4);
        }
    }

    private static class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private UUID f3556f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f3557g;

        public c(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        private static t[] q(byte[] bArr) {
            return new t[]{new t(true, null, 8, r(bArr), 0, 0, null)};
        }

        private static byte[] r(byte[] bArr) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < bArr.length; i10 += 2) {
                sb2.append((char) bArr[i10]);
            }
            String string = sb2.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            t(bArrDecode, 0, 3);
            t(bArrDecode, 1, 2);
            t(bArrDecode, 4, 5);
            t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        private static String s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        private static void t(byte[] bArr, int i10, int i11) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }

        @Override // I0.b.a
        public Object b() {
            UUID uuid = this.f3556f;
            return new I0.a.C0076a(uuid, o.a(uuid, this.f3557g), q(this.f3557g));
        }

        @Override // I0.b.a
        public boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // I0.b.a
        public void h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3555e = false;
            }
        }

        @Override // I0.b.a
        public void n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3555e = true;
                this.f3556f = UUID.fromString(s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // I0.b.a
        public void o(XmlPullParser xmlPullParser) {
            if (this.f3555e) {
                this.f3557g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    private static class d extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C2212t f3558e;

        public d(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        private static List q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrS = N.S(str);
                byte[][] bArrI = AbstractC2244e.i(bArrS);
                if (bArrI == null) {
                    arrayList.add(bArrS);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArrI);
            }
            return arrayList;
        }

        private static String r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // I0.b.a
        public Object b() {
            return this.f3558e;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
        @Override // I0.b.a
        public void n(XmlPullParser xmlPullParser) throws C {
            int i10;
            C2212t.b bVar = new C2212t.b();
            String strR = r(m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) c("Type")).intValue();
            if (iIntValue == 2) {
                bVar.Q("video/mp4").v0(k(xmlPullParser, "MaxWidth")).Y(k(xmlPullParser, "MaxHeight")).b0(q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strR == null) {
                    strR = "audio/mp4a-latm";
                }
                int iK = k(xmlPullParser, "Channels");
                int iK2 = k(xmlPullParser, "SamplingRate");
                List listQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listQ.isEmpty() && "audio/mp4a-latm".equals(strR)) {
                    listQ = Collections.singletonList(AbstractC0869a.a(iK2, iK));
                }
                bVar.Q("audio/mp4").N(iK).p0(iK2).b0(listQ);
            } else if (iIntValue == 3) {
                String str = (String) c("Subtype");
                if (str == null) {
                    i10 = 0;
                } else if (str.equals("CAPT")) {
                    i10 = 64;
                } else if (str.equals("DESC")) {
                    i10 = 1024;
                } else {
                    i10 = 0;
                }
                bVar.Q("application/mp4").m0(i10);
            } else {
                bVar.Q("application/mp4");
            }
            this.f3558e = bVar.a0(xmlPullParser.getAttributeValue(null, "Index")).c0((String) c("Name")).o0(strR).M(k(xmlPullParser, "Bitrate")).e0((String) c("Language")).K();
        }
    }

    private static class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f3559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f3562h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f3563i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f3564j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f3565k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f3566l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private I0.a.C0076a f3567m;

        public e(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
            this.f3565k = -1;
            this.f3567m = null;
            this.f3559e = new LinkedList();
        }

        @Override // I0.b.a
        public void a(Object obj) {
            if (obj instanceof I0.a.b) {
                this.f3559e.add((I0.a.b) obj);
            } else if (obj instanceof I0.a.C0076a) {
                AbstractC2240a.g(this.f3567m == null);
                this.f3567m = (I0.a.C0076a) obj;
            }
        }

        @Override // I0.b.a
        public Object b() {
            int size = this.f3559e.size();
            I0.a.b[] bVarArr = new I0.a.b[size];
            this.f3559e.toArray(bVarArr);
            if (this.f3567m != null) {
                I0.a.C0076a c0076a = this.f3567m;
                C2208o c2208o = new C2208o(new C2208o.b(c0076a.f3531a, "video/mp4", c0076a.f3532b));
                for (int i10 = 0; i10 < size; i10++) {
                    I0.a.b bVar = bVarArr[i10];
                    int i11 = bVar.f3534a;
                    if (i11 == 2 || i11 == 1) {
                        C2212t[] c2212tArr = bVar.f3543j;
                        for (int i12 = 0; i12 < c2212tArr.length; i12++) {
                            c2212tArr[i12] = c2212tArr[i12].a().U(c2208o).K();
                        }
                    }
                }
            }
            return new I0.a(this.f3560f, this.f3561g, this.f3562h, this.f3563i, this.f3564j, this.f3565k, this.f3566l, this.f3567m, bVarArr);
        }

        @Override // I0.b.a
        public void n(XmlPullParser xmlPullParser) {
            this.f3560f = k(xmlPullParser, "MajorVersion");
            this.f3561g = k(xmlPullParser, "MinorVersion");
            this.f3562h = j(xmlPullParser, "TimeScale", 10000000L);
            this.f3563i = l(xmlPullParser, "Duration");
            this.f3564j = j(xmlPullParser, "DVRWindowLength", 0L);
            this.f3565k = i(xmlPullParser, "LookaheadCount", -1);
            this.f3566l = g(xmlPullParser, "IsLive", false);
            p("TimeScale", Long.valueOf(this.f3562h));
        }
    }

    private static class f extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f3568e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f3569f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3570g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f3571h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f3572i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f3573j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f3574k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f3575l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3576m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f3577n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f3578o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f3579p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ArrayList f3580q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f3581r;

        public f(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f3568e = str;
            this.f3569f = new LinkedList();
        }

        private void q(XmlPullParser xmlPullParser) throws C {
            int iS = s(xmlPullParser);
            this.f3570g = iS;
            p("Type", Integer.valueOf(iS));
            if (this.f3570g == 3) {
                this.f3571h = m(xmlPullParser, "Subtype");
            } else {
                this.f3571h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            p("Subtype", this.f3571h);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.f3573j = attributeValue;
            p("Name", attributeValue);
            this.f3574k = m(xmlPullParser, "Url");
            this.f3575l = i(xmlPullParser, "MaxWidth", -1);
            this.f3576m = i(xmlPullParser, "MaxHeight", -1);
            this.f3577n = i(xmlPullParser, "DisplayWidth", -1);
            this.f3578o = i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.f3579p = attributeValue2;
            p("Language", attributeValue2);
            long jI = i(xmlPullParser, "TimeScale", -1);
            this.f3572i = jI;
            if (jI == -1) {
                this.f3572i = ((Long) c("TimeScale")).longValue();
            }
            this.f3580q = new ArrayList();
        }

        private void r(XmlPullParser xmlPullParser) throws C {
            int size = this.f3580q.size();
            long j10 = j(xmlPullParser, "t", -9223372036854775807L);
            int i10 = 1;
            if (j10 == -9223372036854775807L) {
                if (size == 0) {
                    j10 = 0;
                } else {
                    if (this.f3581r == -1) {
                        throw C.c("Unable to infer start time", null);
                    }
                    j10 = this.f3581r + ((Long) this.f3580q.get(size - 1)).longValue();
                }
            }
            this.f3580q.add(Long.valueOf(j10));
            this.f3581r = j(xmlPullParser, "d", -9223372036854775807L);
            long j11 = j(xmlPullParser, "r", 1L);
            if (j11 > 1 && this.f3581r == -9223372036854775807L) {
                throw C.c("Repeated chunk with unspecified duration", null);
            }
            while (true) {
                long j12 = i10;
                if (j12 >= j11) {
                    return;
                }
                this.f3580q.add(Long.valueOf((this.f3581r * j12) + j10));
                i10++;
            }
        }

        private int s(XmlPullParser xmlPullParser) throws C {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0077b("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if (RRWebVideoEvent.EVENT_TAG.equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            throw C.c("Invalid key value[" + attributeValue + "]", null);
        }

        @Override // I0.b.a
        public void a(Object obj) {
            if (obj instanceof C2212t) {
                this.f3569f.add((C2212t) obj);
            }
        }

        @Override // I0.b.a
        public Object b() {
            C2212t[] c2212tArr = new C2212t[this.f3569f.size()];
            this.f3569f.toArray(c2212tArr);
            return new I0.a.b(this.f3568e, this.f3574k, this.f3570g, this.f3571h, this.f3572i, this.f3573j, this.f3575l, this.f3576m, this.f3577n, this.f3578o, this.f3579p, c2212tArr, this.f3580q, this.f3581r);
        }

        @Override // I0.b.a
        public boolean d(String str) {
            return "c".equals(str);
        }

        @Override // I0.b.a
        public void n(XmlPullParser xmlPullParser) throws C {
            if ("c".equals(xmlPullParser.getName())) {
                r(xmlPullParser);
            } else {
                q(xmlPullParser);
            }
        }
    }

    public b() {
        try {
            this.f3550a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    @Override // O0.n.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public I0.a a(Uri uri, InputStream inputStream) throws C {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f3550a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (I0.a) new e(null, uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e10) {
            throw C.c(null, e10);
        }
    }

    private static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f3553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f3554d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f3553c = aVar;
            this.f3551a = str;
            this.f3552b = str2;
        }

        private a e(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new d(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new c(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new f(aVar, str2);
            }
            return null;
        }

        protected abstract Object b();

        protected final Object c(String str) {
            for (int i10 = 0; i10 < this.f3554d.size(); i10++) {
                Pair pair = (Pair) this.f3554d.get(i10);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.f3553c;
            if (aVar == null) {
                return null;
            }
            return aVar.c(str);
        }

        protected boolean d(String str) {
            return false;
        }

        public final Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f3552b.equals(name)) {
                        n(xmlPullParser);
                        z10 = true;
                    } else if (z10) {
                        if (i10 > 0) {
                            i10++;
                        } else if (d(name)) {
                            n(xmlPullParser);
                        } else {
                            a aVarE = e(this, name, this.f3551a);
                            if (aVarE == null) {
                                i10 = 1;
                            } else {
                                a(aVarE.f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z10 && i10 == 0) {
                        o(xmlPullParser);
                    }
                } else if (!z10) {
                    continue;
                } else if (i10 > 0) {
                    i10--;
                } else {
                    String name2 = xmlPullParser.getName();
                    h(xmlPullParser);
                    if (!d(name2)) {
                        return b();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final boolean g(XmlPullParser xmlPullParser, String str, boolean z10) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z10;
        }

        protected final int i(XmlPullParser xmlPullParser, String str, int i10) throws C {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i10;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e10) {
                throw C.c(null, e10);
            }
        }

        protected final long j(XmlPullParser xmlPullParser, String str, long j10) throws C {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j10;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e10) {
                throw C.c(null, e10);
            }
        }

        protected final int k(XmlPullParser xmlPullParser, String str) throws C {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0077b(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e10) {
                throw C.c(null, e10);
            }
        }

        protected final long l(XmlPullParser xmlPullParser, String str) throws C {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0077b(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e10) {
                throw C.c(null, e10);
            }
        }

        protected final String m(XmlPullParser xmlPullParser, String str) throws C0077b {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C0077b(str);
        }

        protected abstract void n(XmlPullParser xmlPullParser);

        protected final void p(String str, Object obj) {
            this.f3554d.add(Pair.create(str, obj));
        }

        protected void a(Object obj) {
        }

        protected void h(XmlPullParser xmlPullParser) {
        }

        protected void o(XmlPullParser xmlPullParser) {
        }
    }
}
