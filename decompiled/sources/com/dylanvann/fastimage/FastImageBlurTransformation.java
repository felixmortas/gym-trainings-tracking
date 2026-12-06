package com.dylanvann.fastimage;

import B2.d;
import H2.AbstractC0779h;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.widget.ImageView;
import com.dylanvann.fastimage.transformations.FastImageBlurCompat;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p323y2.f;

/* JADX INFO: loaded from: classes.dex */
public class FastImageBlurTransformation extends AbstractC0779h {
    private static final float BLUR_MAX_INPUT = 200.0f;
    private static final float BLUR_MIN_INPUT = 0.1f;
    private static final String ID = "com.dylanvann.fastimage.FastImageBlurTransformation";
    private static final byte[] ID_BYTES = ID.getBytes(f.f38851a);
    private final Context context;
    private final float radius;
    private final ImageView view;

    public FastImageBlurTransformation(Context context, float f10, ImageView imageView) {
        this.context = context.getApplicationContext();
        this.radius = normalizeBlurRadius(f10);
        this.view = imageView;
    }

    public static void clean(ImageView imageView) {
        FastImageBlurCompat.clean(imageView);
    }

    private float normalizeBlurRadius(float f10) {
        return Math.min(BLUR_MAX_INPUT, Math.max(BLUR_MIN_INPUT, f10));
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        return Build.VERSION.SDK_INT < 31 && (obj instanceof FastImageBlurTransformation) && this.radius == ((FastImageBlurTransformation) obj).radius;
    }

    @Override // p323y2.f
    public int hashCode() {
        return 210279540 + Float.valueOf(this.radius).hashCode();
    }

    @Override // H2.AbstractC0779h
    protected Bitmap transform(d dVar, Bitmap bitmap, int i10, int i11) {
        return FastImageBlurCompat.blur(this.context, bitmap, this.radius, this.view);
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
        messageDigest.update(ByteBuffer.allocate(4).putFloat(this.radius).array());
    }
}
