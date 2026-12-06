package p061e4;

import Rb.m;
import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import kotlin.jvm.internal.q;
import p075f4.g;
import p075f4.h;
import p194o3.d;

/* JADX INFO: renamed from: e4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1983b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f27588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f27589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p075f4.d f27590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f27591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f27592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f27593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f27594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f27595i;

    public C1983b(String sourceString, g gVar, h rotationOptions, p075f4.d imageDecodeOptions, d dVar, String str) {
        q.g(sourceString, "sourceString");
        q.g(rotationOptions, "rotationOptions");
        q.g(imageDecodeOptions, "imageDecodeOptions");
        this.f27587a = sourceString;
        this.f27588b = gVar;
        this.f27589c = rotationOptions;
        this.f27590d = imageDecodeOptions;
        this.f27591e = dVar;
        this.f27592f = str;
        this.f27594h = (((((((((sourceString.hashCode() * 31) + (gVar != null ? gVar.hashCode() : 0)) * 31) + rotationOptions.hashCode()) * 31) + imageDecodeOptions.hashCode()) * 31) + (dVar != null ? dVar.hashCode() : 0)) * 31) + (str != null ? str.hashCode() : 0);
        this.f27595i = RealtimeSinceBootClock.get().now();
    }

    @Override // p194o3.d
    public String a() {
        return this.f27587a;
    }

    @Override // p194o3.d
    public boolean b(Uri uri) {
        q.g(uri, "uri");
        String strA = a();
        String string = uri.toString();
        q.f(string, "toString(...)");
        return m.N(strA, string, false, 2, null);
    }

    @Override // p194o3.d
    public boolean c() {
        return false;
    }

    public final void d(Object obj) {
        this.f27593g = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q.b(C1983b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        q.e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        C1983b c1983b = (C1983b) obj;
        return q.b(this.f27587a, c1983b.f27587a) && q.b(this.f27588b, c1983b.f27588b) && q.b(this.f27589c, c1983b.f27589c) && q.b(this.f27590d, c1983b.f27590d) && q.b(this.f27591e, c1983b.f27591e) && q.b(this.f27592f, c1983b.f27592f);
    }

    public int hashCode() {
        return this.f27594h;
    }

    public String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f27587a + ", resizeOptions=" + this.f27588b + ", rotationOptions=" + this.f27589c + ", imageDecodeOptions=" + this.f27590d + ", postprocessorCacheKey=" + this.f27591e + ", postprocessorName=" + this.f27592f + ")";
    }
}
