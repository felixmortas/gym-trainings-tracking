package com.bumptech.glide.integration.webp;

import H2.C0772a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.d;
import com.bumptech.glide.j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p310x2.e;
import p310x2.f;
import p310x2.g;
import p310x2.k;
import p310x2.l;
import p310x2.m;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WebpGlideModule implements N2.b {
    @Override // N2.b
    public void a(Context context, d dVar) {
    }

    @Override // N2.b
    public void b(Context context, com.bumptech.glide.c cVar, j jVar) {
        Resources resources = context.getResources();
        B2.d dVarH = cVar.h();
        B2.b bVarG = cVar.g();
        k kVar = new k(jVar.g(), resources.getDisplayMetrics(), dVarH, bVarG);
        p310x2.a aVar = new p310x2.a(bVarG, dVarH);
        p310x2.c cVar2 = new p310x2.c(kVar);
        f fVar = new f(kVar, bVarG);
        p310x2.d dVar = new p310x2.d(context, bVarG, dVarH);
        jVar.q("Bitmap", ByteBuffer.class, Bitmap.class, cVar2).q("Bitmap", InputStream.class, Bitmap.class, fVar).q("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0772a(resources, cVar2)).q("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0772a(resources, fVar)).q("Bitmap", ByteBuffer.class, Bitmap.class, new p310x2.b(aVar)).q("Bitmap", InputStream.class, Bitmap.class, new e(aVar)).o(ByteBuffer.class, l.class, dVar).o(InputStream.class, l.class, new g(dVar, bVarG)).p(l.class, new m());
    }
}
