package Xb;

import Wb.InterfaceC1025e;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC1025e f9549a;

    public a(InterfaceC1025e interfaceC1025e) {
        super("Flow was aborted, no more elements needed");
        this.f9549a = interfaceC1025e;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
