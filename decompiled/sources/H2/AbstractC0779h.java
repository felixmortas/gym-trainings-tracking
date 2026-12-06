package H2;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: H2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0779h implements p323y2.m {
    @Override // p323y2.m
    public final A2.v transform(Context context, A2.v vVar, int i10, int i11) {
        if (!S2.l.u(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        B2.d dVarH = com.bumptech.glide.c.e(context).h();
        Bitmap bitmap = (Bitmap) vVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapTransform = transform(dVarH, bitmap, i10, i11);
        return bitmap.equals(bitmapTransform) ? vVar : C0778g.d(bitmapTransform, dVarH);
    }

    protected abstract Bitmap transform(B2.d dVar, Bitmap bitmap, int i10, int i11);
}
