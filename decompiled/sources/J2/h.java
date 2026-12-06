package J2;

import A2.v;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.b f4142b;

    private static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f4143a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f4143a = animatedImageDrawable;
        }

        @Override // A2.v
        public int a() {
            return this.f4143a.getIntrinsicWidth() * this.f4143a.getIntrinsicHeight() * S2.l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // A2.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f4143a;
        }

        @Override // A2.v
        public Class c() {
            return Drawable.class;
        }

        @Override // A2.v
        public void recycle() {
            this.f4143a.stop();
            this.f4143a.clearAnimationCallbacks();
        }
    }

    private static final class b implements p323y2.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f4144a;

        b(h hVar) {
            this.f4144a = hVar;
        }

        @Override // p323y2.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v b(ByteBuffer byteBuffer, int i10, int i11, p323y2.i iVar) {
            return this.f4144a.b(ImageDecoder.createSource(byteBuffer), i10, i11, iVar);
        }

        @Override // p323y2.k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ByteBuffer byteBuffer, p323y2.i iVar) {
            return this.f4144a.d(byteBuffer);
        }
    }

    private static final class c implements p323y2.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f4145a;

        c(h hVar) {
            this.f4145a = hVar;
        }

        @Override // p323y2.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v b(InputStream inputStream, int i10, int i11, p323y2.i iVar) {
            return this.f4145a.b(ImageDecoder.createSource(S2.a.b(inputStream)), i10, i11, iVar);
        }

        @Override // p323y2.k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(InputStream inputStream, p323y2.i iVar) {
            return this.f4145a.c(inputStream);
        }
    }

    private h(List list, B2.b bVar) {
        this.f4141a = list;
        this.f4142b = bVar;
    }

    public static p323y2.k a(List list, B2.b bVar) {
        return new b(new h(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static p323y2.k f(List list, B2.b bVar) {
        return new c(new h(list, bVar));
    }

    v b(ImageDecoder.Source source, int i10, int i11, p323y2.i iVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new G2.l(i10, i11, iVar));
        if (J2.b.a(drawableDecodeDrawable)) {
            return new a(J2.c.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.f4141a, inputStream, this.f4142b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.f4141a, byteBuffer));
    }
}
