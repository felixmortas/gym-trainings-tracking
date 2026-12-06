package E0;

import android.content.Context;
import p191o0.N;

/* JADX INFO: renamed from: E0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0743i implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1749b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1750c = true;

    public C0743i(Context context) {
        this.f1748a = context;
    }

    private boolean c() {
        int i10 = N.f33109a;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f1748a;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // E0.j.b
    public j a(j.a aVar) {
        int i10;
        if (N.f33109a < 23 || !((i10 = this.f1749b) == 1 || (i10 == 0 && c()))) {
            return new H.b().a(aVar);
        }
        int iK = p152l0.B.k(aVar.f1753c.f31420n);
        p191o0.q.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + N.x0(iK));
        C0736b.C0035b c0035b = new C0736b.C0035b(iK);
        c0035b.e(this.f1750c);
        return c0035b.a(aVar);
    }

    public C0743i b() {
        this.f1749b = 1;
        return this;
    }
}
