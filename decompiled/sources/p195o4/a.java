package p195o4;

import L.e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.jvm.internal.q;
import p182n4.i;
import p260t4.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i bitmapPool, e decodeBuffers, f platformDecoderOptions) {
        super(bitmapPool, decodeBuffers, platformDecoderOptions);
        q.g(bitmapPool, "bitmapPool");
        q.g(decodeBuffers, "decodeBuffers");
        q.g(platformDecoderOptions, "platformDecoderOptions");
    }

    @Override // p195o4.b
    public int d(int i10, int i11, BitmapFactory.Options options) {
        q.g(options, "options");
        Bitmap.Config config = options.inPreferredConfig;
        if (config != null) {
            return c.i(i10, i11, config);
        }
        throw new IllegalStateException("Required value was null.");
    }
}
