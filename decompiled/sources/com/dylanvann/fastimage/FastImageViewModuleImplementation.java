package com.dylanvann.fastimage;

import android.app.Activity;
import com.bumptech.glide.c;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewModuleImplementation {
    public static final String REACT_CLASS = "FastImageViewModule";
    ReactApplicationContext reactContext;

    FastImageViewModuleImplementation(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
    }

    private Activity getCurrentActivity() {
        return this.reactContext.getCurrentActivity();
    }

    public void clearDiskCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            c.e(currentActivity.getApplicationContext()).b();
            promise.resolve(null);
        }
    }

    public void clearMemoryCache(final Promise promise) {
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            currentActivity.runOnUiThread(new Runnable() { // from class: com.dylanvann.fastimage.FastImageViewModuleImplementation.2
                @Override // java.lang.Runnable
                public void run() {
                    c.e(currentActivity.getApplicationContext()).c();
                    promise.resolve(null);
                }
            });
        }
    }

    public void preload(final ReadableArray readableArray) {
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        currentActivity.runOnUiThread(new Runnable() { // from class: com.dylanvann.fastimage.FastImageViewModuleImplementation.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i10 = 0; i10 < readableArray.size(); i10++) {
                    ReadableMap map = readableArray.getMap(i10);
                    FastImageSource imageSource = FastImageViewConverter.getImageSource(currentActivity, map);
                    if (map == null || !map.hasKey("uri") || map.getString("uri").isEmpty()) {
                        System.out.println("Source is null or URI is empty");
                    } else {
                        c.D(currentActivity.getApplicationContext()).load(imageSource.isBase64Resource() ? imageSource.getSource() : imageSource.isResource() ? imageSource.getUri() : imageSource.getGlideUrl()).apply((com.bumptech.glide.request.a) FastImageViewConverter.getOptions(currentActivity, imageSource, map, null)).preload();
                    }
                }
            }
        });
    }
}
