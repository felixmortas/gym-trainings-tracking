package com.dylanvann.fastimage;

import E2.h;
import J2.k;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.l;
import com.bumptech.glide.m;
import com.bumptech.glide.request.d;
import com.dylanvann.fastimage.events.FastImageErrorEvent;
import com.dylanvann.fastimage.events.FastImageLoadStartEvent;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewWithUrl extends AppCompatImageView {
    private static final String TAG = "FastImageViewWithUrl";
    public h glideUrl;
    private int mBlurRadius;
    private int mBlurRadiusPrevious;
    private Drawable mDefaultSource;
    private boolean mNeedsReload;
    private ReadableMap mSource;
    private String mTransition;

    public FastImageViewWithUrl(Context context) {
        super(context);
        this.mNeedsReload = false;
        this.mSource = null;
        this.mDefaultSource = null;
        this.mBlurRadius = 0;
        this.mBlurRadiusPrevious = 0;
        this.mTransition = "none";
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public void clearView(m mVar) {
        if (mVar == null || getTag() == null || !(getTag() instanceof d)) {
            return;
        }
        mVar.clear(this);
    }

    @SuppressLint({"CheckResult"})
    public void onAfterUpdate(FastImageViewManager fastImageViewManager, m mVar, Map<String, List<FastImageViewWithUrl>> map) {
        if (this.mNeedsReload) {
            ReadableMap readableMap = this.mSource;
            Object sourceForLoad = null;
            if ((readableMap == null || !readableMap.hasKey("uri") || isNullOrEmpty(this.mSource.getString("uri"))) && this.mDefaultSource == null) {
                clearView(mVar);
                h hVar = this.glideUrl;
                if (hVar != null) {
                    FastImageOkHttpProgressGlideModule.forget(hVar.f());
                }
                setImageDrawable(null);
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) getContext(), getId());
                FastImageErrorEvent fastImageErrorEvent = new FastImageErrorEvent(UIManagerHelper.getSurfaceId(this), getId(), this.mSource);
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(fastImageErrorEvent);
                    return;
                }
                return;
            }
            FastImageSource imageSource = FastImageViewConverter.getImageSource(getContext(), this.mSource);
            if (imageSource != null && imageSource.getUri().toString().length() == 0) {
                EventDispatcher eventDispatcherForReactTag2 = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) getContext(), getId());
                FastImageErrorEvent fastImageErrorEvent2 = new FastImageErrorEvent(UIManagerHelper.getSurfaceId(this), getId(), this.mSource);
                if (eventDispatcherForReactTag2 != null) {
                    eventDispatcherForReactTag2.dispatchEvent(fastImageErrorEvent2);
                }
                clearView(mVar);
                h hVar2 = this.glideUrl;
                if (hVar2 != null) {
                    FastImageOkHttpProgressGlideModule.forget(hVar2.f());
                }
                setImageDrawable(null);
                return;
            }
            h glideUrl = imageSource == null ? null : imageSource.getGlideUrl();
            this.glideUrl = glideUrl;
            clearView(mVar);
            String strF = glideUrl == null ? null : glideUrl.f();
            if (glideUrl != null) {
                FastImageOkHttpProgressGlideModule.expect(strF, fastImageViewManager);
                List<FastImageViewWithUrl> list = map.get(strF);
                if (list != null && !list.contains(this)) {
                    list.add(this);
                } else if (list == null) {
                    map.put(strF, new ArrayList(Collections.singletonList(this)));
                }
            }
            ThemedReactContext themedReactContext = (ThemedReactContext) getContext();
            if (imageSource != null) {
                EventDispatcher eventDispatcherForReactTag3 = UIManagerHelper.getEventDispatcherForReactTag(themedReactContext, getId());
                FastImageLoadStartEvent fastImageLoadStartEvent = new FastImageLoadStartEvent(UIManagerHelper.getSurfaceId(this), getId());
                if (eventDispatcherForReactTag3 != null) {
                    eventDispatcherForReactTag3.dispatchEvent(fastImageLoadStartEvent);
                }
            }
            if (mVar != null) {
                HashMap map2 = new HashMap();
                map2.put("view", this);
                map2.put("blurRadius", Integer.valueOf(this.mBlurRadius));
                map2.put("blurRadiusShouldClean", Boolean.valueOf(this.mBlurRadiusPrevious > 0 && this.mBlurRadius <= 0));
                if (imageSource != null) {
                    try {
                        sourceForLoad = imageSource.getSourceForLoad();
                    } catch (Exception e10) {
                        Log.e(TAG, String.format("Error detecting image type for URI: %s. Exception: %s", imageSource != null ? imageSource.getUri().toString() : "null", e10.getMessage()), e10);
                        return;
                    }
                }
                l lVarApply = mVar.m25load(sourceForLoad).apply(((com.bumptech.glide.request.h) FastImageViewConverter.getOptions(themedReactContext, imageSource, this.mSource, map2).placeholder(this.mDefaultSource)).fallback(this.mDefaultSource));
                if (strF != null) {
                    lVarApply.listener(new FastImageRequestListener(strF));
                }
                if ("fade".equals(this.mTransition)) {
                    lVarApply = lVarApply.transition(k.j());
                }
                lVarApply.into(this);
            }
        }
    }

    public void setBlurRadius(Integer num) {
        this.mNeedsReload = true;
        this.mBlurRadiusPrevious = this.mBlurRadius;
        this.mBlurRadius = num == null ? 0 : num.intValue();
    }

    public void setDefaultSource(Drawable drawable) {
        this.mNeedsReload = true;
        this.mDefaultSource = drawable;
    }

    public void setSource(ReadableMap readableMap) {
        this.mNeedsReload = true;
        this.mSource = readableMap;
    }

    public void setTransition(String str) {
        this.mNeedsReload = true;
        if (str == null) {
            this.mTransition = "none";
        } else {
            this.mTransition = str;
        }
    }
}
