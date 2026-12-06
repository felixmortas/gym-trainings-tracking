package R5;

import P5.C0838b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: R5.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0863p extends Q5.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6455b = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";

    public AbstractC0863p(String str) {
    }

    @Override // Q5.f
    public final C0838b blockingConnect() {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final void connect() {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final void disconnect() {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final boolean k() {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final void n(Q5.f.c cVar) {
        throw new UnsupportedOperationException(this.f6455b);
    }

    @Override // Q5.f
    public final void o(Q5.f.c cVar) {
        throw new UnsupportedOperationException(this.f6455b);
    }
}
