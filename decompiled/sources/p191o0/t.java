package p191o0;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import p152l0.C2203j;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static void a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void b(MediaFormat mediaFormat, C2203j c2203j) {
        if (c2203j != null) {
            d(mediaFormat, "color-transfer", c2203j.f31324c);
            d(mediaFormat, "color-standard", c2203j.f31322a);
            d(mediaFormat, "color-range", c2203j.f31323b);
            a(mediaFormat, "hdr-static-info", c2203j.f31325d);
        }
    }

    public static void c(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    public static void d(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    public static void e(MediaFormat mediaFormat, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer("csd-" + i10, ByteBuffer.wrap((byte[]) list.get(i10)));
        }
    }
}
