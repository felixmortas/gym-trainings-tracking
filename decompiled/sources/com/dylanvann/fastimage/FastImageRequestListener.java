package com.dylanvann.fastimage;

import A2.q;
import P2.f;
import P2.j;
import android.graphics.drawable.Drawable;
import app.notifee.core.event.LogEvent;
import com.bumptech.glide.request.g;
import com.dylanvann.fastimage.events.FastImageErrorEvent;
import com.dylanvann.fastimage.events.FastImageLoadEndEvent;
import com.dylanvann.fastimage.events.FastImageLoadEvent;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes.dex */
public class FastImageRequestListener<T extends Drawable> implements g {
    static final String REACT_ON_ERROR_EVENT = "onFastImageError";
    static final String REACT_ON_LOAD_END_EVENT = "onFastImageLoadEnd";
    static final String REACT_ON_LOAD_EVENT = "onFastImageLoad";
    private final String key;

    FastImageRequestListener(String str) {
        this.key = str;
    }

    private static WritableMap mapFromResource(Drawable drawable) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", drawable.getIntrinsicWidth());
        writableNativeMap.putInt("height", drawable.getIntrinsicHeight());
        return writableNativeMap;
    }

    @Override // com.bumptech.glide.request.g
    public boolean onLoadFailed(q qVar, Object obj, j jVar, boolean z10) {
        FastImageOkHttpProgressGlideModule.forget(this.key);
        if (!(jVar instanceof f)) {
            return false;
        }
        FastImageViewWithUrl fastImageViewWithUrl = (FastImageViewWithUrl) ((f) jVar).j();
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) fastImageViewWithUrl.getContext(), fastImageViewWithUrl.getId());
        int surfaceId = UIManagerHelper.getSurfaceId(fastImageViewWithUrl);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(LogEvent.LEVEL_ERROR, qVar != null ? qVar.getMessage() : "Load Failed");
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new FastImageErrorEvent(surfaceId, fastImageViewWithUrl.getId(), writableNativeMap));
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEndEvent(surfaceId, fastImageViewWithUrl.getId()));
        }
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public boolean onResourceReady(T t10, Object obj, j jVar, p323y2.a aVar, boolean z10) {
        if (!(jVar instanceof f)) {
            return false;
        }
        FastImageViewWithUrl fastImageViewWithUrl = (FastImageViewWithUrl) ((f) jVar).j();
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) fastImageViewWithUrl.getContext(), fastImageViewWithUrl.getId());
        int surfaceId = UIManagerHelper.getSurfaceId(fastImageViewWithUrl);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEvent(surfaceId, fastImageViewWithUrl.getId(), t10.getIntrinsicWidth(), t10.getIntrinsicHeight()));
            eventDispatcherForReactTag.dispatchEvent(new FastImageLoadEndEvent(surfaceId, fastImageViewWithUrl.getId()));
        }
        return false;
    }
}
