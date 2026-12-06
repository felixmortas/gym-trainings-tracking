package E0;

import android.media.MediaCodec;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class l extends p269u0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f1757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1759c;

    public l(Throwable th, m mVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decoder failed: ");
        sb2.append(mVar == null ? null : mVar.f1760a);
        super(sb2.toString(), th);
        this.f1757a = mVar;
        int i10 = N.f33109a;
        String strA = i10 >= 21 ? a(th) : null;
        this.f1758b = strA;
        this.f1759c = i10 >= 23 ? b(th) : N.e0(strA);
    }

    private static String a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    private static int b(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
