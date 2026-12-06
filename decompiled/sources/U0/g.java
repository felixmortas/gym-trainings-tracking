package U0;

import com.google.common.collect.AbstractC1768x;
import p152l0.C2212t;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2212t f7827a;

    public g(C2212t c2212t) {
        this.f7827a = c2212t;
    }

    private static String a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(B b10) {
        b10.V(4);
        int iU = b10.u();
        int iU2 = b10.u();
        b10.V(4);
        int iU3 = b10.u();
        String strA = a(iU3);
        if (strA != null) {
            C2212t.b bVar = new C2212t.b();
            bVar.v0(iU).Y(iU2).o0(strA);
            return new g(bVar.K());
        }
        q.h("StreamFormatChunk", "Ignoring track with unsupported compression " + iU3);
        return null;
    }

    public static a d(int i10, B b10) {
        if (i10 == 2) {
            return c(b10);
        }
        if (i10 == 1) {
            return e(b10);
        }
        q.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + N.x0(i10));
        return null;
    }

    private static a e(B b10) {
        int iZ = b10.z();
        String strB = b(iZ);
        if (strB == null) {
            q.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + iZ);
            return null;
        }
        int iZ2 = b10.z();
        int iU = b10.u();
        b10.V(6);
        int iL0 = N.l0(b10.z());
        int iZ3 = b10.a() > 0 ? b10.z() : 0;
        byte[] bArr = new byte[iZ3];
        b10.l(bArr, 0, iZ3);
        C2212t.b bVar = new C2212t.b();
        bVar.o0(strB).N(iZ2).p0(iU);
        if ("audio/raw".equals(strB) && iL0 != 0) {
            bVar.i0(iL0);
        }
        if ("audio/mp4a-latm".equals(strB) && iZ3 > 0) {
            bVar.b0(AbstractC1768x.x(bArr));
        }
        return new g(bVar.K());
    }

    @Override // U0.a
    public int getType() {
        return 1718776947;
    }
}
