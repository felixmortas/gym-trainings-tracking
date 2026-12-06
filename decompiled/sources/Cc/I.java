package Cc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f1374a = Logger.getLogger("okio.Okio");

    public static final V b(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        return H.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        kotlin.jvm.internal.q.g(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? Rb.m.N(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final V d(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        return h(file, false, 1, null);
    }

    public static final V e(File file, boolean z10) {
        kotlin.jvm.internal.q.g(file, "<this>");
        return H.h(new FileOutputStream(file, z10));
    }

    public static final V f(OutputStream outputStream) {
        kotlin.jvm.internal.q.g(outputStream, "<this>");
        return new L(outputStream, new Y());
    }

    public static final V g(Socket socket) throws IOException {
        kotlin.jvm.internal.q.g(socket, "<this>");
        W w10 = new W(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.q.f(outputStream, "getOutputStream(...)");
        return w10.z(new L(outputStream, w10));
    }

    public static /* synthetic */ V h(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return H.g(file, z10);
    }

    public static final X i(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        return new r(new FileInputStream(file), Y.f1414e);
    }

    public static final X j(InputStream inputStream) {
        kotlin.jvm.internal.q.g(inputStream, "<this>");
        return new r(inputStream, new Y());
    }

    public static final X k(Socket socket) throws IOException {
        kotlin.jvm.internal.q.g(socket, "<this>");
        W w10 = new W(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.q.f(inputStream, "getInputStream(...)");
        return w10.A(new r(inputStream, w10));
    }
}
