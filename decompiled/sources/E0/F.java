package E0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.react.uimanager.Spacing;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.C2203j;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f1688a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f1689b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f1690c = -1;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1693c;

        public b(String str, boolean z10, boolean z11) {
            this.f1691a = str;
            this.f1692b = z10;
            this.f1693c = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f1691a, bVar.f1691a) && this.f1692b == bVar.f1692b && this.f1693c == bVar.f1693c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f1691a.hashCode() + 31) * 31) + (this.f1692b ? 1231 : 1237)) * 31) + (this.f1693c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private interface d {
        MediaCodecInfo a(int i10);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class e implements d {
        private e() {
        }

        @Override // E0.F.d
        public MediaCodecInfo a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // E0.F.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // E0.F.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // E0.F.d
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // E0.F.d
        public boolean e() {
            return false;
        }
    }

    private static final class f implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f1695b;

        public f(boolean z10, boolean z11) {
            this.f1694a = (z10 || z11) ? 1 : 0;
        }

        private void f() {
            if (this.f1695b == null) {
                this.f1695b = new MediaCodecList(this.f1694a).getCodecInfos();
            }
        }

        @Override // E0.F.d
        public MediaCodecInfo a(int i10) {
            f();
            return this.f1695b[i10];
        }

        @Override // E0.F.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // E0.F.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // E0.F.d
        public int d() {
            f();
            return this.f1695b.length;
        }

        @Override // E0.F.d
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface g {
        int a(Object obj);
    }

    private static Pair A(String str, String[] strArr) {
        if (strArr.length < 3) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iP = P(i10);
            if (iP == -1) {
                p191o0.q.h("MediaCodecUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iO = O(i11);
            if (iO != -1) {
                return new Pair(Integer.valueOf(iP), Integer.valueOf(iO));
            }
            p191o0.q.h("MediaCodecUtil", "Unknown VP9 level: " + i11);
            return null;
        } catch (NumberFormatException unused) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    private static Integer B(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return Integer.valueOf(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return Integer.valueOf(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean C(MediaCodecInfo mediaCodecInfo) {
        return N.f33109a >= 29 && D(mediaCodecInfo);
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = N.f33109a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(N.f33111c))) {
            String str3 = N.f33110b;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i10 == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(N.f33111c)) {
            String str4 = N.f33110b;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i10 == 19 && N.f33110b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo, String str) {
        return N.f33109a >= 29 ? G(mediaCodecInfo) : !H(mediaCodecInfo, str);
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo, String str) {
        if (N.f33109a >= 29) {
            return I(mediaCodecInfo);
        }
        if (p152l0.B.o(str)) {
            return true;
        }
        String strE = K6.b.e(mediaCodecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        return strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.") || (strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.") || !(strE.startsWith("omx.") || strE.startsWith("c2."));
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean J(MediaCodecInfo mediaCodecInfo) {
        if (N.f33109a >= 29) {
            return K(mediaCodecInfo);
        }
        String strE = K6.b.e(mediaCodecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    private static boolean K(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int L() {
        if (f1690c == -1) {
            int iMax = 0;
            m mVarS = s("video/avc", false, false);
            if (mVarS != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = mVarS.g();
                int length = codecProfileLevelArrG.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrG[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, N.f33109a >= 21 ? 345600 : 172800);
            }
            f1690c = iMax;
        }
        return f1690c;
    }

    private static int M(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    private static void N(List list, final g gVar) {
        Collections.sort(list, new Comparator() { // from class: E0.D
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return F.b(gVar, obj, obj2);
            }
        });
    }

    private static int O(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
            case 60:
                return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int P(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    public static /* synthetic */ int a(m mVar) {
        return mVar.f1760a.startsWith("OMX.google") ? 1 : 0;
    }

    public static /* synthetic */ int b(g gVar, Object obj, Object obj2) {
        return gVar.a(obj2) - gVar.a(obj);
    }

    public static /* synthetic */ int c(C2212t c2212t, m mVar) {
        return mVar.l(c2212t) ? 1 : 0;
    }

    public static /* synthetic */ int d(m mVar) {
        String str = mVar.f1760a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (N.f33109a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    private static void e(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (N.f33109a < 26 && N.f33110b.equals("R9") && list.size() == 1 && ((m) list.get(0)).f1760a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(m.C("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            N(list, new g() { // from class: E0.B
                @Override // E0.F.g
                public final int a(Object obj) {
                    return F.d((m) obj);
                }
            });
        }
        int i10 = N.f33109a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = ((m) list.get(0)).f1760a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                N(list, new g() { // from class: E0.C
                    @Override // E0.F.g
                    public final int a(Object obj) {
                        return F.a((m) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((m) list.get(0)).f1760a)) {
            return;
        }
        list.add((m) list.remove(0));
    }

    private static int f(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
            case 8:
                return 256;
            case Spacing.BLOCK /* 9 */:
                return 512;
            case Spacing.BLOCK_END /* 10 */:
                return 1024;
            case Spacing.BLOCK_START /* 11 */:
                return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case SentryLockReason.ANY /* 15 */:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int i10) {
        switch (i10) {
            case Spacing.BLOCK_END /* 10 */:
                return 1;
            case Spacing.BLOCK_START /* 11 */:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case com.amazon.c.a.a.c.f18035h /* 32 */:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
            case 16:
            case com.amazon.c.a.a.c.f18035h /* 32 */:
                return 101376;
            case 64:
                return 202752;
            case CipherStorageKeystoreAesGcm.IV.TAG_LENGTH /* 128 */:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE /* 2048 */:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    private static int i(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    private static Integer j(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return Integer.valueOf(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return Integer.valueOf(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    private static Integer k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return Integer.valueOf(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static Pair l(String str, String[] strArr) {
        int iM;
        if (strArr.length != 3) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(p152l0.B.h(Integer.parseInt(strArr[1], 16))) && (iM = M(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM), 0);
            }
        } catch (NumberFormatException unused) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static String m(C2212t c2212t) {
        Pair pairR;
        if ("audio/eac3-joc".equals(c2212t.f31420n)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(c2212t.f31420n) || (pairR = r(c2212t)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static List n(w wVar, C2212t c2212t, boolean z10, boolean z11) {
        String strM = m(c2212t);
        return strM == null ? AbstractC1768x.w() : wVar.a(strM, z10, z11);
    }

    private static Pair o(String str, String[] strArr, C2203j c2203j) {
        int i10;
        if (strArr.length < 4) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                p191o0.q.h("MediaCodecUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                p191o0.q.h("MediaCodecUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (c2203j == null || !(c2203j.f31325d != null || (i10 = c2203j.f31324c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iF = f(i13);
            if (iF != -1) {
                return new Pair(Integer.valueOf(i11), Integer.valueOf(iF));
            }
            p191o0.q.h("MediaCodecUtil", "Unknown AV1 level: " + i13);
            return null;
        } catch (NumberFormatException unused) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair p(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    p191o0.q.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int i13 = i(i11);
            if (i13 == -1) {
                p191o0.q.h("MediaCodecUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iG = g(i10);
            if (iG != -1) {
                return new Pair(Integer.valueOf(i13), Integer.valueOf(iG));
            }
            p191o0.q.h("MediaCodecUtil", "Unknown AVC level: " + i10);
            return null;
        } catch (NumberFormatException unused) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    private static String q(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static Pair r(C2212t c2212t) {
        byte b10 = 0;
        String str = c2212t.f31416j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c2212t.f31420n)) {
            return y(c2212t.f31416j, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b10 = -1;
                }
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return o(c2212t.f31416j, strArrSplit, c2212t.f31395A);
            case 1:
            case 2:
                return p(c2212t.f31416j, strArrSplit);
            case 3:
            case 4:
                return z(c2212t.f31416j, strArrSplit, c2212t.f31395A);
            case 5:
                return l(c2212t.f31416j, strArrSplit);
            case 6:
                return A(c2212t.f31416j, strArrSplit);
            default:
                return null;
        }
    }

    public static m s(String str, boolean z10, boolean z11) {
        List listT = t(str, z10, z11);
        if (listT.isEmpty()) {
            return null;
        }
        return (m) listT.get(0);
    }

    public static synchronized List t(String str, boolean z10, boolean z11) {
        try {
            b bVar = new b(str, z10, z11);
            HashMap map = f1689b;
            List list = (List) map.get(bVar);
            if (list != null) {
                return list;
            }
            int i10 = N.f33109a;
            ArrayList arrayListU = u(bVar, i10 >= 21 ? new f(z10, z11) : new e());
            if (z10 && arrayListU.isEmpty() && 21 <= i10 && i10 <= 23) {
                arrayListU = u(bVar, new e());
                if (!arrayListU.isEmpty()) {
                    p191o0.q.h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((m) arrayListU.get(0)).f1760a);
                }
            }
            e(str, arrayListU);
            AbstractC1768x abstractC1768xR = AbstractC1768x.r(arrayListU);
            map.put(bVar, abstractC1768xR);
            return abstractC1768xR;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
      0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static ArrayList u(b bVar, d dVar) throws c {
        int i10;
        boolean z10;
        boolean z11;
        b bVar2 = bVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str = bVar2.f1691a;
            int iD = dVar.d();
            boolean zE = dVar.e();
            int i11 = 0;
            while (i11 < iD) {
                MediaCodecInfo mediaCodecInfoA = dVar.a(i11);
                if (C(mediaCodecInfoA)) {
                    z10 = zE;
                    i10 = i11;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (E(mediaCodecInfoA, name, zE, str)) {
                        int i12 = i11;
                        String strQ = q(mediaCodecInfoA, name, str);
                        if (strQ == null) {
                            z10 = zE;
                            i10 = i12;
                        } else {
                            boolean z12 = zE;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strQ);
                                boolean zB = dVar.b("tunneled-playback", strQ, capabilitiesForType);
                                boolean zC = dVar.c("tunneled-playback", strQ, capabilitiesForType);
                                boolean z13 = bVar2.f1693c;
                                if ((z13 || !zC) && (!z13 || zB)) {
                                    boolean zB2 = dVar.b("secure-playback", strQ, capabilitiesForType);
                                    boolean zC2 = dVar.c("secure-playback", strQ, capabilitiesForType);
                                    boolean z14 = bVar2.f1692b;
                                    if ((z14 || !zC2) && (!z14 || zB2)) {
                                        try {
                                            boolean zF = F(mediaCodecInfoA, str);
                                            try {
                                                boolean zH = H(mediaCodecInfoA, str);
                                                boolean zJ = J(mediaCodecInfoA);
                                                if (z12) {
                                                    z11 = zJ;
                                                    if (bVar2.f1692b == zB2) {
                                                        z10 = z12;
                                                        boolean z15 = z11;
                                                        i10 = i12;
                                                        try {
                                                            arrayList.add(m.C(name, str, strQ, capabilitiesForType, zF, zH, z15, false, false));
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            if (N.f33109a <= 23) {
                                                            }
                                                            p191o0.q.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z11 = zJ;
                                                }
                                                if (!z12) {
                                                    try {
                                                        if (!bVar2.f1692b) {
                                                            z10 = z12;
                                                            boolean z16 = z11;
                                                            i10 = i12;
                                                            arrayList.add(m.C(name, str, strQ, capabilitiesForType, zF, zH, z16, false, false));
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        i10 = i12;
                                                        z10 = z12;
                                                        if (N.f33109a <= 23 || arrayList.isEmpty()) {
                                                            p191o0.q.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                        p191o0.q.c("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                        i11 = i10 + 1;
                                                        bVar2 = bVar;
                                                        zE = z10;
                                                    }
                                                }
                                                z10 = z12;
                                                boolean z17 = z11;
                                                i10 = i12;
                                                if (!z10 && zB2) {
                                                    try {
                                                        arrayList.add(m.C(name + ".secure", str, strQ, capabilitiesForType, zF, zH, z17, false, true));
                                                        break;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        if (N.f33109a <= 23) {
                                                        }
                                                        p191o0.q.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                i10 = i12;
                                                z10 = z12;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            z10 = z12;
                                            i10 = i12;
                                        }
                                    } else {
                                        i10 = i12;
                                        z10 = z12;
                                    }
                                } else {
                                    i10 = i12;
                                    z10 = z12;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                i10 = i12;
                                z10 = z12;
                            }
                        }
                    } else {
                        z10 = zE;
                        i10 = i11;
                    }
                }
                i11 = i10 + 1;
                bVar2 = bVar;
                zE = z10;
            }
            return arrayList;
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    public static List v(w wVar, C2212t c2212t, boolean z10, boolean z11) {
        List listA = wVar.a(c2212t.f31420n, z10, z11);
        return AbstractC1768x.n().j(listA).j(n(wVar, c2212t, z10, z11)).k();
    }

    public static List w(List list, final C2212t c2212t) {
        ArrayList arrayList = new ArrayList(list);
        N(arrayList, new g() { // from class: E0.E
            @Override // E0.F.g
            public final int a(Object obj) {
                return F.c(c2212t, (m) obj);
            }
        });
        return arrayList;
    }

    public static m x() {
        return s("audio/raw", false, false);
    }

    private static Pair y(String str, String[] strArr) {
        if (strArr.length < 3) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f1688a.matcher(strArr[1]);
        if (!matcher.matches()) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numK = k(strGroup);
        if (numK == null) {
            p191o0.q.h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numJ = j(str2);
        if (numJ != null) {
            return new Pair(numK, numJ);
        }
        p191o0.q.h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair z(String str, String[] strArr, C2203j c2203j) {
        if (strArr.length < 4) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f1688a.matcher(strArr[1]);
        if (!matcher.matches()) {
            p191o0.q.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                p191o0.q.h("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i10 = (c2203j == null || c2203j.f31324c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair(Integer.valueOf(i10), numB);
        }
        p191o0.q.h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
