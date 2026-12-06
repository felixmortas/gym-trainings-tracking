package Tb;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Tb.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0958v0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0956u0 f7775a;

    public C0958v0(String str, Throwable th, InterfaceC0956u0 interfaceC0956u0) {
        super(str);
        this.f7775a = interfaceC0956u0;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0958v0)) {
            return false;
        }
        C0958v0 c0958v0 = (C0958v0) obj;
        return kotlin.jvm.internal.q.b(c0958v0.getMessage(), getMessage()) && kotlin.jvm.internal.q.b(c0958v0.f7775a, this.f7775a) && kotlin.jvm.internal.q.b(c0958v0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.q.d(message);
        int iHashCode = ((message.hashCode() * 31) + this.f7775a.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f7775a;
    }
}
