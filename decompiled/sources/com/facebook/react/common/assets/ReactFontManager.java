package com.facebook.react.common.assets;

import B.h;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class ReactFontManager {
    private static final String FONTS_ASSET_PATH = "fonts/";
    public static final Companion Companion = new Companion(null);
    private static final String[] EXTENSIONS = {"", "_bold", "_italic", "_bold_italic"};
    private static final String[] FILE_EXTENSIONS = {".ttf", ".otf"};
    private static final ReactFontManager _instance = new ReactFontManager();
    private final Map<String, AssetFontFamily> fontCache = new LinkedHashMap();
    private final Map<String, Typeface> customTypefaceCache = new LinkedHashMap();

    private static final class AssetFontFamily {
        private final SparseArray<Typeface> typefaceSparseArray = new SparseArray<>(4);

        public final Typeface getTypefaceForStyle(int i10) {
            return this.typefaceSparseArray.get(i10);
        }

        public final void setTypefaceForStyle(int i10, Typeface typeface) {
            this.typefaceSparseArray.put(i10, typeface);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Typeface createAssetTypeface(String str, int i10, AssetManager assetManager) {
            if (assetManager != null) {
                String str2 = ReactFontManager.EXTENSIONS[i10];
                for (String str3 : ReactFontManager.FILE_EXTENSIONS) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, ReactFontManager.FONTS_ASSET_PATH + str + str2 + str3);
                        q.f(typefaceCreateFromAsset, "createFromAsset(...)");
                        return typefaceCreateFromAsset;
                    } catch (RuntimeException unused) {
                    }
                }
            }
            Typeface typefaceCreate = Typeface.create(str, i10);
            q.f(typefaceCreate, "create(...)");
            return typefaceCreate;
        }

        public final ReactFontManager getInstance() {
            return ReactFontManager._instance;
        }

        private Companion() {
        }
    }

    public static final class TypefaceStyle {
        public static final int BOLD = 700;
        public static final Companion Companion = new Companion(null);
        public static final int NORMAL = 400;
        private final boolean italic;
        private final int weight;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public TypefaceStyle(int i10) {
            this(i10, 0, 2, null);
        }

        public final Typeface apply(Typeface typeface) {
            if (Build.VERSION.SDK_INT < 28) {
                Typeface typefaceCreate = Typeface.create(typeface, getNearestStyle());
                q.d(typefaceCreate);
                return typefaceCreate;
            }
            Typeface typefaceCreate2 = Typeface.create(typeface, this.weight, this.italic);
            q.d(typefaceCreate2);
            return typefaceCreate2;
        }

        public final int getNearestStyle() {
            if (this.weight < 700) {
                return this.italic ? 2 : 0;
            }
            return this.italic ? 3 : 1;
        }

        public TypefaceStyle(int i10, boolean z10) {
            this.italic = z10;
            this.weight = i10 == -1 ? 400 : i10;
        }

        public /* synthetic */ TypefaceStyle(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i12 & 2) != 0 ? -1 : i11);
        }

        public TypefaceStyle(int i10, int i11) {
            i10 = i10 == -1 ? 0 : i10;
            this.italic = (i10 & 2) != 0;
            this.weight = i11 == -1 ? (i10 & 1) != 0 ? BOLD : 400 : i11;
        }
    }

    public static final ReactFontManager getInstance() {
        return Companion.getInstance();
    }

    public final void addCustomFont(Context context, String fontFamily, int i10) {
        q.g(context, "context");
        q.g(fontFamily, "fontFamily");
        addCustomFont(fontFamily, h.h(context, i10));
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i10, 0, 2, null), assetManager);
    }

    public final void setTypeface(String fontFamilyName, int i10, Typeface typeface) {
        q.g(fontFamilyName, "fontFamilyName");
        if (typeface != null) {
            Map<String, AssetFontFamily> map = this.fontCache;
            AssetFontFamily assetFontFamily = map.get(fontFamilyName);
            if (assetFontFamily == null) {
                assetFontFamily = new AssetFontFamily();
                map.put(fontFamilyName, assetFontFamily);
            }
            assetFontFamily.setTypefaceForStyle(i10, typeface);
        }
    }

    public final void addCustomFont(String fontFamily, Typeface typeface) {
        q.g(fontFamily, "fontFamily");
        if (typeface != null) {
            this.customTypefaceCache.put(fontFamily, typeface);
        }
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, boolean z10, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i10, z10), assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, int i10, int i11, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i10, i11), assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, TypefaceStyle typefaceStyle, AssetManager assetManager) {
        q.g(fontFamilyName, "fontFamilyName");
        q.g(typefaceStyle, "typefaceStyle");
        if (this.customTypefaceCache.containsKey(fontFamilyName)) {
            return typefaceStyle.apply(this.customTypefaceCache.get(fontFamilyName));
        }
        Map<String, AssetFontFamily> map = this.fontCache;
        AssetFontFamily assetFontFamily = map.get(fontFamilyName);
        if (assetFontFamily == null) {
            assetFontFamily = new AssetFontFamily();
            map.put(fontFamilyName, assetFontFamily);
        }
        AssetFontFamily assetFontFamily2 = assetFontFamily;
        int nearestStyle = typefaceStyle.getNearestStyle();
        Typeface typefaceForStyle = assetFontFamily2.getTypefaceForStyle(nearestStyle);
        if (typefaceForStyle != null) {
            return typefaceForStyle;
        }
        Typeface typefaceCreateAssetTypeface = Companion.createAssetTypeface(fontFamilyName, nearestStyle, assetManager);
        assetFontFamily2.setTypefaceForStyle(nearestStyle, typefaceCreateAssetTypeface);
        return typefaceCreateAssetTypeface;
    }
}
