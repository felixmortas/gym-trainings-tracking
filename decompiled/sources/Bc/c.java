package Bc;

import Cc.C0714e;
import Cc.C0726q;
import Cc.X;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0714e f787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0726q f789d;

    public c(boolean z10) {
        this.f786a = z10;
        C0714e c0714e = new C0714e();
        this.f787b = c0714e;
        Inflater inflater = new Inflater(true);
        this.f788c = inflater;
        this.f789d = new C0726q((X) c0714e, inflater);
    }

    public final void a(C0714e buffer) throws IOException {
        q.g(buffer, "buffer");
        if (this.f787b.W0() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f786a) {
            this.f788c.reset();
        }
        this.f787b.z0(buffer);
        this.f787b.z(65535);
        long bytesRead = this.f788c.getBytesRead() + this.f787b.W0();
        do {
            this.f789d.a(buffer, Long.MAX_VALUE);
        } while (this.f788c.getBytesRead() < bytesRead);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f789d.close();
    }
}
