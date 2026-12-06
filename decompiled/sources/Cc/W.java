package Cc;

import io.sentry.ProfilingTraceData;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class W extends C0712c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Socket f1412o;

    public W(Socket socket) {
        kotlin.jvm.internal.q.g(socket, "socket");
        this.f1412o = socket;
    }

    @Override // Cc.C0712c
    protected void B() {
        try {
            this.f1412o.close();
        } catch (AssertionError e10) {
            if (!H.e(e10)) {
                throw e10;
            }
            I.f1374a.log(Level.WARNING, "Failed to close timed out socket " + this.f1412o, (Throwable) e10);
        } catch (Exception e11) {
            I.f1374a.log(Level.WARNING, "Failed to close timed out socket " + this.f1412o, (Throwable) e11);
        }
    }

    @Override // Cc.C0712c
    protected IOException x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
