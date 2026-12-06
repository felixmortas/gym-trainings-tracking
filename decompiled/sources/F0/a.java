package F0;

import p086g1.h;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2026a = new C0047a();

    /* JADX INFO: renamed from: F0.a$a, reason: collision with other inner class name */
    class C0047a implements a {
        C0047a() {
        }

        @Override // F0.a
        public boolean a(C2212t c2212t) {
            String str = c2212t.f31420n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // F0.a
        public p016b1.a b(C2212t c2212t) {
            String str = c2212t.f31420n;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new p030c1.b();
                    case "application/x-icy":
                        return new p072f1.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new p044d1.b();
                    case "application/x-scte35":
                        return new p114i1.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(C2212t c2212t);

    p016b1.a b(C2212t c2212t);
}
