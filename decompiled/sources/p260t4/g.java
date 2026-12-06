package p260t4;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f35931a = new g();

    private g() {
    }

    public static final int a(InputStream stream, int i10, boolean z10) throws IOException {
        int i11;
        q.g(stream, "stream");
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = stream.read();
            if (i14 == -1) {
                throw new IOException("no more bytes");
            }
            if (z10) {
                i11 = (i14 & SetSpanOperation.SPAN_MAX_PRIORITY) << (i13 * 8);
            } else {
                i12 <<= 8;
                i11 = i14 & SetSpanOperation.SPAN_MAX_PRIORITY;
            }
            i12 |= i11;
        }
        return i12;
    }
}
