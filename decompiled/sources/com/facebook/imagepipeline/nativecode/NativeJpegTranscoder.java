package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import com.facebook.imagepipeline.image.h;
import java.io.InputStream;
import java.io.OutputStream;
import p075f4.g;
import p234r4.e;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
@p285v3.d
public class NativeJpegTranscoder implements p234r4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19656c;

    public NativeJpegTranscoder(boolean z10, int i10, boolean z11, boolean z12) {
        this.f19654a = z10;
        this.f19655b = i10;
        this.f19656c = z11;
        if (z12) {
            d.a();
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(e.j(i10)));
        k.c((i11 == 8 && i10 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    public static void f(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(e.i(i10)));
        k.c((i11 == 8 && i10 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    @p285v3.d
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @p285v3.d
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @Override // p234r4.c
    public String a() {
        return "NativeJpegTranscoder";
    }

    @Override // p234r4.c
    public boolean b(h hVar, p075f4.h hVar2, g gVar) {
        if (hVar2 == null) {
            hVar2 = p075f4.h.c();
        }
        return e.f(hVar2, gVar, hVar, this.f19654a) < 8;
    }

    @Override // p234r4.c
    public boolean c(p019b4.c cVar) {
        return cVar == p019b4.b.f16848b;
    }

    @Override // p234r4.c
    public p234r4.b d(h hVar, OutputStream outputStream, p075f4.h hVar2, g gVar, p019b4.c cVar, Integer num, ColorSpace colorSpace) {
        if (num == null) {
            num = 85;
        }
        if (hVar2 == null) {
            hVar2 = p075f4.h.c();
        }
        int iB = p234r4.a.b(hVar2, gVar, hVar, this.f19655b);
        try {
            int iF = e.f(hVar2, gVar, hVar, this.f19654a);
            int iA = e.a(iB);
            if (this.f19656c) {
                iF = iA;
            }
            InputStream inputStreamV = hVar.V();
            if (e.f35117b.contains(Integer.valueOf(hVar.p0()))) {
                f((InputStream) k.h(inputStreamV, "Cannot transcode from null input stream!"), outputStream, e.d(hVar2, hVar), iF, num.intValue());
            } else {
                e((InputStream) k.h(inputStreamV, "Cannot transcode from null input stream!"), outputStream, e.e(hVar2, hVar), iF, num.intValue());
            }
            p285v3.b.b(inputStreamV);
            return new p234r4.b(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            p285v3.b.b(null);
            throw th;
        }
    }
}
