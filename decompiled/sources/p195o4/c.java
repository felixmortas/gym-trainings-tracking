package p195o4;

import L.e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.jvm.internal.q;
import p182n4.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f33356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i bitmapPool, e decodeBuffers, f platformDecoderOptions) {
        super(bitmapPool, decodeBuffers, platformDecoderOptions);
        q.g(bitmapPool, "bitmapPool");
        q.g(decodeBuffers, "decodeBuffers");
        q.g(platformDecoderOptions, "platformDecoderOptions");
        this.f33356h = platformDecoderOptions;
    }

    @Override // p195o4.b
    public int d(int i10, int i11, BitmapFactory.Options options) {
        q.g(options, "options");
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return p260t4.c.i(i10, i11, config);
    }
}
