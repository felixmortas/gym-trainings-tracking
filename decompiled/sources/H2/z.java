package H2;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class z extends AbstractC0779h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3449b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(p323y2.f.f38851a);

    @Override // p323y2.f
    public boolean equals(Object obj) {
        return obj instanceof z;
    }

    @Override // p323y2.f
    public int hashCode() {
        return 1572326941;
    }

    @Override // H2.AbstractC0779h
    protected Bitmap transform(B2.d dVar, Bitmap bitmap, int i10, int i11) {
        return I.f(dVar, bitmap, i10, i11);
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f3449b);
    }
}
