package M2;

import A2.v;
import H2.C0778g;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.d f4684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f4685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f4686c;

    public c(B2.d dVar, e eVar, e eVar2) {
        this.f4684a = dVar;
        this.f4685b = eVar;
        this.f4686c = eVar2;
    }

    @Override // M2.e
    public v a(v vVar, i iVar) {
        Drawable drawable = (Drawable) vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f4685b.a(C0778g.d(((BitmapDrawable) drawable).getBitmap(), this.f4684a), iVar);
        }
        if (drawable instanceof L2.c) {
            return this.f4686c.a(b(vVar), iVar);
        }
        return null;
    }

    private static v b(v vVar) {
        return vVar;
    }
}
