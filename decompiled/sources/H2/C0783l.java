package H2;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: renamed from: H2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0783l extends AbstractC0779h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3412b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(p323y2.f.f38851a);

    @Override // p323y2.f
    public boolean equals(Object obj) {
        return obj instanceof C0783l;
    }

    @Override // p323y2.f
    public int hashCode() {
        return -599754482;
    }

    @Override // H2.AbstractC0779h
    protected Bitmap transform(B2.d dVar, Bitmap bitmap, int i10, int i11) {
        return I.b(dVar, bitmap, i10, i11);
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f3412b);
    }
}
