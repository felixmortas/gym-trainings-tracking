package H2;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class G implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J2.m f3377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.d f3378b;

    public G(J2.m mVar, B2.d dVar) {
        this.f3377a = mVar;
        this.f3378b = dVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(Uri uri, int i10, int i11, p323y2.i iVar) {
        A2.v vVarB = this.f3377a.b(uri, i10, i11, iVar);
        if (vVarB == null) {
            return null;
        }
        return w.a(this.f3378b, (Drawable) vVarB.get(), i10, i11);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, p323y2.i iVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
