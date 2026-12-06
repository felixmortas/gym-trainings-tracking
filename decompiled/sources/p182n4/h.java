package p182n4;

import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f32515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f32517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile C2230g f32518d;

    static {
        h hVar = new h();
        f32515a = hVar;
        f32516b = hVar.b();
        f32517c = 384;
    }

    private h() {
    }

    public static final C2230g a() {
        if (f32518d == null) {
            synchronized (h.class) {
                try {
                    if (f32518d == null) {
                        f32518d = new C2230g(f32517c, f32516b);
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2230g c2230g = f32518d;
        q.d(c2230g);
        return c2230g;
    }

    private final int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
