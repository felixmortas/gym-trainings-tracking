package C0;

import O0.n;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.revenuecat.purchases.common.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.A;
import p152l0.AbstractC2202i;
import p152l0.B;
import p152l0.C;
import p152l0.C2208o;
import p152l0.C2212t;
import p166m1.o;
import p191o0.AbstractC2240a;
import p191o0.J;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class i implements n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f1081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f1082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f1057c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1058d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f1059e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f1060f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f1061g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f1062h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f1063i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f1064j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f1065k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f1066l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f1067m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f1068n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f1069o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f1070p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f1071q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f1072r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f1073s = c("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f1074t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f1075u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f1076v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f1077w = c("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pattern f1078x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f1079y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f1080z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f1029A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Pattern f1030B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Pattern f1031C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Pattern f1032D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Pattern f1033E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Pattern f1034F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Pattern f1035G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Pattern f1036H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Pattern f1037I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Pattern f1038J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Pattern f1039K = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final Pattern f1040L = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Pattern f1041M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Pattern f1042N = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final Pattern f1043O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final Pattern f1044P = Pattern.compile("NAME=\"(.+?)\"");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final Pattern f1045Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Pattern f1046R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Pattern f1047S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final Pattern f1048T = c("AUTOSELECT");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final Pattern f1049U = c("DEFAULT");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final Pattern f1050V = c("FORCED");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final Pattern f1051W = c("INDEPENDENT");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final Pattern f1052X = c("GAP");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Pattern f1053Y = c("PRECISE");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Pattern f1054Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Pattern f1055a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Pattern f1056b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public static final class a extends IOException {
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f1083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue f1084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1085c;

        public b(Queue queue, BufferedReader bufferedReader) {
            this.f1084b = queue;
            this.f1083a = bufferedReader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.f1085c != null) {
                return true;
            }
            if (!this.f1084b.isEmpty()) {
                this.f1085c = (String) AbstractC2240a.e((String) this.f1084b.poll());
                return true;
            }
            do {
                String line = this.f1083a.readLine();
                this.f1085c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f1085c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f1085c;
            this.f1085c = null;
            return str;
        }
    }

    public i() {
        this(g.f1005n, null);
    }

    private static long A(String str, Pattern pattern) {
        return new BigDecimal(z(str, pattern, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
    }

    private static String B(String str, Map map) {
        Matcher matcher = f1056b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int C(BufferedReader bufferedReader, boolean z10, int i10) throws IOException {
        while (i10 != -1 && Character.isWhitespace(i10) && (z10 || !N.O0(i10))) {
            i10 = bufferedReader.read();
        }
        return i10;
    }

    private static boolean b(BufferedReader bufferedReader) throws IOException {
        int i10 = bufferedReader.read();
        if (i10 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i10 = bufferedReader.read();
        }
        int iC = C(bufferedReader, true, i10);
        for (int i11 = 0; i11 < 7; i11++) {
            if (iC != "#EXTM3U".charAt(i11)) {
                return false;
            }
            iC = bufferedReader.read();
        }
        return N.O0(C(bufferedReader, false, iC));
    }

    private static Pattern c(String str) {
        return Pattern.compile(str + "=(NO" + com.amazon.a.a.o.b.f.f17906c + "YES)");
    }

    private static C2208o d(String str, C2208o.b[] bVarArr) {
        C2208o.b[] bVarArr2 = new C2208o.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            bVarArr2[i10] = bVarArr[i10].j(null);
        }
        return new C2208o(str, bVarArr2);
    }

    private static String e(long j10, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j10);
    }

    private static g.b f(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = (g.b) arrayList.get(i10);
            if (str.equals(bVar.f1023d)) {
                return bVar;
            }
        }
        return null;
    }

    private static g.b g(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = (g.b) arrayList.get(i10);
            if (str.equals(bVar.f1024e)) {
                return bVar;
            }
        }
        return null;
    }

    private static g.b h(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g.b bVar = (g.b) arrayList.get(i10);
            if (str.equals(bVar.f1022c)) {
                return bVar;
            }
        }
        return null;
    }

    private static double j(String str, Pattern pattern) {
        return Double.parseDouble(z(str, pattern, Collections.EMPTY_MAP));
    }

    private static C2208o.b k(String str, String str2, Map map) throws C {
        String strU = u(str, f1038J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strZ = z(str, f1039K, map);
            return new C2208o.b(AbstractC2202i.f31312d, "video/mp4", Base64.decode(strZ.substring(strZ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new C2208o.b(AbstractC2202i.f31312d, "hls", N.z0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strU)) {
            return null;
        }
        String strZ2 = z(str, f1039K, map);
        byte[] bArrDecode = Base64.decode(strZ2.substring(strZ2.indexOf(44)), 0);
        UUID uuid = AbstractC2202i.f31313e;
        return new C2208o.b(uuid, "video/mp4", o.a(uuid, bArrDecode));
    }

    private static String l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int m(String str, Pattern pattern) {
        return Integer.parseInt(z(str, pattern, Collections.EMPTY_MAP));
    }

    private static long n(String str, Pattern pattern) {
        return Long.parseLong(z(str, pattern, Collections.EMPTY_MAP));
    }

    /* JADX WARN: Code duplicated, block: B:113:0x031a A[PHI: r13
      0x031a: PHI (r13v7 java.lang.String) = (r13v5 java.lang.String), (r13v2 java.lang.String) binds: [B:117:0x0329, B:111:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:226:0x0608  */
    /* JADX WARN: Code duplicated, block: B:228:0x0615  */
    /* JADX WARN: Code duplicated, block: B:231:0x062b  */
    private static f o(g gVar, f fVar, b bVar, String str) throws C, a {
        f.d dVar;
        int i10;
        long j10;
        long j11;
        long j12;
        f.d dVar2;
        long j13;
        boolean z10;
        C2208o c2208o;
        C2208o c2208oD;
        f.d dVar3;
        gVar = gVar;
        f fVar2 = fVar;
        boolean z11 = gVar.f1028c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        f.C0021f c0021f = new f.C0021f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z12 = z11;
        long j14 = -9223372036854775807L;
        long j15 = -9223372036854775807L;
        long j16 = 0;
        long j17 = 0;
        long jU0 = 0;
        long j18 = 0;
        long jN = 0;
        long jA = 0;
        long j19 = 0;
        String str2 = "";
        String strU = str2;
        boolean zQ = false;
        String strL = null;
        C2208o c2208o2 = null;
        f.b bVar2 = null;
        int i11 = 0;
        C2208o c2208oD2 = null;
        String str3 = null;
        long j20 = -1;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int i12 = 0;
        f.d dVar4 = null;
        int i13 = 0;
        String strZ = null;
        long j21 = -1;
        boolean z16 = false;
        long jM = -9223372036854775807L;
        long j22 = 0;
        int iM = 1;
        while (bVar.a()) {
            String strB = bVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList4.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strZ2 = z(strB, f1071q, map);
                if ("VOD".equals(strZ2)) {
                    i11 = 1;
                } else if ("EVENT".equals(strZ2)) {
                    i11 = 2;
                }
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                z16 = true;
            } else {
                if (strB.startsWith("#EXT-X-START")) {
                    ArrayList arrayList5 = arrayList4;
                    c0021f = c0021f;
                    long j23 = (long) (j(strB, f1031C) * 1000000.0d);
                    zQ = q(strB, f1053Y, false);
                    arrayList4 = arrayList5;
                    j14 = j23;
                } else {
                    ArrayList arrayList6 = arrayList4;
                    c0021f = c0021f;
                    if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                        c0021f = y(strB);
                        arrayList4 = arrayList6;
                    } else if (strB.startsWith("#EXT-X-PART-INF")) {
                        j15 = (long) (j(strB, f1069o) * 1000000.0d);
                        arrayList4 = arrayList6;
                    } else if (strB.startsWith("#EXT-X-MAP")) {
                        String strZ3 = z(strB, f1039K, map);
                        boolean z17 = zQ;
                        String strV = v(strB, f1033E, map);
                        if (strV != null) {
                            String[] strArrR1 = N.r1(strV, "@");
                            j20 = Long.parseLong(strArrR1[0]);
                            if (strArrR1.length > 1) {
                                j16 = Long.parseLong(strArrR1[1]);
                            }
                        }
                        long j24 = j20;
                        long j25 = j24 == j21 ? 0L : j16;
                        if (strZ != null && str3 == null) {
                            throw C.c("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                        }
                        f.d dVar5 = new f.d(strZ3, j25, j24, strZ, str3);
                        String str4 = str3;
                        if (j24 != j21) {
                            j25 += j24;
                        }
                        str3 = str4;
                        arrayList4 = arrayList6;
                        dVar4 = dVar5;
                        j16 = j25;
                        j20 = j21;
                        c0021f = c0021f;
                        zQ = z17;
                    } else {
                        zQ = zQ;
                        arrayList4 = arrayList6;
                        str3 = str3;
                        strZ = strZ;
                        if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                            jM = 1000000 * ((long) m(strB, f1067m));
                        } else {
                            if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                jN = n(strB, f1078x);
                                strZ = strZ;
                                str3 = str3;
                                j22 = jN;
                            } else if (strB.startsWith("#EXT-X-VERSION")) {
                                iM = m(strB, f1070p);
                            } else {
                                if (strB.startsWith("#EXT-X-DEFINE")) {
                                    String strV2 = v(strB, f1055a0, map);
                                    if (strV2 != null) {
                                        String str5 = (String) gVar.f1014l.get(strV2);
                                        if (str5 != null) {
                                            map.put(strV2, str5);
                                        }
                                    } else {
                                        map.put(z(strB, f1044P, map), z(strB, f1054Z, map));
                                    }
                                } else if (strB.startsWith("#EXTINF")) {
                                    jA = A(strB, f1079y);
                                    strU = u(strB, f1080z, str2, map);
                                } else {
                                    String str6 = str2;
                                    if (strB.startsWith("#EXT-X-SKIP")) {
                                        int iM2 = m(strB, f1074t);
                                        AbstractC2240a.g(fVar2 != null && arrayList.isEmpty());
                                        str2 = str6;
                                        int i14 = (int) (j22 - ((f) N.i(fVar2)).f970k);
                                        int i15 = iM2 + i14;
                                        if (i14 < 0 || i15 > fVar2.f977r.size()) {
                                            throw new a();
                                        }
                                        strZ = strZ;
                                        str3 = str3;
                                        long j26 = j17;
                                        while (i14 < i15) {
                                            f.d dVarB = (f.d) fVar2.f977r.get(i14);
                                            int i16 = i14;
                                            if (j22 != fVar2.f970k) {
                                                dVarB = dVarB.b(j26, (fVar2.f969j - i12) + dVarB.f992d);
                                            }
                                            arrayList.add(dVarB);
                                            j18 = j26 + dVarB.f991c;
                                            long j27 = dVarB.f998j;
                                            if (j27 != j21) {
                                                j16 = dVarB.f997i + j27;
                                            }
                                            int i17 = dVarB.f992d;
                                            f.d dVar6 = dVarB.f990b;
                                            c2208o2 = dVarB.f994f;
                                            String str7 = dVarB.f995g;
                                            String str8 = dVarB.f996h;
                                            int i18 = i15;
                                            if (str8 == null || !str8.equals(Long.toHexString(jN))) {
                                                str3 = dVarB.f996h;
                                            }
                                            jN++;
                                            i13 = i17;
                                            dVar4 = dVar6;
                                            strZ = str7;
                                            j26 = j18;
                                            i14 = i16 + 1;
                                            i15 = i18;
                                        }
                                        gVar = gVar;
                                        j17 = j26;
                                    } else {
                                        str2 = str6;
                                        if (strB.startsWith("#EXT-X-KEY")) {
                                            String strZ4 = z(strB, f1036H, map);
                                            String strU2 = u(strB, f1037I, InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, map);
                                            if ("NONE".equals(strZ4)) {
                                                treeMap.clear();
                                                c2208o2 = null;
                                                str3 = null;
                                                strZ = null;
                                            } else {
                                                String strV3 = v(strB, f1040L, map);
                                                if (!InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY.equals(strU2)) {
                                                    if (strL == null) {
                                                        strL = l(strZ4);
                                                    }
                                                    C2208o.b bVarK = k(strB, strU2, map);
                                                    if (bVarK != null) {
                                                        treeMap.put(strU2, bVarK);
                                                        str3 = strV3;
                                                        c2208o2 = null;
                                                        strZ = null;
                                                    } else {
                                                        str3 = strV3;
                                                        strZ = null;
                                                    }
                                                } else if ("AES-128".equals(strZ4)) {
                                                    strZ = z(strB, f1039K, map);
                                                    str3 = strV3;
                                                } else {
                                                    str3 = strV3;
                                                    strZ = null;
                                                }
                                            }
                                            gVar = gVar;
                                        } else {
                                            if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                                String[] strArrR2 = N.r1(z(strB, f1032D, map), "@");
                                                j20 = Long.parseLong(strArrR2[0]);
                                                if (strArrR2.length > 1) {
                                                    j16 = Long.parseLong(strArrR2[1]);
                                                }
                                            } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                                i12 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                                gVar = gVar;
                                                strZ = strZ;
                                                str3 = str3;
                                                c0021f = c0021f;
                                                zQ = zQ;
                                                arrayList4 = arrayList4;
                                                z15 = true;
                                            } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                                i13++;
                                            } else if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jU0 == 0) {
                                                    jU0 = N.U0(N.b1(strB.substring(strB.indexOf(58) + 1))) - j17;
                                                }
                                            } else if (strB.equals("#EXT-X-GAP")) {
                                                gVar = gVar;
                                                strZ = strZ;
                                                str3 = str3;
                                                c0021f = c0021f;
                                                zQ = zQ;
                                                arrayList4 = arrayList4;
                                                z13 = true;
                                            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                gVar = gVar;
                                                strZ = strZ;
                                                str3 = str3;
                                                c0021f = c0021f;
                                                zQ = zQ;
                                                arrayList4 = arrayList4;
                                                z12 = true;
                                            } else if (strB.equals("#EXT-X-ENDLIST")) {
                                                gVar = gVar;
                                                strZ = strZ;
                                                str3 = str3;
                                                c0021f = c0021f;
                                                zQ = zQ;
                                                arrayList4 = arrayList4;
                                                z14 = true;
                                            } else {
                                                if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                    treeMap = treeMap;
                                                    arrayList3.add(new f.c(Uri.parse(J.e(str, z(strB, f1039K, map))), t(strB, f1029A, j21), s(strB, f1030B, -1)));
                                                } else {
                                                    treeMap = treeMap;
                                                    if (!strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                        j10 = jN;
                                                        if (strB.startsWith("#EXT-X-PART")) {
                                                            String strE = e(j10, strZ, str3);
                                                            String strZ5 = z(strB, f1039K, map);
                                                            long j28 = (long) (j(strB, f1068n) * 1000000.0d);
                                                            boolean zQ2 = q(strB, f1051W, false) | (z12 && arrayList2.isEmpty());
                                                            boolean zQ3 = q(strB, f1052X, false);
                                                            String strV4 = v(strB, f1033E, map);
                                                            if (strV4 != null) {
                                                                String[] strArrR3 = N.r1(strV4, "@");
                                                                long j29 = Long.parseLong(strArrR3[0]);
                                                                if (strArrR3.length > 1) {
                                                                    j19 = Long.parseLong(strArrR3[1]);
                                                                }
                                                                j11 = j29;
                                                            } else {
                                                                j11 = -1;
                                                            }
                                                            long j30 = j11 == -1 ? 0L : j19;
                                                            if (c2208o2 == null && !treeMap.isEmpty()) {
                                                                C2208o.b[] bVarArr = (C2208o.b[]) treeMap.values().toArray(new C2208o.b[0]);
                                                                c2208o2 = new C2208o(strL, bVarArr);
                                                                if (c2208oD2 == null) {
                                                                    c2208oD2 = d(strL, bVarArr);
                                                                }
                                                            }
                                                            C2208o c2208o3 = c2208o2;
                                                            f.d dVar7 = dVar4;
                                                            int i19 = i13;
                                                            arrayList2.add(new f.b(strZ5, dVar4, j28, i13, j18, c2208o3, strZ, strE, j30, j11, zQ3, zQ2, false));
                                                            j18 += j28;
                                                            if (j11 != -1) {
                                                                j30 += j11;
                                                            }
                                                            j19 = j30;
                                                            dVar4 = dVar7;
                                                            strZ = strZ;
                                                            jN = j10;
                                                            i13 = i19;
                                                            c2208o2 = c2208o3;
                                                        } else {
                                                            dVar = dVar4;
                                                            i10 = i13;
                                                            if (strB.startsWith("#")) {
                                                                strZ = strZ;
                                                                gVar = gVar;
                                                                dVar4 = dVar;
                                                                str3 = str3;
                                                                jN = j10;
                                                                strU = strU;
                                                                jA = jA;
                                                                j17 = j17;
                                                                j16 = j16;
                                                                c0021f = c0021f;
                                                                zQ = zQ;
                                                                arrayList4 = arrayList4;
                                                                treeMap = treeMap;
                                                                j21 = -1;
                                                                fVar2 = fVar;
                                                                i13 = i10;
                                                            } else {
                                                                long j31 = j17;
                                                                String strE2 = e(j10, strZ, str3);
                                                                jN = j10 + 1;
                                                                String strB2 = B(strB, map);
                                                                f.d dVar8 = (f.d) map2.get(strB2);
                                                                if (j20 == -1) {
                                                                    dVar2 = dVar8;
                                                                    j13 = 0;
                                                                } else {
                                                                    if (z16 && dVar == null && dVar8 == null) {
                                                                        j12 = j16;
                                                                        dVar8 = new f.d(strB2, 0L, j12, null, null);
                                                                        map2.put(strB2, dVar8);
                                                                    } else {
                                                                        j12 = j16;
                                                                    }
                                                                    dVar2 = dVar8;
                                                                    j13 = j12;
                                                                }
                                                                if (c2208o2 != null || treeMap.isEmpty()) {
                                                                    z10 = false;
                                                                } else {
                                                                    z10 = false;
                                                                    C2208o.b[] bVarArr2 = (C2208o.b[]) treeMap.values().toArray(new C2208o.b[0]);
                                                                    c2208o2 = new C2208o(strL, bVarArr2);
                                                                    if (c2208oD2 == null) {
                                                                        c2208oD = d(strL, bVarArr2);
                                                                        c2208o = c2208o2;
                                                                    }
                                                                    if (dVar != null) {
                                                                        dVar3 = dVar;
                                                                    } else {
                                                                        dVar3 = dVar2;
                                                                    }
                                                                    long j32 = jA;
                                                                    strZ = strZ;
                                                                    arrayList.add(new f.d(strB2, dVar3, strU, j32, i10, j31, c2208o, strZ, strE2, j13, j20, z13, arrayList2));
                                                                    j18 = j31 + j32;
                                                                    arrayList2 = new ArrayList();
                                                                    if (j20 != -1) {
                                                                        j13 += j20;
                                                                    }
                                                                    j16 = j13;
                                                                    dVar4 = dVar;
                                                                    c2208oD2 = c2208oD;
                                                                    z13 = z10;
                                                                    strU = str2;
                                                                    i13 = i10;
                                                                    c2208o2 = c2208o;
                                                                    jA = 0;
                                                                    j17 = j18;
                                                                    j20 = -1;
                                                                }
                                                                c2208o = c2208o2;
                                                                c2208oD = c2208oD2;
                                                                if (dVar != null) {
                                                                    dVar3 = dVar;
                                                                } else {
                                                                    dVar3 = dVar2;
                                                                }
                                                                long j33 = jA;
                                                                strZ = strZ;
                                                                arrayList.add(new f.d(strB2, dVar3, strU, j33, i10, j31, c2208o, strZ, strE2, j13, j20, z13, arrayList2));
                                                                j18 = j31 + j33;
                                                                arrayList2 = new ArrayList();
                                                                if (j20 != -1) {
                                                                    j13 += j20;
                                                                }
                                                                j16 = j13;
                                                                dVar4 = dVar;
                                                                c2208oD2 = c2208oD;
                                                                z13 = z10;
                                                                strU = str2;
                                                                i13 = i10;
                                                                c2208o2 = c2208o;
                                                                jA = 0;
                                                                j17 = j18;
                                                                j20 = -1;
                                                            }
                                                        }
                                                        j21 = -1;
                                                        fVar2 = fVar;
                                                    } else if (bVar2 == null && "PART".equals(z(strB, f1042N, map))) {
                                                        String strZ6 = z(strB, f1039K, map);
                                                        long jT = t(strB, f1034F, -1L);
                                                        long jT2 = t(strB, f1035G, -1L);
                                                        long j34 = jN;
                                                        String strE3 = e(j34, strZ, str3);
                                                        if (c2208o2 == null && !treeMap.isEmpty()) {
                                                            C2208o.b[] bVarArr3 = (C2208o.b[]) treeMap.values().toArray(new C2208o.b[0]);
                                                            c2208o2 = new C2208o(strL, bVarArr3);
                                                            if (c2208oD2 == null) {
                                                                c2208oD2 = d(strL, bVarArr3);
                                                            }
                                                        }
                                                        C2208o c2208o4 = c2208o2;
                                                        if (jT == -1 || jT2 != -1) {
                                                            bVar2 = new f.b(strZ6, dVar4, 0L, i13, j18, c2208o4, strZ, strE3, jT != -1 ? jT : 0L, jT2, false, false, true);
                                                        }
                                                        gVar = gVar;
                                                        fVar2 = fVar;
                                                        strZ = strZ;
                                                        str3 = str3;
                                                        jN = j34;
                                                        c2208o2 = c2208o4;
                                                        c0021f = c0021f;
                                                        zQ = zQ;
                                                        arrayList4 = arrayList4;
                                                        treeMap = treeMap;
                                                        j21 = -1;
                                                    }
                                                }
                                                dVar = dVar4;
                                                i10 = i13;
                                                j10 = jN;
                                                gVar = gVar;
                                                dVar4 = dVar;
                                                str3 = str3;
                                                jN = j10;
                                                strU = strU;
                                                jA = jA;
                                                j17 = j17;
                                                j16 = j16;
                                                c0021f = c0021f;
                                                zQ = zQ;
                                                arrayList4 = arrayList4;
                                                treeMap = treeMap;
                                                j21 = -1;
                                                fVar2 = fVar;
                                                i13 = i10;
                                            }
                                            gVar = gVar;
                                        }
                                    }
                                }
                                treeMap = treeMap;
                                dVar = dVar4;
                                i10 = i13;
                                j10 = jN;
                                gVar = gVar;
                                dVar4 = dVar;
                                str3 = str3;
                                jN = j10;
                                strU = strU;
                                jA = jA;
                                j17 = j17;
                                j16 = j16;
                                c0021f = c0021f;
                                zQ = zQ;
                                arrayList4 = arrayList4;
                                treeMap = treeMap;
                                j21 = -1;
                                fVar2 = fVar;
                                i13 = i10;
                            }
                            c0021f = c0021f;
                            zQ = zQ;
                            arrayList4 = arrayList4;
                        }
                        strZ = strZ;
                        str3 = str3;
                        c0021f = c0021f;
                        zQ = zQ;
                        arrayList4 = arrayList4;
                    }
                }
                c0021f = c0021f;
            }
        }
        boolean z18 = zQ;
        ArrayList arrayList7 = arrayList4;
        f.C0021f c0021f2 = c0021f;
        HashMap map3 = new HashMap();
        for (int i20 = 0; i20 < arrayList3.size(); i20++) {
            f.c cVar = (f.c) arrayList3.get(i20);
            long size = cVar.f985b;
            if (size == -1) {
                size = (j22 + ((long) arrayList.size())) - (arrayList2.isEmpty() ? 1L : 0L);
            }
            int size2 = cVar.f986c;
            if (size2 == -1 && j15 != -9223372036854775807L) {
                size2 = (arrayList2.isEmpty() ? ((f.d) com.google.common.collect.C.d(arrayList)).f988m : arrayList2).size() - 1;
            }
            Uri uri = cVar.f984a;
            map3.put(uri, new f.c(uri, size, size2));
        }
        if (bVar2 != null) {
            arrayList2.add(bVar2);
        }
        return new f(i11, str, arrayList7, j14, z18, jU0, z15, i12, j22, iM, jM, j15, z12, z14, jU0 != 0, c2208oD2, arrayList, arrayList2, c0021f2, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x015e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0164  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ed  */
    /* JADX WARN: Multi-variable type inference failed */
    private static g p(b bVar, String str) throws C {
        ArrayList arrayList;
        String strG;
        int i10;
        String str2;
        String strG2;
        int i11;
        ArrayList arrayList2;
        int i12;
        int i13;
        String strV;
        float f10;
        Uri uriF;
        Uri uri;
        ArrayList arrayList3;
        String str3 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z10 = false;
        boolean zContains = false;
        while (bVar.a()) {
            String strB = bVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList11.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map2.put(z(strB, f1044P, map2), z(strB, f1054Z, map2));
            } else {
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList2 = arrayList11;
                    z10 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    C2208o.b bVarK = k(strB, u(strB, f1037I, InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, map2), map2);
                    if (bVarK != null) {
                        arrayList10.add(new C2208o(l(z(strB, f1036H, map2)), bVarK));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strB.contains("CLOSED-CAPTIONS=NONE");
                    int i14 = zStartsWith ? 16384 : 0;
                    int iM = m(strB, f1062h);
                    boolean z11 = z10;
                    int iS = s(strB, f1057c, -1);
                    String strV2 = v(strB, f1064j, map2);
                    String strV3 = v(strB, f1065k, map2);
                    if (strV3 != null) {
                        arrayList2 = arrayList11;
                        String[] strArrR1 = N.r1(strV3, "x");
                        i13 = Integer.parseInt(strArrR1[0]);
                        i12 = Integer.parseInt(strArrR1[1]);
                        if (i13 <= 0 || i12 <= 0) {
                        }
                        strV = v(strB, f1066l, map2);
                        if (strV != null) {
                            f10 = Float.parseFloat(strV);
                        } else {
                            f10 = -1.0f;
                        }
                        String strV4 = v(strB, f1058d, map2);
                        String strV5 = v(strB, f1059e, map2);
                        String strV6 = v(strB, f1060f, map2);
                        String strV7 = v(strB, f1061g, map2);
                        if (zStartsWith) {
                            uriF = J.f(str3, z(strB, f1039K, map2));
                        } else {
                            if (bVar.a()) {
                                throw C.c("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriF = J.f(str3, B(bVar.b(), map2));
                        }
                        uri = uriF;
                        arrayList4.add(new g.b(uri, new C2212t.b().Z(arrayList4.size()).Q("application/x-mpegURL").O(strV2).M(iS).j0(iM).v0(i13).Y(i12).X(f10).m0(i14).K(), strV4, strV5, strV6, strV7));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new B0.h.b(iS, iM, strV4, strV5, strV6, strV7));
                        z10 = z11;
                    } else {
                        arrayList2 = arrayList11;
                    }
                    i12 = -1;
                    i13 = -1;
                    strV = v(strB, f1066l, map2);
                    if (strV != null) {
                        f10 = Float.parseFloat(strV);
                    } else {
                        f10 = -1.0f;
                    }
                    String strV8 = v(strB, f1058d, map2);
                    String strV9 = v(strB, f1059e, map2);
                    String strV10 = v(strB, f1060f, map2);
                    String strV11 = v(strB, f1061g, map2);
                    if (zStartsWith) {
                        uriF = J.f(str3, z(strB, f1039K, map2));
                    } else {
                        if (bVar.a()) {
                            throw C.c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriF = J.f(str3, B(bVar.b(), map2));
                    }
                    uri = uriF;
                    arrayList4.add(new g.b(uri, new C2212t.b().Z(arrayList4.size()).Q("application/x-mpegURL").O(strV2).M(iS).j0(iM).v0(i13).Y(i12).X(f10).m0(i14).K(), strV8, strV9, strV10, strV11));
                    arrayList3 = (ArrayList) map.get(uri);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(uri, arrayList3);
                    }
                    arrayList3.add(new B0.h.b(iS, iM, strV8, strV9, strV10, strV11));
                    z10 = z11;
                }
                arrayList10 = arrayList10;
                arrayList11 = arrayList2;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
            }
            arrayList2 = arrayList11;
            arrayList10 = arrayList10;
            arrayList11 = arrayList2;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
        }
        ArrayList arrayList12 = arrayList6;
        ArrayList arrayList13 = arrayList7;
        boolean z12 = z10;
        ArrayList arrayList14 = arrayList10;
        ArrayList arrayList15 = arrayList11;
        int i15 = 1;
        ArrayList arrayList16 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i16 = 0;
        while (i16 < arrayList4.size()) {
            g.b bVar2 = (g.b) arrayList4.get(i16);
            if (hashSet.add(bVar2.f1020a)) {
                AbstractC2240a.g(bVar2.f1021b.f31417k == null ? i15 : 0);
                i11 = i15;
                A.b[] bVarArr = new A.b[i11];
                bVarArr[0] = new B0.h(null, null, (List) AbstractC2240a.e((ArrayList) map.get(bVar2.f1020a)));
                arrayList16.add(bVar2.a(bVar2.f1021b.a().h0(new A(bVarArr)).K()));
            } else {
                i11 = i15;
            }
            i16 += i11;
            i15 = i11;
        }
        ArrayList arrayList17 = null;
        C2212t c2212tK = null;
        int i17 = 0;
        while (i17 < arrayList9.size()) {
            String str4 = (String) arrayList9.get(i17);
            String strZ = z(str4, f1045Q, map2);
            String strZ2 = z(str4, f1044P, map2);
            C2212t.b bVarE0 = new C2212t.b().a0(strZ + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + strZ2).c0(strZ2).Q("application/x-mpegURL").q0(x(str4)).m0(w(str4, map2)).e0(v(str4, f1043O, map2));
            String strV12 = v(str4, f1039K, map2);
            Uri uriF2 = strV12 == null ? null : J.f(str3, strV12);
            ArrayList arrayList18 = arrayList17;
            A a10 = new A(new B0.h(strZ, strZ2, Collections.EMPTY_LIST));
            String strZ3 = z(str4, f1041M, map2);
            strZ3.getClass();
            switch (strZ3) {
                case "SUBTITLES":
                    arrayList = arrayList12;
                    g.b bVarG = g(arrayList4, strZ);
                    if (bVarG != null) {
                        String strU = N.U(bVarG.f1021b.f31416j, 3);
                        bVarE0.O(strU);
                        strG = B.g(strU);
                    } else {
                        strG = null;
                    }
                    if (strG == null) {
                        strG = "text/vtt";
                    }
                    bVarE0.o0(strG).h0(a10);
                    if (uriF2 != null) {
                        g.a aVar = new g.a(uriF2, bVarE0.K(), strZ, strZ2);
                        arrayList13 = arrayList13;
                        arrayList13.add(aVar);
                    } else {
                        arrayList13 = arrayList13;
                        q.h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                    }
                    arrayList17 = arrayList18;
                    break;
                case "CLOSED-CAPTIONS":
                    arrayList = arrayList12;
                    String strZ4 = z(str4, f1047S, map2);
                    if (strZ4.startsWith("CC")) {
                        i10 = Integer.parseInt(strZ4.substring(2));
                        str2 = "application/cea-608";
                    } else {
                        i10 = Integer.parseInt(strZ4.substring(7));
                        str2 = "application/cea-708";
                    }
                    ArrayList arrayList19 = arrayList18 == null ? new ArrayList() : arrayList18;
                    bVarE0.o0(str2).L(i10);
                    arrayList19.add(bVarE0.K());
                    arrayList17 = arrayList19;
                    arrayList13 = arrayList13;
                    break;
                case "AUDIO":
                    g.b bVarF = f(arrayList4, strZ);
                    if (bVarF != null) {
                        String strU2 = N.U(bVarF.f1021b.f31416j, 1);
                        bVarE0.O(strU2);
                        strG2 = B.g(strU2);
                    } else {
                        strG2 = null;
                    }
                    String strV13 = v(str4, f1063i, map2);
                    if (strV13 != null) {
                        bVarE0.N(Integer.parseInt(N.s1(strV13, "/")[0]));
                        if ("audio/eac3".equals(strG2) && strV13.endsWith("/JOC")) {
                            bVarE0.O("ec+3");
                            strG2 = "audio/eac3-joc";
                        }
                    }
                    bVarE0.o0(strG2);
                    if (uriF2 == null) {
                        arrayList = arrayList12;
                        if (bVarF != null) {
                            c2212tK = bVarE0.K();
                            arrayList13 = arrayList13;
                            arrayList17 = arrayList18;
                        }
                        break;
                    } else {
                        bVarE0.h0(a10);
                        arrayList = arrayList12;
                        arrayList.add(new g.a(uriF2, bVarE0.K(), strZ, strZ2));
                    }
                    arrayList17 = arrayList18;
                    break;
                case "VIDEO":
                    g.b bVarH = h(arrayList4, strZ);
                    if (bVarH != null) {
                        C2212t c2212t = bVarH.f1021b;
                        String strU3 = N.U(c2212t.f31416j, 2);
                        bVarE0.O(strU3).o0(B.g(strU3)).v0(c2212t.f31426t).Y(c2212t.f31427u).X(c2212t.f31428v);
                    }
                    if (uriF2 != null) {
                        bVarE0.h0(a10);
                        arrayList5.add(new g.a(uriF2, bVarE0.K(), strZ, strZ2));
                        break;
                    }
                default:
                    arrayList = arrayList12;
                    arrayList17 = arrayList18;
                    break;
            }
            i17++;
            arrayList12 = arrayList;
            arrayList13 = arrayList13;
            str3 = str;
        }
        return new g(str, arrayList15, arrayList16, arrayList5, arrayList12, arrayList13, arrayList8, c2212tK, zContains ? Collections.EMPTY_LIST : arrayList17, z12, map2, arrayList14);
    }

    private static boolean q(String str, Pattern pattern, boolean z10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z10;
    }

    private static double r(String str, Pattern pattern, double d10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) AbstractC2240a.e(matcher.group(1))) : d10;
    }

    private static int s(String str, Pattern pattern, int i10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) AbstractC2240a.e(matcher.group(1))) : i10;
    }

    private static long t(String str, Pattern pattern, long j10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) AbstractC2240a.e(matcher.group(1))) : j10;
    }

    private static String u(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) AbstractC2240a.e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : B(str2, map);
    }

    private static String v(String str, Pattern pattern, Map map) {
        return u(str, pattern, null, map);
    }

    private static int w(String str, Map map) {
        String strV = v(str, f1046R, map);
        if (TextUtils.isEmpty(strV)) {
            return 0;
        }
        String[] strArrR1 = N.r1(strV, com.amazon.a.a.o.b.f.f17904a);
        int i10 = N.s(strArrR1, "public.accessibility.describes-video") ? 512 : 0;
        if (N.s(strArrR1, "public.accessibility.transcribes-spoken-dialog")) {
            i10 |= 4096;
        }
        if (N.s(strArrR1, "public.accessibility.describes-music-and-sound")) {
            i10 |= 1024;
        }
        return N.s(strArrR1, "public.easy-to-read") ? i10 | 8192 : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int x(String str) {
        boolean zQ = q(str, f1049U, false);
        ?? r10 = zQ;
        if (q(str, f1050V, false)) {
            r10 = (zQ ? 1 : 0) | 2;
        }
        return q(str, f1048T, false) ? r10 | 4 : r10;
    }

    private static f.C0021f y(String str) {
        double dR = r(str, f1072r, -9.223372036854776E18d);
        long j10 = dR == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR * 1000000.0d);
        boolean zQ = q(str, f1073s, false);
        double dR2 = r(str, f1075u, -9.223372036854776E18d);
        long j11 = dR2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR2 * 1000000.0d);
        double dR3 = r(str, f1076v, -9.223372036854776E18d);
        return new f.C0021f(j10, zQ, j11, dR3 != -9.223372036854776E18d ? (long) (dR3 * 1000000.0d) : -9223372036854775807L, q(str, f1077w, false));
    }

    private static String z(String str, Pattern pattern, Map map) throws C {
        String strV = v(str, pattern, map);
        if (strV != null) {
            return strV;
        }
        throw C.c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    @Override // O0.n.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public h a(Uri uri, InputStream inputStream) throws C {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw C.c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    N.m(bufferedReader);
                    throw C.c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        g gVarP = p(new b(arrayDeque, bufferedReader), uri.toString());
                        N.m(bufferedReader);
                        return gVarP;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    f fVarO = o(this.f1081a, this.f1082b, new b(arrayDeque, bufferedReader), uri.toString());
                    N.m(bufferedReader);
                    return fVarO;
                }
            }
        } catch (Throwable th) {
            N.m(bufferedReader);
            throw th;
        }
    }

    public i(g gVar, f fVar) {
        this.f1081a = gVar;
        this.f1082b = fVar;
    }
}
