package com.bumptech.glide;

import E2.s;
import E2.t;
import E2.u;
import E2.w;
import E2.x;
import H2.C;
import H2.C0772a;
import H2.C0773b;
import H2.C0774c;
import H2.C0780i;
import H2.C0782k;
import H2.E;
import H2.G;
import H2.H;
import H2.J;
import H2.L;
import H2.o;
import H2.v;
import H2.y;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class k {

    class a implements S2.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f19037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f19038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f19039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ N2.a f19040d;

        a(c cVar, List list, N2.a aVar) {
            this.f19038b = cVar;
            this.f19039c = list;
            this.f19040d = aVar;
        }

        @Override // S2.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j get() {
            if (this.f19037a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            O1.a.c("Glide registry");
            this.f19037a = true;
            try {
                return k.a(this.f19038b, this.f19039c, this.f19040d);
            } finally {
                this.f19037a = false;
                O1.a.f();
            }
        }
    }

    static j a(c cVar, List list, N2.a aVar) {
        B2.d dVarH = cVar.h();
        B2.b bVarG = cVar.g();
        Context applicationContext = cVar.k().getApplicationContext();
        f fVarG = cVar.k().g();
        j jVar = new j();
        b(applicationContext, jVar, dVarH, bVarG, fVarG);
        c(applicationContext, cVar, jVar, list, aVar);
        return jVar;
    }

    private static void b(Context context, j jVar, B2.d dVar, B2.b bVar, f fVar) {
        p323y2.k c0780i;
        p323y2.k h10;
        j jVar2;
        jVar.r(new o());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 27) {
            jVar.r(new y());
        }
        Resources resources = context.getResources();
        List listG = jVar.g();
        L2.a aVar = new L2.a(context, listG, dVar, bVar);
        p323y2.k kVarM = L.m(dVar);
        v vVar = new v(jVar.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (i10 < 28 || !fVar.a(d.b.class)) {
            c0780i = new C0780i(vVar);
            h10 = new H(vVar, bVar);
        } else {
            h10 = new C();
            c0780i = new C0782k();
        }
        if (i10 >= 28) {
            jVar.e("Animation", InputStream.class, Drawable.class, J2.h.f(listG, bVar));
            jVar.e("Animation", ByteBuffer.class, Drawable.class, J2.h.a(listG, bVar));
        }
        J2.m mVar = new J2.m(context);
        C0774c c0774c = new C0774c(bVar);
        M2.a aVar2 = new M2.a();
        M2.d dVar2 = new M2.d();
        ContentResolver contentResolver = context.getContentResolver();
        jVar.c(ByteBuffer.class, new E2.c()).c(InputStream.class, new u(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, c0780i).e("Bitmap", InputStream.class, Bitmap.class, h10);
        if (ParcelFileDescriptorRewinder.c()) {
            jVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new E(vVar));
        }
        jVar.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, L.c(dVar));
        jVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, kVarM).a(Bitmap.class, Bitmap.class, w.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new J()).d(Bitmap.class, c0774c).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0772a(resources, c0780i)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0772a(resources, h10)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C0772a(resources, kVarM)).d(BitmapDrawable.class, new C0773b(dVar, c0774c)).e("Animation", InputStream.class, L2.c.class, new L2.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, L2.c.class, aVar).d(L2.c.class, new L2.d()).a(p271u2.a.class, p271u2.a.class, w.a.a()).e("Bitmap", p271u2.a.class, Bitmap.class, new L2.h(dVar)).b(Uri.class, Drawable.class, mVar).b(Uri.class, Bitmap.class, new G(mVar, dVar)).s(new I2.a.C0078a()).a(File.class, ByteBuffer.class, new E2.d.b()).a(File.class, InputStream.class, new E2.g.e()).b(File.class, File.class, new K2.a()).a(File.class, ParcelFileDescriptor.class, new E2.g.b()).a(File.class, File.class, w.a.a()).s(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            jVar2 = jVar;
            jVar2.s(new ParcelFileDescriptorRewinder.a());
        } else {
            jVar2 = jVar;
        }
        E2.o oVarG = E2.f.g(context);
        E2.o oVarC = E2.f.c(context);
        E2.o oVarE = E2.f.e(context);
        Class cls = Integer.TYPE;
        jVar2.a(cls, InputStream.class, oVarG).a(Integer.class, InputStream.class, oVarG).a(cls, AssetFileDescriptor.class, oVarC).a(Integer.class, AssetFileDescriptor.class, oVarC).a(cls, Drawable.class, oVarE).a(Integer.class, Drawable.class, oVarE).a(Uri.class, InputStream.class, t.f(context)).a(Uri.class, AssetFileDescriptor.class, t.e(context));
        s.c cVar = new s.c(resources);
        s.a aVar3 = new s.a(resources);
        s.b bVar2 = new s.b(resources);
        jVar2.a(Integer.class, Uri.class, cVar).a(cls, Uri.class, cVar).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, InputStream.class, bVar2).a(cls, InputStream.class, bVar2);
        jVar2.a(String.class, InputStream.class, new E2.e.c()).a(Uri.class, InputStream.class, new E2.e.c()).a(String.class, InputStream.class, new E2.v.c()).a(String.class, ParcelFileDescriptor.class, new E2.v.b()).a(String.class, AssetFileDescriptor.class, new E2.v.a()).a(Uri.class, InputStream.class, new E2.a.c(context.getAssets())).a(Uri.class, AssetFileDescriptor.class, new E2.a.b(context.getAssets())).a(Uri.class, InputStream.class, new F2.b.a(context)).a(Uri.class, InputStream.class, new F2.c.a(context));
        if (i10 >= 29) {
            jVar2.a(Uri.class, InputStream.class, new F2.d.c(context));
            jVar2.a(Uri.class, ParcelFileDescriptor.class, new F2.d.b(context));
        }
        jVar2.a(Uri.class, InputStream.class, new x.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new x.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new x.a(contentResolver)).a(Uri.class, InputStream.class, new E2.y.a()).a(URL.class, InputStream.class, new F2.g.a()).a(Uri.class, File.class, new E2.l.a(context)).a(E2.h.class, InputStream.class, new F2.a.C0053a()).a(byte[].class, ByteBuffer.class, new E2.b.a()).a(byte[].class, InputStream.class, new E2.b.d()).a(Uri.class, Uri.class, w.a.a()).a(Drawable.class, Drawable.class, w.a.a()).b(Drawable.class, Drawable.class, new J2.n()).t(Bitmap.class, BitmapDrawable.class, new M2.b(resources)).t(Bitmap.class, byte[].class, aVar2).t(Drawable.class, byte[].class, new M2.c(dVar, aVar2, dVar2)).t(L2.c.class, byte[].class, dVar2);
        p323y2.k kVarD = L.d(dVar);
        jVar2.b(ByteBuffer.class, Bitmap.class, kVarD);
        jVar2.b(ByteBuffer.class, BitmapDrawable.class, new C0772a(resources, kVarD));
    }

    private static void c(Context context, c cVar, j jVar, List list, N2.a aVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            N2.b bVar = (N2.b) it.next();
            try {
                bVar.b(context, cVar, jVar);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e10);
            }
        }
        if (aVar != null) {
            aVar.registerComponents(context, cVar, jVar);
        }
    }

    static S2.f.b d(c cVar, List list, N2.a aVar) {
        return new a(cVar, list, aVar);
    }
}
