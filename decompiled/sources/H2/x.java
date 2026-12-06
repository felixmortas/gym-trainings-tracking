package H2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class x implements p323y2.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p323y2.m f3447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3448c;

    public x(p323y2.m mVar, boolean z10) {
        this.f3447b = mVar;
        this.f3448c = z10;
    }

    private A2.v b(Context context, A2.v vVar) {
        return D.d(context.getResources(), vVar);
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f3447b.equals(((x) obj).f3447b);
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return this.f3447b.hashCode();
    }

    @Override // p323y2.m
    public A2.v transform(Context context, A2.v vVar, int i10, int i11) {
        B2.d dVarH = com.bumptech.glide.c.e(context).h();
        Drawable drawable = (Drawable) vVar.get();
        A2.v vVarA = w.a(dVarH, drawable, i10, i11);
        if (vVarA != null) {
            A2.v vVarTransform = this.f3447b.transform(context, vVarA, i10, i11);
            if (!vVarTransform.equals(vVarA)) {
                return b(context, vVarTransform);
            }
            vVarTransform.recycle();
            return vVar;
        }
        if (!this.f3448c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f3447b.updateDiskCacheKey(messageDigest);
    }

    public p323y2.m a() {
        return this;
    }
}
