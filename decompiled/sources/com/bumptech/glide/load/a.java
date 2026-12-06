package com.bumptech.glide.load;

import H2.F;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a, reason: collision with other inner class name */
    class C0344a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f19045a;

        C0344a(InputStream inputStream) {
            this.f19045a = inputStream;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.d(this.f19045a);
            } finally {
                this.f19045a.reset();
            }
        }
    }

    class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f19046a;

        b(ByteBuffer byteBuffer) {
            this.f19046a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.b(this.f19046a);
            } finally {
                S2.a.d(this.f19046a);
            }
        }
    }

    class c implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f19047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B2.b f19048b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, B2.b bVar) {
            this.f19047a = parcelFileDescriptorRewinder;
            this.f19048b = bVar;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
            F f10 = null;
            try {
                F f11 = new F(new FileInputStream(this.f19047a.a().getFileDescriptor()), this.f19048b);
                try {
                    ImageHeaderParser.ImageType imageTypeD = imageHeaderParser.d(f11);
                    f11.d();
                    this.f19047a.a();
                    return imageTypeD;
                } catch (Throwable th) {
                    th = th;
                    f10 = f11;
                    if (f10 != null) {
                        f10.d();
                    }
                    this.f19047a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f19049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B2.b f19050b;

        d(ByteBuffer byteBuffer, B2.b bVar) {
            this.f19049a = byteBuffer;
            this.f19050b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.a(this.f19049a, this.f19050b);
            } finally {
                S2.a.d(this.f19049a);
            }
        }
    }

    class e implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f19051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B2.b f19052b;

        e(InputStream inputStream, B2.b bVar) {
            this.f19051a = inputStream;
            this.f19052b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.c(this.f19051a, this.f19052b);
            } finally {
                this.f19051a.reset();
            }
        }
    }

    class f implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f19053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B2.b f19054b;

        f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, B2.b bVar) {
            this.f19053a = parcelFileDescriptorRewinder;
            this.f19054b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
            F f10 = null;
            try {
                F f11 = new F(new FileInputStream(this.f19053a.a().getFileDescriptor()), this.f19054b);
                try {
                    int iC = imageHeaderParser.c(f11, this.f19054b);
                    f11.d();
                    this.f19053a.a();
                    return iC;
                } catch (Throwable th) {
                    th = th;
                    f10 = f11;
                    if (f10 != null) {
                        f10.d();
                    }
                    this.f19053a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private interface g {
        int a(ImageHeaderParser imageHeaderParser);
    }

    private interface h {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser);
    }

    public static int a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, B2.b bVar) {
        return d(list, new f(parcelFileDescriptorRewinder, bVar));
    }

    public static int b(List list, InputStream inputStream, B2.b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new F(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return d(list, new e(inputStream, bVar));
    }

    public static int c(List list, ByteBuffer byteBuffer, B2.b bVar) {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new d(byteBuffer, bVar));
    }

    private static int d(List list, g gVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iA = gVar.a((ImageHeaderParser) list.get(i10));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, B2.b bVar) {
        return h(list, new c(parcelFileDescriptorRewinder, bVar));
    }

    public static ImageHeaderParser.ImageType f(List list, InputStream inputStream, B2.b bVar) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new F(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return h(list, new C0344a(inputStream));
    }

    public static ImageHeaderParser.ImageType g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : h(list, new b(byteBuffer));
    }

    private static ImageHeaderParser.ImageType h(List list, h hVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageHeaderParser.ImageType imageTypeA = hVar.a((ImageHeaderParser) list.get(i10));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
