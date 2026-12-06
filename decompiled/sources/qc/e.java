package qc;

import Cc.AbstractC0722m;
import Cc.C0714e;
import Cc.V;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public class e extends AbstractC0722m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f34868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34869c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(V delegate, Function1 onException) {
        super(delegate);
        q.g(delegate, "delegate");
        q.g(onException, "onException");
        this.f34868b = onException;
    }

    @Override // Cc.AbstractC0722m, Cc.V
    public void J0(C0714e source, long j10) throws EOFException {
        q.g(source, "source");
        if (this.f34869c) {
            source.skip(j10);
            return;
        }
        try {
            super.J0(source, j10);
        } catch (IOException e10) {
            this.f34869c = true;
            this.f34868b.invoke(e10);
        }
    }

    @Override // Cc.AbstractC0722m, Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34869c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f34869c = true;
            this.f34868b.invoke(e10);
        }
    }

    @Override // Cc.AbstractC0722m, Cc.V, java.io.Flushable
    public void flush() {
        if (this.f34869c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f34869c = true;
            this.f34868b.invoke(e10);
        }
    }
}
