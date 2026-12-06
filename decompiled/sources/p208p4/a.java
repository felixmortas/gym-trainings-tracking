package p208p4;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import p194o3.d;
import p194o3.i;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.facebook.imagepipeline.request.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f33859c;

    public a(int i10, int i11) {
        k.b(Boolean.valueOf(i10 > 0));
        k.b(Boolean.valueOf(i11 > 0));
        this.f33857a = i10;
        this.f33858b = i11;
    }

    @Override // com.facebook.imagepipeline.request.a, com.facebook.imagepipeline.request.d
    public d getPostprocessorCacheKey() {
        if (this.f33859c == null) {
            this.f33859c = new i(String.format(null, "i%dr%d", Integer.valueOf(this.f33857a), Integer.valueOf(this.f33858b)));
        }
        return this.f33859c;
    }

    @Override // com.facebook.imagepipeline.request.a
    public void process(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.f33857a, this.f33858b);
    }
}
