package p047d4;

import android.graphics.Bitmap;
import kotlin.jvm.internal.q;
import p089g4.C1997a;
import p182n4.i;
import p260t4.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f27453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1997a f27454b;

    public a(i bitmapPool, C1997a closeableReferenceFactory) {
        q.g(bitmapPool, "bitmapPool");
        q.g(closeableReferenceFactory, "closeableReferenceFactory");
        this.f27453a = bitmapPool;
        this.f27454b = closeableReferenceFactory;
    }

    @Override // p047d4.b
    public p337z3.a d(int i10, int i11, Bitmap.Config bitmapConfig) {
        q.g(bitmapConfig, "bitmapConfig");
        Bitmap bitmap = (Bitmap) this.f27453a.get(c.i(i10, i11, bitmapConfig));
        if (bitmap.getAllocationByteCount() < i10 * i11 * c.h(bitmapConfig)) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i10, i11, bitmapConfig);
        p337z3.a aVarC = this.f27454b.c(bitmap, this.f27453a);
        q.f(aVarC, "create(...)");
        return aVarC;
    }
}
