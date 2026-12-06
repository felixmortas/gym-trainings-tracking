package Vb;

import Tb.AbstractC0935j0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class l {
    public static final void a(s sVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = AbstractC0935j0.a("Channel was consumed, consumer had failed", th);
            }
        }
        sVar.a(cancellationExceptionA);
    }
}
