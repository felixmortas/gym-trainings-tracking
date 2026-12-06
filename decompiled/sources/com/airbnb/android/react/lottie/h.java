package com.airbnb.android.react.lottie;

import android.content.res.AssetManager;
import android.graphics.ColorFilter;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.SimpleColorFilter;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.util.RNLog;
import com.facebook.react.views.text.ReactFontManager;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.q;
import p293vb.r;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f17310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView.ScaleType f17314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f17316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f17317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ReadableArray f17318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ReadableArray f17319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RenderMode f17320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Integer f17321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f17322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f17323n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f17324o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Float f17325p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f17326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f17327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Float f17328s;

    public h(LottieAnimationView view) {
        q.g(view, "view");
        this.f17311b = "lottie-react-native";
        this.f17310a = new WeakReference(view);
        view.setFontAssetDelegate(new a(view));
    }

    private final void b(ReadableMap readableMap, LottieAnimationView lottieAnimationView) {
        int iIntValue;
        List listK;
        if (readableMap.getType(ViewProps.COLOR) == ReadableType.Map) {
            Integer color = ColorPropConverter.getColor(readableMap.getMap(ViewProps.COLOR), lottieAnimationView.getContext());
            iIntValue = color != null ? color.intValue() : 0;
        } else {
            iIntValue = readableMap.getInt(ViewProps.COLOR);
        }
        String str = readableMap.getString("keypath") + ".**";
        String strQuote = Pattern.quote(".");
        q.f(strQuote, "quote(...)");
        List listH = new Rb.j(strQuote).h(str, 0);
        if (listH.isEmpty()) {
            listK = AbstractC2399p.k();
        } else {
            ListIterator listIterator = listH.listIterator(listH.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listK = AbstractC2399p.z0(listH, listIterator.nextIndex() + 1);
                }
            }
            listK = AbstractC2399p.k();
        }
        String[] strArr = (String[]) listK.toArray(new String[0]);
        lottieAnimationView.addValueCallback(new KeyPath((String[]) Arrays.copyOf(strArr, strArr.length)), LottieProperty.COLOR_FILTER, (LottieValueCallback<ColorFilter>) new LottieValueCallback(new SimpleColorFilter(iIntValue)));
    }

    public final void a() {
        Object objB;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f17310a.get();
        if (lottieAnimationView == null) {
            return;
        }
        ReadableArray readableArray = this.f17319j;
        if (readableArray != null && readableArray.size() > 0) {
            TextDelegate textDelegate = new TextDelegate(lottieAnimationView);
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null) {
                    textDelegate.setText(map.getString("find"), map.getString("replace"));
                }
            }
            lottieAnimationView.setTextDelegate(textDelegate);
        }
        String str = this.f17322m;
        if (str != null) {
            lottieAnimationView.setAnimationFromJson(str, String.valueOf(str.hashCode()));
            this.f17322m = null;
        }
        String str2 = this.f17323n;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                lottieAnimationView.setAnimation(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                lottieAnimationView.setAnimationFromUrl(str2, String.valueOf(str2.hashCode()));
            }
            this.f17323n = null;
        }
        String str3 = this.f17324o;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                lottieAnimationView.setAnimation(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.f17324o = null;
                return;
            }
            try {
                r.a aVar = r.f36884b;
                objB = r.b(Uri.parse(str3).getScheme());
            } catch (Throwable th) {
                r.a aVar2 = r.f36884b;
                objB = r.b(s.a(th));
            }
            if (r.g(objB)) {
                objB = null;
            }
            String str4 = (String) objB;
            if (str4 != null) {
                if (q.b(str4, "file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        lottieAnimationView.setAnimation(new ZipInputStream(new FileInputStream(new File(path))), String.valueOf(str3.hashCode()));
                    } else {
                        Log.w(this.f17311b, "URI path is null for asset: " + str3);
                    }
                } else {
                    lottieAnimationView.setAnimationFromUrl(str3);
                }
                this.f17324o = null;
                return;
            }
            int identifier = lottieAnimationView.getResources().getIdentifier(str3, "raw", lottieAnimationView.getContext().getPackageName());
            if (identifier == 0) {
                RNLog.e("Animation for " + str3 + " was not found in raw resources");
                return;
            }
            lottieAnimationView.setAnimation(identifier);
            this.f17312c = false;
            this.f17324o = null;
        }
        if (this.f17312c) {
            lottieAnimationView.setAnimation(this.f17313d);
            this.f17312c = false;
        }
        Float f10 = this.f17325p;
        if (f10 != null) {
            lottieAnimationView.setProgress(f10.floatValue());
            this.f17325p = null;
        }
        Boolean bool = this.f17326q;
        if (bool != null) {
            lottieAnimationView.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.f17326q = null;
        }
        Boolean bool2 = this.f17327r;
        if (bool2 != null && bool2.booleanValue() && !lottieAnimationView.isAnimating()) {
            lottieAnimationView.playAnimation();
        }
        Float f11 = this.f17328s;
        if (f11 != null) {
            lottieAnimationView.setSpeed(f11.floatValue());
            this.f17328s = null;
        }
        ImageView.ScaleType scaleType = this.f17314e;
        if (scaleType != null) {
            lottieAnimationView.setScaleType(scaleType);
            this.f17314e = null;
        }
        RenderMode renderMode = this.f17320k;
        if (renderMode != null) {
            lottieAnimationView.setRenderMode(renderMode);
            this.f17320k = null;
        }
        Integer num = this.f17321l;
        if (num != null) {
            lottieAnimationView.setLayerType(num.intValue(), null);
        }
        String str5 = this.f17315f;
        if (str5 != null) {
            lottieAnimationView.setImageAssetsFolder(str5);
            this.f17315f = null;
        }
        Boolean bool3 = this.f17316g;
        if (bool3 != null) {
            lottieAnimationView.enableMergePathsForKitKatAndAbove(bool3.booleanValue());
            this.f17316g = null;
        }
        Boolean bool4 = this.f17317h;
        if (bool4 != null) {
            lottieAnimationView.setSafeMode(bool4.booleanValue());
            this.f17317h = null;
        }
        ReadableArray readableArray2 = this.f17318i;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ReadableMap map2 = readableArray2.getMap(i11);
            if (map2 != null) {
                b(map2, lottieAnimationView);
            }
        }
    }

    public final void c(String str) {
        this.f17322m = str;
    }

    public final void d(String str) {
        this.f17313d = str;
        this.f17312c = true;
    }

    public final void e(String str) {
        this.f17323n = str;
    }

    public final void f(Boolean bool) {
        this.f17327r = bool;
    }

    public final void g(ReadableArray readableArray) {
        this.f17318i = readableArray;
    }

    public final void h(Boolean bool) {
        this.f17316g = bool;
    }

    public final void i(Boolean bool) {
        this.f17317h = bool;
    }

    public final void j(String str) {
        this.f17315f = str;
    }

    public final void k(Integer num) {
        this.f17321l = num;
    }

    public final void l(Boolean bool) {
        this.f17326q = bool;
    }

    public final void m(Float f10) {
        this.f17325p = f10;
    }

    public final void n(RenderMode renderMode) {
        this.f17320k = renderMode;
    }

    public final void o(ImageView.ScaleType scaleType) {
        this.f17314e = scaleType;
    }

    public final void p(String str) {
        this.f17324o = str;
    }

    public final void q(Float f10) {
        this.f17328s = f10;
    }

    public final void r(ReadableArray readableArray) {
        this.f17319j = readableArray;
    }

    public static final class a extends FontAssetDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LottieAnimationView f17329a;

        a(LottieAnimationView lottieAnimationView) {
            this.f17329a = lottieAnimationView;
        }

        @Override // com.airbnb.lottie.FontAssetDelegate
        public Typeface fetchFont(String fontFamily) {
            q.g(fontFamily, "fontFamily");
            ReactFontManager companion = ReactFontManager.Companion.getInstance();
            AssetManager assets = this.f17329a.getContext().getAssets();
            q.f(assets, "getAssets(...)");
            return companion.getTypeface(fontFamily, -1, -1, assets);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        @Override // com.airbnb.lottie.FontAssetDelegate
        public Typeface fetchFont(String fontFamily, String fontStyle, String fontName) {
            int i10;
            q.g(fontFamily, "fontFamily");
            q.g(fontStyle, "fontStyle");
            q.g(fontName, "fontName");
            switch (fontStyle) {
                case "Medium":
                    i10 = 500;
                    break;
                case "Normal":
                case "Regular":
                    i10 = 400;
                    break;
                case "Bold":
                    i10 = com.facebook.react.common.assets.ReactFontManager.TypefaceStyle.BOLD;
                    break;
                case "Thin":
                    i10 = 100;
                    break;
                case "Black":
                    i10 = 900;
                    break;
                case "Light":
                    i10 = 200;
                    break;
                default:
                    i10 = -1;
                    break;
            }
            ReactFontManager companion = ReactFontManager.Companion.getInstance();
            AssetManager assets = this.f17329a.getContext().getAssets();
            q.f(assets, "getAssets(...)");
            return companion.getTypeface(fontName, -1, i10, assets);
        }
    }
}
