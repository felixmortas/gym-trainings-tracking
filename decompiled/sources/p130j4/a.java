package p130j4;

import com.facebook.imagepipeline.image.h;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f30512a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, h encodedImage) {
        super(str);
        q.g(encodedImage, "encodedImage");
        this.f30512a = encodedImage;
    }

    public final h a() {
        return this.f30512a;
    }
}
