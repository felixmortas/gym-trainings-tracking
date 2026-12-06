package com.facebook.imagepipeline.image;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {
    private static final Set<String> mImageExtrasList = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));
    private j mCacheImageInfo;
    private Map<String, Object> mExtras = new HashMap();

    @Override // V3.a
    public <T> T getExtra(String str) {
        return (T) getExtra(str, null);
    }

    @Override // com.facebook.imagepipeline.image.i, V3.a
    public Map<String, Object> getExtras() {
        return this.mExtras;
    }

    @Override // com.facebook.imagepipeline.image.d
    public j getImageInfo() {
        if (this.mCacheImageInfo == null) {
            this.mCacheImageInfo = new k(getWidth(), getHeight(), getSizeInBytes(), getQualityInfo(), getExtras());
        }
        return this.mCacheImageInfo;
    }

    @Override // com.facebook.imagepipeline.image.d
    public m getQualityInfo() {
        return l.f19622d;
    }

    @Override // com.facebook.imagepipeline.image.d
    public boolean isStateful() {
        return false;
    }

    @Override // V3.a
    public <E> void putExtra(String str, E e10) {
        if (mImageExtrasList.contains(str)) {
            this.mExtras.put(str, e10);
        }
    }

    @Override // V3.a
    public void putExtras(Map<String, ? extends Object> map) {
        if (map == null) {
            return;
        }
        for (String str : mImageExtrasList) {
            Object obj = map.get(str);
            if (obj != null) {
                this.mExtras.put(str, obj);
            }
        }
    }

    public <T> T getExtra(String str, T t10) {
        T t11 = (T) this.mExtras.get(str);
        return t11 == null ? t10 : t11;
    }
}
