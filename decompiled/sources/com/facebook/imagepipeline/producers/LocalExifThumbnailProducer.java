package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.soloader.InterfaceC1505g;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class LocalExifThumbnailProducer implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p324y3.i f19738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f19739c;

    @InterfaceC1505g
    private class Api24Utils {
        ExifInterface a(FileDescriptor fileDescriptor) {
            return new ExifInterface(fileDescriptor);
        }

        private Api24Utils() {
        }
    }

    class a extends m0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f19741f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1406n interfaceC1406n, g0 g0Var, e0 e0Var, String str, com.facebook.imagepipeline.request.b bVar) {
            super(interfaceC1406n, g0Var, e0Var, str);
            this.f19741f = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.imagepipeline.image.h hVar) {
            com.facebook.imagepipeline.image.h.d(hVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(com.facebook.imagepipeline.image.h hVar) {
            return p285v3.g.of("createdThumbnail", Boolean.toString(hVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public com.facebook.imagepipeline.image.h c() {
            ExifInterface exifInterfaceG = LocalExifThumbnailProducer.this.g(this.f19741f.getSourceUri());
            if (exifInterfaceG == null || !exifInterfaceG.hasThumbnail()) {
                return null;
            }
            return LocalExifThumbnailProducer.this.e(LocalExifThumbnailProducer.this.f19738b.d((byte[]) p285v3.k.g(exifInterfaceG.getThumbnail())), exifInterfaceG);
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f19743a;

        b(m0 m0Var) {
            this.f19743a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19743a.a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, p324y3.i iVar, ContentResolver contentResolver) {
        this.f19737a = executor;
        this.f19738b = iVar;
        this.f19739c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.imagepipeline.image.h e(p324y3.h hVar, ExifInterface exifInterface) {
        Pair pairD = p260t4.c.d(new p324y3.j(hVar));
        int iH = h(exifInterface);
        int iIntValue = pairD != null ? ((Integer) pairD.first).intValue() : -1;
        int iIntValue2 = pairD != null ? ((Integer) pairD.second).intValue() : -1;
        p337z3.a aVarD0 = p337z3.a.d0(hVar);
        try {
            com.facebook.imagepipeline.image.h hVar2 = new com.facebook.imagepipeline.image.h(aVarD0);
            p337z3.a.o(aVarD0);
            hVar2.p1(p019b4.b.f16848b);
            hVar2.q1(iH);
            hVar2.t1(iIntValue);
            hVar2.o1(iIntValue2);
            return hVar2;
        } catch (Throwable th) {
            p337z3.a.o(aVarD0);
            throw th;
        }
    }

    private int h(ExifInterface exifInterface) {
        return p260t4.f.a(Integer.parseInt((String) p285v3.k.g(exifInterface.getAttribute("Orientation"))));
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        e0Var.j("local", "exif");
        a aVar = new a(interfaceC1406n, g0VarV, e0Var, "LocalExifThumbnailProducer", bVarV);
        e0Var.d(new b(aVar));
        this.f19737a.execute(aVar);
    }

    @Override // com.facebook.imagepipeline.producers.u0
    public boolean b(p075f4.g gVar) {
        return v0.b(512, 512, gVar);
    }

    boolean f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    ExifInterface g(Uri uri) {
        String strE = D3.f.e(this.f19739c, uri);
        if (strE == null) {
            return null;
        }
        try {
            if (f(strE)) {
                return new ExifInterface(strE);
            }
            AssetFileDescriptor assetFileDescriptorA = D3.f.a(this.f19739c, uri);
            if (assetFileDescriptorA != null) {
                ExifInterface exifInterfaceA = new Api24Utils().a(assetFileDescriptorA.getFileDescriptor());
                assetFileDescriptorA.close();
                return exifInterfaceA;
            }
            return null;
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            p298w3.a.i(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
    }
}
