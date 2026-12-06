package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class T implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f19758b;

    class a extends m0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g0 f19759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e0 f19760g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f19761h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1406n interfaceC1406n, g0 g0Var, e0 e0Var, String str, g0 g0Var2, e0 e0Var2, com.facebook.imagepipeline.request.b bVar) {
            super(interfaceC1406n, g0Var, e0Var, str);
            this.f19759f = g0Var2;
            this.f19760g = e0Var2;
            this.f19761h = bVar;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        protected void e(Exception exc) {
            super.e(exc);
            this.f19759f.b(this.f19760g, "VideoThumbnailProducer", false);
            this.f19760g.j("local", RRWebVideoEvent.EVENT_TAG);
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
        public p337z3.a c() {
            String strI;
            try {
                strI = T.this.i(this.f19761h);
            } catch (IllegalArgumentException unused) {
                strI = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strI != null ? ThumbnailUtils.createVideoThumbnail(strI, T.g(this.f19761h)) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = T.h(T.this.f19758b, this.f19761h.getSourceUri());
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            com.facebook.imagepipeline.image.e eVarR = com.facebook.imagepipeline.image.e.R(bitmapCreateVideoThumbnail, p047d4.d.a(), com.facebook.imagepipeline.image.l.f19622d, 0);
            this.f19760g.putExtra("image_format", "thumbnail");
            eVarR.putExtras(this.f19760g.getExtras());
            return p337z3.a.d0(eVarR);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(p337z3.a aVar) {
            super.f(aVar);
            this.f19759f.b(this.f19760g, "VideoThumbnailProducer", aVar != null);
            this.f19760g.j("local", RRWebVideoEvent.EVENT_TAG);
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f19763a;

        b(m0 m0Var) {
            this.f19763a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19763a.a();
        }
    }

    public T(Executor executor, ContentResolver contentResolver) {
        this.f19757a = executor;
        this.f19758b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(com.facebook.imagepipeline.request.b bVar) {
        return (bVar.getPreferredWidth() > 96 || bVar.getPreferredHeight() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(ContentResolver contentResolver, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            p285v3.k.g(parcelFileDescriptorOpenFileDescriptor);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            return mediaMetadataRetriever.getFrameAtTime(-1L);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(com.facebook.imagepipeline.request.b bVar) {
        return D3.f.e(this.f19758b, bVar.getSourceUri());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        e0Var.j("local", RRWebVideoEvent.EVENT_TAG);
        a aVar = new a(interfaceC1406n, g0VarV, e0Var, "VideoThumbnailProducer", g0VarV, e0Var, bVarV);
        e0Var.d(new b(aVar));
        this.f19757a.execute(aVar);
    }
}
