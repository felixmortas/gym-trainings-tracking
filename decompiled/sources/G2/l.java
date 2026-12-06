package G2;

import H2.A;
import H2.p;
import H2.v;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class l implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f3016a = A.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p323y2.b f3019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f3020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p323y2.j f3022g;

    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public l(int i10, int i11, p323y2.i iVar) {
        this.f3017b = i10;
        this.f3018c = i11;
        this.f3019d = (p323y2.b) iVar.a(v.f3432f);
        this.f3020e = (p) iVar.a(p.f3427h);
        p323y2.h hVar = v.f3436j;
        this.f3021f = iVar.a(hVar) != null && ((Boolean) iVar.a(hVar)).booleanValue();
        this.f3022g = (p323y2.j) iVar.a(v.f3433g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f3016a.f(this.f3017b, this.f3018c, this.f3021f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f3019d == p323y2.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f3017b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f3018c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f3020e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        p323y2.j jVar = this.f3022g;
        if (jVar != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((jVar == p323y2.j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i10 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
