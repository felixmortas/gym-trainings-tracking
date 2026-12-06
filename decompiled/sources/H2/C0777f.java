package H2;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: H2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0777f implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.d f3407a = new B2.e();

    @Override // p323y2.k
    public /* bridge */ /* synthetic */ boolean a(Object obj, p323y2.i iVar) {
        return d(AbstractC0775d.a(obj), iVar);
    }

    @Override // p323y2.k
    public /* bridge */ /* synthetic */ A2.v b(Object obj, int i10, int i11, p323y2.i iVar) {
        return c(AbstractC0775d.a(obj), i10, i11, iVar);
    }

    public A2.v c(ImageDecoder.Source source, int i10, int i11, p323y2.i iVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new G2.l(i10, i11, iVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new C0778g(bitmapDecodeBitmap, this.f3407a);
    }

    public boolean d(ImageDecoder.Source source, p323y2.i iVar) {
        return true;
    }
}
