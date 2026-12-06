package p205p1;

import java.util.Objects;
import p152l0.C2212t;
import p231r1.a;
import p257t1.b;
import p283v1.d;
import p309x1.g;

/* JADX INFO: loaded from: classes.dex */
public final class h implements s.a {
    @Override // p1.s.a
    public boolean a(C2212t c2212t) {
        String str = c2212t.f31420n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // p1.s.a
    public int b(C2212t c2212t) {
        String str = c2212t.f31420n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // p1.s.a
    public s c(C2212t c2212t) {
        String str = c2212t.f31420n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new a(c2212t.f31423q);
                case "application/pgs":
                    return new p244s1.a();
                case "application/x-mp4-vtt":
                    return new p309x1.a();
                case "text/vtt":
                    return new g();
                case "application/x-quicktime-tx3g":
                    return new p296w1.a(c2212t.f31423q);
                case "text/x-ssa":
                    return new b(c2212t.f31423q);
                case "application/x-subrip":
                    return new p270u1.a();
                case "application/ttml+xml":
                    return new d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
