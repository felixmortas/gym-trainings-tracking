package p260t4;

import android.graphics.ColorSpace;
import p293vb.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ColorSpace f35928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f35929b;

    public e(int i10, int i11, ColorSpace colorSpace) {
        this.f35928a = colorSpace;
        this.f35929b = (i10 == -1 || i11 == -1) ? null : new q(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public final ColorSpace a() {
        return this.f35928a;
    }

    public final q b() {
        return this.f35929b;
    }
}
