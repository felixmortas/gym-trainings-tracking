package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactFontManager {
    public static final Companion Companion = new Companion(null);
    private static ReactFontManager instance;
    private final com.facebook.react.common.assets.ReactFontManager delegate;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReactFontManager getInstance() {
            ReactFontManager reactFontManager = ReactFontManager.instance;
            if (reactFontManager != null) {
                return reactFontManager;
            }
            ReactFontManager reactFontManager2 = new ReactFontManager(com.facebook.react.common.assets.ReactFontManager.Companion.getInstance(), null);
            ReactFontManager.instance = reactFontManager2;
            return reactFontManager2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ReactFontManager(com.facebook.react.common.assets.ReactFontManager reactFontManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactFontManager);
    }

    public static final ReactFontManager getInstance() {
        return Companion.getInstance();
    }

    public final void addCustomFont(Context context, String fontFamily, int i10) {
        q.g(context, "context");
        q.g(fontFamily, "fontFamily");
        this.delegate.addCustomFont(context, fontFamily, i10);
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        q.g(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i10, assetManager);
    }

    public final void setTypeface(String fontFamilyName, int i10, Typeface typeface) {
        q.g(fontFamilyName, "fontFamilyName");
        q.g(typeface, "typeface");
        this.delegate.setTypeface(fontFamilyName, i10, typeface);
    }

    private ReactFontManager(com.facebook.react.common.assets.ReactFontManager reactFontManager) {
        this.delegate = reactFontManager;
    }

    public final void addCustomFont(String fontFamily, Typeface typeface) {
        q.g(fontFamily, "fontFamily");
        this.delegate.addCustomFont(fontFamily, typeface);
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, boolean z10, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        q.g(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i10, z10, assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, int i11, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        q.g(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i10, i11, assetManager);
    }
}
