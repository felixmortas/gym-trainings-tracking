package com.dylanvann.fastimage.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class FastImageBlurCompat {
    public static Bitmap blur(Context context, Bitmap bitmap, float f10, ImageView imageView) {
        return Build.VERSION.SDK_INT >= 31 ? FastImageBlurEffectEngine.apply(bitmap, f10, imageView) : FastImageBlurScriptEngine.apply(bitmap, f10, context);
    }

    public static void clean(ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 31) {
            FastImageBlurEffectEngine.clean(imageView);
        } else {
            FastImageBlurScriptEngine.clean(imageView);
        }
    }
}
