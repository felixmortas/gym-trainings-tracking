package p075f4;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import p130j4.c;
import p285v3.i;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final d f28028m = b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap.Config f28036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bitmap.Config f28037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f28038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorSpace f28039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28040l;

    public d(e eVar) {
        this.f28029a = eVar.l();
        this.f28030b = eVar.k();
        this.f28031c = eVar.h();
        this.f28032d = eVar.n();
        this.f28033e = eVar.m();
        this.f28034f = eVar.g();
        this.f28035g = eVar.j();
        this.f28036h = eVar.c();
        this.f28037i = eVar.b();
        this.f28038j = eVar.f();
        eVar.d();
        this.f28039k = eVar.e();
        this.f28040l = eVar.i();
    }

    public static d a() {
        return f28028m;
    }

    public static e b() {
        return new e();
    }

    protected i.a c() {
        return i.b(this).a("minDecodeIntervalMs", this.f28029a).a("maxDimensionPx", this.f28030b).c("decodePreviewFrame", this.f28031c).c("useLastFrameForPreview", this.f28032d).c("useEncodedImageForPreview", this.f28033e).c("decodeAllFrames", this.f28034f).c("forceStaticImage", this.f28035g).b("bitmapConfigName", this.f28036h.name()).b("animatedBitmapConfigName", this.f28037i.name()).b("customImageDecoder", this.f28038j).b("bitmapTransformation", null).b("colorSpace", this.f28039k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f28029a != dVar.f28029a || this.f28030b != dVar.f28030b || this.f28031c != dVar.f28031c || this.f28032d != dVar.f28032d || this.f28033e != dVar.f28033e || this.f28034f != dVar.f28034f || this.f28035g != dVar.f28035g) {
            return false;
        }
        boolean z10 = this.f28040l;
        if (z10 || this.f28036h == dVar.f28036h) {
            return (z10 || this.f28037i == dVar.f28037i) && this.f28038j == dVar.f28038j && this.f28039k == dVar.f28039k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.f28029a * 31) + this.f28030b) * 31) + (this.f28031c ? 1 : 0)) * 31) + (this.f28032d ? 1 : 0)) * 31) + (this.f28033e ? 1 : 0)) * 31) + (this.f28034f ? 1 : 0)) * 31) + (this.f28035g ? 1 : 0);
        if (!this.f28040l) {
            iOrdinal = (iOrdinal * 31) + this.f28036h.ordinal();
        }
        if (!this.f28040l) {
            int i10 = iOrdinal * 31;
            Bitmap.Config config = this.f28037i;
            iOrdinal = i10 + (config != null ? config.ordinal() : 0);
        }
        int i11 = iOrdinal * 31;
        c cVar = this.f28038j;
        int iHashCode = (i11 + (cVar != null ? cVar.hashCode() : 0)) * 961;
        ColorSpace colorSpace = this.f28039k;
        return iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + c().toString() + "}";
    }
}
