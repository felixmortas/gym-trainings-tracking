package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import p182n4.F;
import p182n4.G;
import p182n4.i;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class c extends a implements i {
    public c(p324y3.d dVar, F f10, G g10, boolean z10) {
        super(dVar, f10, g10, z10);
        q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public int m(Bitmap bitmap) {
        k.g(bitmap);
        return bitmap.getAllocationByteCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Bitmap o(b bVar) {
        Bitmap bitmap = (Bitmap) super.o(bVar);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean s(Bitmap bitmap) {
        k.g(bitmap);
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int l(int i10) {
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int n(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Bitmap e(int i10) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void i(Bitmap bitmap) {
        k.g(bitmap);
        bitmap.recycle();
    }
}
