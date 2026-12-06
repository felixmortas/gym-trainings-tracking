package p230r0;

import K6.b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class s extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f34997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34998c;

    public s(k kVar, int i10, int i11) {
        super(b(i10, i11));
        this.f34997b = kVar;
        this.f34998c = i11;
    }

    private static int b(int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            return 2001;
        }
        return i10;
    }

    public static s c(IOException iOException, k kVar, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !b.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new q(iOException, kVar) : new s(iOException, kVar, i11, i10);
    }

    public s(String str, k kVar, int i10, int i11) {
        super(str, b(i10, i11));
        this.f34997b = kVar;
        this.f34998c = i11;
    }

    public s(IOException iOException, k kVar, int i10, int i11) {
        super(iOException, b(i10, i11));
        this.f34997b = kVar;
        this.f34998c = i11;
    }

    public s(String str, IOException iOException, k kVar, int i10, int i11) {
        super(str, iOException, b(i10, i11));
        this.f34997b = kVar;
        this.f34998c = i11;
    }
}
