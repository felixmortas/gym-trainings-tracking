package Tb;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class I0 extends Ab.a implements InterfaceC0956u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I0 f7691b = new I0();

    private I0() {
        super(InterfaceC0956u0.f7773N);
    }

    @Override // Tb.InterfaceC0956u0
    public InterfaceC0917a0 M(Function1 function1) {
        return J0.f7692a;
    }

    @Override // Tb.InterfaceC0956u0
    public InterfaceC0951s W0(InterfaceC0955u interfaceC0955u) {
        return J0.f7692a;
    }

    @Override // Tb.InterfaceC0956u0
    public boolean b() {
        return true;
    }

    @Override // Tb.InterfaceC0956u0
    public Object d0(Ab.d dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // Tb.InterfaceC0956u0
    public InterfaceC0956u0 getParent() {
        return null;
    }

    @Override // Tb.InterfaceC0956u0
    public InterfaceC0917a0 k(boolean z10, boolean z11, Function1 function1) {
        return J0.f7692a;
    }

    @Override // Tb.InterfaceC0956u0
    public CancellationException o() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // Tb.InterfaceC0956u0
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // Tb.InterfaceC0956u0
    public void a(CancellationException cancellationException) {
    }
}
