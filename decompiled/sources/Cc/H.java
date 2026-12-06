package Cc;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H {
    public static final V a(File file) {
        return I.b(file);
    }

    public static final V b() {
        return J.a();
    }

    public static final InterfaceC0715f c(V v10) {
        return J.b(v10);
    }

    public static final InterfaceC0716g d(X x10) {
        return J.c(x10);
    }

    public static final boolean e(AssertionError assertionError) {
        return I.c(assertionError);
    }

    public static final V f(File file) {
        return I.d(file);
    }

    public static final V g(File file, boolean z10) {
        return I.e(file, z10);
    }

    public static final V h(OutputStream outputStream) {
        return I.f(outputStream);
    }

    public static final V i(Socket socket) {
        return I.g(socket);
    }

    public static final X k(File file) {
        return I.i(file);
    }

    public static final X l(InputStream inputStream) {
        return I.j(inputStream);
    }

    public static final X m(Socket socket) {
        return I.k(socket);
    }
}
