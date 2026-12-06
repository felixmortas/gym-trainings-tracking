package L2;

import A2.v;
import H2.C0778g;
import S2.k;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p323y2.m;

/* JADX INFO: loaded from: classes.dex */
public class f implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f4450b;

    public f(m mVar) {
        this.f4450b = (m) k.d(mVar);
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f4450b.equals(((f) obj).f4450b);
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return this.f4450b.hashCode();
    }

    @Override // p323y2.m
    public v transform(Context context, v vVar, int i10, int i11) {
        c cVar = (c) vVar.get();
        v c0778g = new C0778g(cVar.e(), com.bumptech.glide.c.e(context).h());
        v vVarTransform = this.f4450b.transform(context, c0778g, i10, i11);
        if (!c0778g.equals(vVarTransform)) {
            c0778g.recycle();
        }
        cVar.m(this.f4450b, (Bitmap) vVarTransform.get());
        return vVar;
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f4450b.updateDiskCacheKey(messageDigest);
    }
}
