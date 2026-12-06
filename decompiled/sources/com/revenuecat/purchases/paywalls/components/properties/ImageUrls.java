package com.revenuecat.purchases.paywalls.components.properties;

import androidx.compose.runtime.Immutable;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.AbstractC2036a0;
import ic.k0;
import ic.w0;
import java.net.URL;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.d;
import p293vb.z;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@InternalRevenueCatAPI
public final class ImageUrls {
    public static final Companion Companion = new Companion(null);
    private final int height;
    private final URL original;
    private final URL webp;
    private final URL webpLowRes;
    private final int width;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return ImageUrls$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ImageUrls(int i10, URL url, URL url2, URL url3, z zVar, z zVar2, k0 k0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, url, url2, url3, zVar, zVar2, k0Var);
    }

    public static /* synthetic */ void getOriginal$annotations() {
    }

    public static /* synthetic */ void getWebp$annotations() {
    }

    public static /* synthetic */ void getWebpLowRes$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(ImageUrls imageUrls, d dVar, e eVar) {
        URLSerializer uRLSerializer = URLSerializer.INSTANCE;
        dVar.e(eVar, 0, uRLSerializer, imageUrls.original);
        dVar.e(eVar, 1, uRLSerializer, imageUrls.webp);
        dVar.e(eVar, 2, uRLSerializer, imageUrls.webpLowRes);
        w0 w0Var = w0.f29781a;
        dVar.e(eVar, 3, w0Var, z.a(imageUrls.width));
        dVar.e(eVar, 4, w0Var, z.a(imageUrls.height));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageUrls)) {
            return false;
        }
        ImageUrls imageUrls = (ImageUrls) obj;
        return q.b(this.original, imageUrls.original) && q.b(this.webp, imageUrls.webp) && q.b(this.webpLowRes, imageUrls.webpLowRes) && this.width == imageUrls.width && this.height == imageUrls.height;
    }

    /* JADX INFO: renamed from: getHeight-pVg5ArA, reason: not valid java name */
    public final /* synthetic */ int m291getHeightpVg5ArA() {
        return this.height;
    }

    public final /* synthetic */ URL getOriginal() {
        return this.original;
    }

    public final /* synthetic */ URL getWebp() {
        return this.webp;
    }

    public final /* synthetic */ URL getWebpLowRes() {
        return this.webpLowRes;
    }

    /* JADX INFO: renamed from: getWidth-pVg5ArA, reason: not valid java name */
    public final /* synthetic */ int m292getWidthpVg5ArA() {
        return this.width;
    }

    public int hashCode() {
        return (((((((this.original.hashCode() * 31) + this.webp.hashCode()) * 31) + this.webpLowRes.hashCode()) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        return "ImageUrls(original=" + this.original + ", webp=" + this.webp + ", webpLowRes=" + this.webpLowRes + ", width=" + ((Object) z.f(this.width)) + ", height=" + ((Object) z.f(this.height)) + ')';
    }

    public /* synthetic */ ImageUrls(URL url, URL url2, URL url3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, url2, url3, i10, i11);
    }

    private ImageUrls(int i10, URL url, URL url2, URL url3, z zVar, z zVar2, k0 k0Var) {
        if (31 != (i10 & 31)) {
            AbstractC2036a0.a(i10, 31, ImageUrls$$serializer.INSTANCE.getDescriptor());
        }
        this.original = url;
        this.webp = url2;
        this.webpLowRes = url3;
        this.width = zVar.g();
        this.height = zVar2.g();
    }

    private ImageUrls(URL original, URL webp, URL webpLowRes, int i10, int i11) {
        q.g(original, "original");
        q.g(webp, "webp");
        q.g(webpLowRes, "webpLowRes");
        this.original = original;
        this.webp = webp;
        this.webpLowRes = webpLowRes;
        this.width = i10;
        this.height = i11;
    }
}
