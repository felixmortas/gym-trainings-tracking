package E0;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import p152l0.C2203j;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f1763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f1770k;

    m(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f1760a = (String) AbstractC2240a.e(str);
        this.f1761b = str2;
        this.f1762c = str3;
        this.f1763d = codecCapabilities;
        this.f1767h = z10;
        this.f1768i = z11;
        this.f1769j = z12;
        this.f1764e = z13;
        this.f1765f = z14;
        this.f1766g = z15;
        this.f1770k = p152l0.B.s(str2);
    }

    private static boolean A(String str, int i10) {
        if (!"video/hevc".equals(str) || 2 != i10) {
            return false;
        }
        String str2 = N.f33110b;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean B(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(N.f33110b)) ? false : true;
    }

    public static m C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new m(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z14 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((N.f33109a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        p191o0.q.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + "]");
        return i11;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(N.k(i10, widthAlignment) * widthAlignment, N.k(i11, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointC = c(videoCapabilities, i10, i11);
        int i12 = pointC.x;
        int i13 = pointC.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i10 = 1024;
        } else if (iIntValue >= 120000000) {
            i10 = 512;
        } else if (iIntValue >= 60000000) {
            i10 = 256;
        } else if (iIntValue >= 30000000) {
            i10 = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        } else if (iIntValue >= 18000000) {
            i10 = 64;
        } else if (iIntValue >= 12000000) {
            i10 = 32;
        } else if (iIntValue >= 7200000) {
            i10 = 16;
        } else if (iIntValue >= 3600000) {
            i10 = 8;
        } else if (iIntValue >= 1800000) {
            i10 = 4;
        } else {
            i10 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean k(C2212t c2212t, boolean z10) {
        Pair pairR = F.r(c2212t);
        if (pairR == null) {
            return true;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        int iIntValue2 = ((Integer) pairR.second).intValue();
        if ("video/dolby-vision".equals(c2212t.f31420n)) {
            if (!"video/avc".equals(this.f1761b)) {
                iIntValue = "video/hevc".equals(this.f1761b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f1770k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (N.f33109a <= 23 && "video/x-vnd.on2.vp9".equals(this.f1761b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f1763d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z10) && !A(this.f1761b, iIntValue))) {
                return true;
            }
        }
        w("codec.profileLevel, " + c2212t.f31416j + ", " + this.f1762c);
        return false;
    }

    private boolean o(C2212t c2212t) {
        return this.f1761b.equals(c2212t.f31420n) || this.f1761b.equals(F.m(c2212t));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return N.f33109a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return N.f33109a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        p191o0.q.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f1760a + ", " + this.f1761b + "] [" + N.f33113e + "]");
    }

    private void w(String str) {
        p191o0.q.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f1760a + ", " + this.f1761b + "] [" + N.f33113e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return N.f33112d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (N.f33109a > 22) {
            return false;
        }
        String str2 = N.f33112d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    public Point b(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f1763d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i10, i11);
    }

    public p282v0.l e(C2212t c2212t, C2212t c2212t2) {
        C2212t c2212t3;
        C2212t c2212t4;
        int i10 = !N.c(c2212t.f31420n, c2212t2.f31420n) ? 8 : 0;
        if (this.f1770k) {
            if (c2212t.f31429w != c2212t2.f31429w) {
                i10 |= 1024;
            }
            if (!this.f1764e && (c2212t.f31426t != c2212t2.f31426t || c2212t.f31427u != c2212t2.f31427u)) {
                i10 |= 512;
            }
            if ((!C2203j.h(c2212t.f31395A) || !C2203j.h(c2212t2.f31395A)) && !N.c(c2212t.f31395A, c2212t2.f31395A)) {
                i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            }
            if (y(this.f1760a) && !c2212t.e(c2212t2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new p282v0.l(this.f1760a, c2212t, c2212t2, c2212t.e(c2212t2) ? 3 : 2, 0);
            }
            c2212t3 = c2212t;
            c2212t4 = c2212t2;
        } else {
            c2212t3 = c2212t;
            c2212t4 = c2212t2;
            if (c2212t3.f31396B != c2212t4.f31396B) {
                i10 |= 4096;
            }
            if (c2212t3.f31397C != c2212t4.f31397C) {
                i10 |= 8192;
            }
            if (c2212t3.f31398D != c2212t4.f31398D) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f1761b)) {
                Pair pairR = F.r(c2212t3);
                Pair pairR2 = F.r(c2212t4);
                if (pairR != null && pairR2 != null) {
                    int iIntValue = ((Integer) pairR.first).intValue();
                    int iIntValue2 = ((Integer) pairR2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new p282v0.l(this.f1760a, c2212t3, c2212t4, 3, 0);
                    }
                }
            }
            if (!c2212t3.e(c2212t4)) {
                i10 |= 32;
            }
            if (x(this.f1761b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new p282v0.l(this.f1760a, c2212t3, c2212t4, 1, 0);
            }
        }
        return new p282v0.l(this.f1760a, c2212t3, c2212t4, 0, i10);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f1763d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f1763d;
        if (codecCapabilities == null) {
            w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("channelCount.aCaps");
            return false;
        }
        if (a(this.f1760a, this.f1761b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        w("channelCount.support, " + i10);
        return false;
    }

    public boolean j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f1763d;
        if (codecCapabilities == null) {
            w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        w("sampleRate.support, " + i10);
        return false;
    }

    public boolean l(C2212t c2212t) {
        return o(c2212t) && k(c2212t, false);
    }

    public boolean m(C2212t c2212t) {
        int i10;
        int i11;
        int i12;
        if (!o(c2212t) || !k(c2212t, true)) {
            return false;
        }
        if (!this.f1770k) {
            return N.f33109a < 21 || (((i10 = c2212t.f31397C) == -1 || j(i10)) && ((i11 = c2212t.f31396B) == -1 || i(i11)));
        }
        int i13 = c2212t.f31426t;
        if (i13 <= 0 || (i12 = c2212t.f31427u) <= 0) {
            return true;
        }
        if (N.f33109a >= 21) {
            return u(i13, i12, c2212t.f31428v);
        }
        boolean z10 = i13 * i12 <= F.L();
        if (!z10) {
            w("legacyFrameSize, " + c2212t.f31426t + "x" + c2212t.f31427u);
        }
        return z10;
    }

    public boolean n() {
        if (N.f33109a >= 29 && "video/x-vnd.on2.vp9".equals(this.f1761b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(C2212t c2212t) {
        if (this.f1770k) {
            return this.f1764e;
        }
        Pair pairR = F.r(c2212t);
        return pairR != null && ((Integer) pairR.first).intValue() == 42;
    }

    public String toString() {
        return this.f1760a;
    }

    public boolean u(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f1763d;
        if (codecCapabilities == null) {
            w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            w("sizeAndRate.vCaps");
            return false;
        }
        if (N.f33109a >= 29) {
            int iC = s.c(videoCapabilities, i10, i11, d10);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                w("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !B(this.f1760a) || !d(videoCapabilities, i11, i10, d10)) {
                w("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            v("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }
}
