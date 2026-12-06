package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class S implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f19749b;

    class a extends m0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g0 f19750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e0 f19751g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f19752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f19753i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1406n interfaceC1406n, g0 g0Var, e0 e0Var, String str, g0 g0Var2, e0 e0Var2, com.facebook.imagepipeline.request.b bVar, CancellationSignal cancellationSignal) {
            super(interfaceC1406n, g0Var, e0Var, str);
            this.f19750f = g0Var2;
            this.f19751g = e0Var2;
            this.f19752h = bVar;
            this.f19753i = cancellationSignal;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        protected void d() {
            super.d();
            this.f19753i.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        protected void e(Exception exc) {
            super.e(exc);
            this.f19750f.b(this.f19751g, "LocalThumbnailBitmapSdk29Producer", false);
            this.f19751g.j("local", "thumbnail_bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(p337z3.a aVar) {
            p337z3.a.o(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(p337z3.a aVar) {
            return p285v3.g.of("createdThumbnail", String.valueOf(aVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public p337z3.a c() throws IOException {
            String strE;
            Bitmap bitmapLoadThumbnail;
            Size size = new Size(this.f19752h.getPreferredWidth(), this.f19752h.getPreferredHeight());
            try {
                strE = S.this.e(this.f19752h);
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            if (strE != null) {
                bitmapLoadThumbnail = p311x3.a.c(p311x3.a.b(strE)) ? ThumbnailUtils.createVideoThumbnail(new File(strE), size, this.f19753i) : ThumbnailUtils.createImageThumbnail(new File(strE), size, this.f19753i);
            } else {
                bitmapLoadThumbnail = null;
            }
            if (bitmapLoadThumbnail == null) {
                bitmapLoadThumbnail = S.this.f19749b.loadThumbnail(this.f19752h.getSourceUri(), size, this.f19753i);
            }
            if (bitmapLoadThumbnail == null) {
                return null;
            }
            com.facebook.imagepipeline.image.e eVarR = com.facebook.imagepipeline.image.e.R(bitmapLoadThumbnail, p047d4.d.a(), com.facebook.imagepipeline.image.l.f19622d, 0);
            this.f19751g.putExtra("image_format", "thumbnail");
            eVarR.putExtras(this.f19751g.getExtras());
            return p337z3.a.d0(eVarR);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(p337z3.a aVar) {
            super.f(aVar);
            this.f19750f.b(this.f19751g, "LocalThumbnailBitmapSdk29Producer", aVar != null);
            this.f19751g.j("local", "thumbnail_bitmap");
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f19755a;

        b(m0 m0Var) {
            this.f19755a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19755a.a();
        }
    }

    public S(Executor executor, ContentResolver contentResolver) {
        this.f19748a = executor;
        this.f19749b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(com.facebook.imagepipeline.request.b bVar) {
        return D3.f.e(this.f19749b, bVar.getSourceUri());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        e0Var.j("local", "thumbnail_bitmap");
        a aVar = new a(interfaceC1406n, g0VarV, e0Var, "LocalThumbnailBitmapSdk29Producer", g0VarV, e0Var, bVarV, new CancellationSignal());
        e0Var.d(new b(aVar));
        this.f19748a.execute(aVar);
    }
}
