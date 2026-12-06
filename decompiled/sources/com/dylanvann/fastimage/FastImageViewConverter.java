package com.dylanvann.fastimage;

import A2.j;
import E2.i;
import E2.k;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.h;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import io.sentry.ProfilingTraceData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewConverter {
    private static final Drawable TRANSPARENT_DRAWABLE = new ColorDrawable(0);
    private static final Map<String, FastImageCacheControl> FAST_IMAGE_CACHE_CONTROL_MAP = new HashMap<String, FastImageCacheControl>() { // from class: com.dylanvann.fastimage.FastImageViewConverter.1
        {
            put("immutable", FastImageCacheControl.IMMUTABLE);
            put("web", FastImageCacheControl.WEB);
            put("cacheOnly", FastImageCacheControl.CACHE_ONLY);
        }
    };
    private static final Map<String, h> FAST_IMAGE_PRIORITY_MAP = new HashMap<String, h>() { // from class: com.dylanvann.fastimage.FastImageViewConverter.2
        {
            put("low", h.LOW);
            put(ProfilingTraceData.TRUNCATION_REASON_NORMAL, h.NORMAL);
            put("high", h.HIGH);
        }
    };
    private static final Map<String, ImageView.ScaleType> FAST_IMAGE_RESIZE_MODE_MAP = new HashMap<String, ImageView.ScaleType>() { // from class: com.dylanvann.fastimage.FastImageViewConverter.3
        {
            put("contain", ImageView.ScaleType.FIT_CENTER);
            put("cover", ImageView.ScaleType.CENTER_CROP);
            put("stretch", ImageView.ScaleType.FIT_XY);
            put("center", ImageView.ScaleType.CENTER_INSIDE);
        }
    };

    /* JADX INFO: renamed from: com.dylanvann.fastimage.FastImageViewConverter$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$dylanvann$fastimage$FastImageCacheControl;

        static {
            int[] iArr = new int[FastImageCacheControl.values().length];
            $SwitchMap$com$dylanvann$fastimage$FastImageCacheControl = iArr;
            try {
                iArr[FastImageCacheControl.WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dylanvann$fastimage$FastImageCacheControl[FastImageCacheControl.CACHE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dylanvann$fastimage$FastImageCacheControl[FastImageCacheControl.IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    FastImageViewConverter() {
    }

    private static FastImageCacheControl getCacheControl(ReadableMap readableMap) {
        return (FastImageCacheControl) getValueFromSource("cache", "immutable", FAST_IMAGE_CACHE_CONTROL_MAP, readableMap);
    }

    static i getHeaders(ReadableMap readableMap) {
        i iVar = i.f1909b;
        if (readableMap.hasKey("headers")) {
            if (readableMap.getType("headers") == ReadableType.Map) {
                ReadableMap map = readableMap.getMap("headers");
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
                k.a aVar = new k.a();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    String string = map.getString(strNextKey);
                    if (string != null) {
                        aVar.b(strNextKey, string);
                    }
                }
                return aVar.c();
            }
            ReadableArray array = readableMap.getArray("headers");
            if (array != null && array.size() != 0) {
                k.a aVar2 = new k.a();
                for (int i10 = 0; i10 < array.size(); i10++) {
                    ReadableMap map2 = array.getMap(i10);
                    String string2 = map2.hasKey("name") ? map2.getString("name") : null;
                    String string3 = map2.hasKey("value") ? map2.getString("value") : null;
                    if (string2 != null && string3 != null) {
                        aVar2.b(string2, string3);
                    }
                }
                return aVar2.c();
            }
        }
        return iVar;
    }

    static FastImageSource getImageSource(Context context, ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        return new FastImageSource(context, readableMap.getString("uri"), getHeaders(readableMap));
    }

    static com.bumptech.glide.request.h getOptions(Context context, FastImageSource fastImageSource, ReadableMap readableMap, Map<String, Object> map) {
        h priority = getPriority(readableMap);
        FastImageCacheControl cacheControl = getCacheControl(readableMap);
        j jVar = j.f341e;
        int i10 = AnonymousClass4.$SwitchMap$com$dylanvann$fastimage$FastImageCacheControl[cacheControl.ordinal()];
        boolean z10 = true;
        boolean z11 = false;
        if (i10 == 1) {
            jVar = j.f338b;
            z11 = true;
            z10 = false;
        } else if (i10 != 2) {
            z10 = false;
        }
        com.bumptech.glide.request.h hVarTransform = FastImageBlurHelper.transform(context, (com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) new com.bumptech.glide.request.h().diskCacheStrategy(jVar)).onlyRetrieveFromCache(z10)).skipMemoryCache(z11)).priority(priority)).placeholder(TRANSPARENT_DRAWABLE), map);
        return fastImageSource.isResource() ? (com.bumptech.glide.request.h) hVarTransform.apply(com.bumptech.glide.request.h.signatureOf(R2.b.c(context))) : hVarTransform;
    }

    private static h getPriority(ReadableMap readableMap) {
        return (h) getValueFromSource("priority", ProfilingTraceData.TRUNCATION_REASON_NORMAL, FAST_IMAGE_PRIORITY_MAP, readableMap);
    }

    static ImageView.ScaleType getScaleType(String str) {
        return (ImageView.ScaleType) getValue(ViewProps.RESIZE_MODE, "cover", FAST_IMAGE_RESIZE_MODE_MAP, str);
    }

    private static <T> T getValue(String str, String str2, Map<String, T> map, String str3) {
        if (str3 != null) {
            str2 = str3;
        }
        T t10 = map.get(str2);
        if (t10 != null) {
            return t10;
        }
        throw new JSApplicationIllegalArgumentException("FastImage, invalid " + str + " : " + str2);
    }

    private static <T> T getValueFromSource(String str, String str2, Map<String, T> map, ReadableMap readableMap) {
        String string = null;
        if (readableMap != null) {
            try {
                string = readableMap.getString(str);
            } catch (NoSuchKeyException unused) {
            }
        }
        return (T) getValue(str, str2, map, string);
    }
}
