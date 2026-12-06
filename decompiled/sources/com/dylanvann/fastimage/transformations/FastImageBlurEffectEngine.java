package com.dylanvann.fastimage.transformations;

import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class FastImageBlurEffectEngine {
    private static final float BLUR_MAX_INPUT = 200.0f;
    private static final float BLUR_MIN_INPUT = 0.1f;
    private static final float BLUR_REFERENCE_SIZE = 540.0f;
    private static final int LISTENER_TAG_ID = -559038737;
    private static final int RADIUS_TAG_ID = -1161901314;
    private static final int SOURCE_TAG_ID = -889275714;

    public static /* synthetic */ void a(ImageView imageView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        Object tag = imageView.getTag(SOURCE_TAG_ID);
        if (tag instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) tag;
            Object tag2 = imageView.getTag(RADIUS_TAG_ID);
            if (tag2 instanceof Number) {
                apply(bitmap, ((Number) tag2).floatValue(), imageView);
            }
        }
    }

    public static Bitmap apply(Bitmap bitmap, float f10, ImageView imageView) {
        imageView.setTag(SOURCE_TAG_ID, bitmap);
        imageView.setTag(RADIUS_TAG_ID, Float.valueOf(f10));
        ensureDynamicApply(imageView);
        return blur(bitmap, Math.max(BLUR_MIN_INPUT, Math.min(BLUR_MAX_INPUT, f10 * ((((imageView.getWidth() * (bitmap.getWidth() / BLUR_REFERENCE_SIZE)) / bitmap.getWidth()) + ((imageView.getHeight() * (bitmap.getHeight() / BLUR_REFERENCE_SIZE)) / bitmap.getHeight())) / 2.0f))), imageView);
    }

    static Bitmap blur(Bitmap bitmap, float f10, ImageView imageView) {
        imageView.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.CLAMP));
        imageView.invalidate();
        return bitmap;
    }

    public static void clean(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        imageView.setRenderEffect(null);
        imageView.invalidate();
        Object tag = imageView.getTag(LISTENER_TAG_ID);
        if (tag instanceof View.OnLayoutChangeListener) {
            imageView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) tag);
        }
        imageView.setTag(SOURCE_TAG_ID, null);
        imageView.setTag(RADIUS_TAG_ID, null);
        imageView.setTag(LISTENER_TAG_ID, null);
    }

    private static void ensureDynamicApply(final ImageView imageView) {
        Object tag = imageView.getTag(LISTENER_TAG_ID);
        if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue()) {
            return;
        }
        imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.dylanvann.fastimage.transformations.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                FastImageBlurEffectEngine.a(imageView, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        imageView.setTag(LISTENER_TAG_ID, Boolean.TRUE);
    }
}
