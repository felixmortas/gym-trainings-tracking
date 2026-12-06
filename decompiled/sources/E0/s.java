package E0;

import android.media.MediaCodecInfo;
import java.util.List;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f1771a;

    private static final class a {
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            p.a();
            int iB = b(supportedPerformancePoints, o.a(i10, i11, (int) d10));
            if (iB == 1 && s.f1771a == null) {
                Boolean unused = s.f1771a = Boolean.valueOf(c());
                if (s.f1771a.booleanValue()) {
                    return 0;
                }
            }
            return iB;
        }

        private static int b(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (q.a(list.get(i10)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            List supportedPerformancePoints;
            if (N.f33109a >= 35) {
                return false;
            }
            try {
                C2212t c2212tK = new C2212t.b().o0("video/avc").K();
                if (c2212tK.f31420n != null) {
                    List listV = F.v(w.f1851a, c2212tK, false, false);
                    for (int i10 = 0; i10 < listV.size(); i10++) {
                        if (((m) listV.get(i10)).f1763d != null && ((m) listV.get(i10)).f1763d.getVideoCapabilities() != null && (supportedPerformancePoints = ((m) listV.get(i10)).f1763d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            p.a();
                            return b(supportedPerformancePoints, o.a(1280, 720, 60)) == 1;
                        }
                    }
                }
            } catch (F.c unused) {
            }
            return true;
        }
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (N.f33109a < 29) {
            return 0;
        }
        Boolean bool = f1771a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
