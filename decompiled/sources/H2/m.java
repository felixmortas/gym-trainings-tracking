package H2;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class m extends AbstractC0779h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3413b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(p323y2.f.f38851a);

    @Override // p323y2.f
    public boolean equals(Object obj) {
        return obj instanceof m;
    }

    @Override // p323y2.f
    public int hashCode() {
        return -670243078;
    }

    @Override // H2.AbstractC0779h
    protected Bitmap transform(B2.d dVar, Bitmap bitmap, int i10, int i11) {
        return I.c(dVar, bitmap, i10, i11);
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f3413b);
    }
}
