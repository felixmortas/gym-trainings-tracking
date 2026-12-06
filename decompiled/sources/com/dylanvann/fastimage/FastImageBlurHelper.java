package com.dylanvann.fastimage;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.request.h;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class FastImageBlurHelper {
    FastImageBlurHelper() {
    }

    private static boolean getBoolean(Object obj) {
        return (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
    }

    private static ImageView getImageView(Object obj) {
        if (obj instanceof ImageView) {
            return (ImageView) obj;
        }
        return null;
    }

    private static int getInt(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    static h transform(Context context, h hVar, Map<String, Object> map) {
        ImageView imageView;
        if (map != null && (imageView = getImageView(map.get("view"))) != null) {
            int i10 = getInt(map.get("blurRadius"));
            if (getBoolean(map.get("blurRadiusShouldClean"))) {
                FastImageBlurTransformation.clean(imageView);
            }
            if (i10 > 0) {
                return (h) hVar.transform(new FastImageBlurTransformation(context, i10, imageView));
            }
        }
        return hVar;
    }
}
