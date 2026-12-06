package H2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface B {

    public static final class b implements B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f3361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B2.b f3362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f3363c;

        b(InputStream inputStream, List list, B2.b bVar) {
            this.f3362b = (B2.b) S2.k.d(bVar);
            this.f3363c = (List) S2.k.d(list);
            this.f3361a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // H2.B
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f3361a.a(), null, options);
        }

        @Override // H2.B
        public void b() {
            this.f3361a.c();
        }

        @Override // H2.B
        public int c() {
            return com.bumptech.glide.load.a.b(this.f3363c, this.f3361a.a(), this.f3362b);
        }

        @Override // H2.B
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.f3363c, this.f3361a.a(), this.f3362b);
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();

    public static final class a implements B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f3359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B2.b f3360c;

        a(ByteBuffer byteBuffer, List list, B2.b bVar) {
            this.f3358a = byteBuffer;
            this.f3359b = list;
            this.f3360c = bVar;
        }

        private InputStream e() {
            return S2.a.g(S2.a.d(this.f3358a));
        }

        @Override // H2.B
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // H2.B
        public int c() {
            return com.bumptech.glide.load.a.c(this.f3359b, S2.a.d(this.f3358a), this.f3360c);
        }

        @Override // H2.B
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.f3359b, S2.a.d(this.f3358a));
        }

        @Override // H2.B
        public void b() {
        }
    }

    public static final class c implements B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B2.b f3364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f3365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f3366c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, B2.b bVar) {
            this.f3364a = (B2.b) S2.k.d(bVar);
            this.f3365b = (List) S2.k.d(list);
            this.f3366c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // H2.B
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f3366c.a().getFileDescriptor(), null, options);
        }

        @Override // H2.B
        public int c() {
            return com.bumptech.glide.load.a.a(this.f3365b, this.f3366c, this.f3364a);
        }

        @Override // H2.B
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.f3365b, this.f3366c, this.f3364a);
        }

        @Override // H2.B
        public void b() {
        }
    }
}
