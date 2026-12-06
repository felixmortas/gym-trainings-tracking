package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.soloader.InterfaceC1505g;
import java.util.Locale;
import p075f4.i;
import p182n4.C2230g;
import p182n4.h;
import p285v3.k;
import p285v3.p;

/* JADX INFO: loaded from: classes.dex */
@p285v3.d
public abstract class DalvikPurgeableDecoder implements p195o4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final byte[] f19652b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2230g f19653a = h.a();

    @InterfaceC1505g
    private static class OreoUtils {
        private OreoUtils() {
        }

        static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        a.a();
        f19652b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static boolean e(p337z3.a aVar, int i10) {
        p324y3.h hVar = (p324y3.h) aVar.v();
        return i10 >= 2 && hVar.l(i10 + (-2)) == -1 && hVar.l(i10 - 1) == -39;
    }

    public static BitmapFactory.Options f(int i10, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i10;
        options.inMutable = true;
        return options;
    }

    @p285v3.d
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // p195o4.d
    public p337z3.a a(com.facebook.imagepipeline.image.h hVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(hVar.Y(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        p337z3.a aVarJ = hVar.j();
        k.g(aVarJ);
        try {
            return g(d(aVarJ, i10, optionsF));
        } finally {
            p337z3.a.o(aVarJ);
        }
    }

    @Override // p195o4.d
    public p337z3.a b(com.facebook.imagepipeline.image.h hVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(hVar.Y(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        p337z3.a aVarJ = hVar.j();
        k.g(aVarJ);
        try {
            return g(c(aVarJ, optionsF));
        } finally {
            p337z3.a.o(aVarJ);
        }
    }

    protected abstract Bitmap c(p337z3.a aVar, BitmapFactory.Options options);

    protected abstract Bitmap d(p337z3.a aVar, int i10, BitmapFactory.Options options);

    public p337z3.a g(Bitmap bitmap) {
        k.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f19653a.g(bitmap)) {
                return p337z3.a.j0(bitmap, this.f19653a.e());
            }
            int iJ = p260t4.c.j(bitmap);
            bitmap.recycle();
            throw new i(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(iJ), Integer.valueOf(this.f19653a.b()), Long.valueOf(this.f19653a.f()), Integer.valueOf(this.f19653a.c()), Integer.valueOf(this.f19653a.d())));
        } catch (Exception e10) {
            bitmap.recycle();
            throw p.a(e10);
        }
    }
}
