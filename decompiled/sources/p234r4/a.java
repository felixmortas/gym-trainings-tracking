package p234r4;

import Ob.k;
import kotlin.jvm.internal.q;
import p019b4.b;
import p075f4.g;
import p075f4.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35114a = new a();

    private a() {
    }

    public static final float a(h rotationOptions, g gVar, com.facebook.imagepipeline.image.h encodedImage) {
        q.g(rotationOptions, "rotationOptions");
        q.g(encodedImage, "encodedImage");
        if (!com.facebook.imagepipeline.image.h.j0(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        if (gVar == null || gVar.f28061b <= 0 || gVar.f28060a <= 0 || encodedImage.getWidth() == 0 || encodedImage.getHeight() == 0) {
            return 1.0f;
        }
        int iD = f35114a.d(rotationOptions, encodedImage);
        boolean z10 = iD == 90 || iD == 270;
        int height = z10 ? encodedImage.getHeight() : encodedImage.getWidth();
        int width = z10 ? encodedImage.getWidth() : encodedImage.getHeight();
        float f10 = gVar.f28060a / height;
        float f11 = gVar.f28061b / width;
        float fC = k.c(f10, f11);
        p298w3.a.D("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(gVar.f28060a), Integer.valueOf(gVar.f28061b), Integer.valueOf(height), Integer.valueOf(width), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(fC));
        return fC;
    }

    public static final int b(h rotationOptions, g gVar, com.facebook.imagepipeline.image.h encodedImage, int i10) {
        q.g(rotationOptions, "rotationOptions");
        q.g(encodedImage, "encodedImage");
        if (!com.facebook.imagepipeline.image.h.j0(encodedImage)) {
            return 1;
        }
        float fA = a(rotationOptions, gVar, encodedImage);
        int iF = encodedImage.M() == b.f16848b ? f(fA) : e(fA);
        int iMax = Math.max(encodedImage.getHeight(), encodedImage.getWidth());
        float f10 = gVar != null ? gVar.f28062c : i10;
        while (iMax / iF > f10) {
            iF = encodedImage.M() == b.f16848b ? iF * 2 : iF + 1;
        }
        return iF;
    }

    public static final int c(com.facebook.imagepipeline.image.h encodedImage, int i10, int i11) {
        q.g(encodedImage, "encodedImage");
        int iY = encodedImage.Y();
        while ((((encodedImage.getWidth() * encodedImage.getHeight()) * i10) / iY) / iY > i11) {
            iY *= 2;
        }
        return iY;
    }

    private final int d(h hVar, com.facebook.imagepipeline.image.h hVar2) {
        if (!hVar.h()) {
            return 0;
        }
        int iH0 = hVar2.H0();
        if (iH0 == 0 || iH0 == 90 || iH0 == 180 || iH0 == 270) {
            return iH0;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final int e(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            double d10 = i10;
            if ((1.0d / d10) + ((1.0d / (Math.pow(d10, 2.0d) - d10)) * ((double) 0.33333334f)) <= f10) {
                return i10 - 1;
            }
            i10++;
        }
    }

    public static final int f(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            int i11 = i10 * 2;
            double d10 = 1.0d / ((double) i11);
            if (d10 + (((double) 0.33333334f) * d10) <= f10) {
                return i10;
            }
            i10 = i11;
        }
    }
}
