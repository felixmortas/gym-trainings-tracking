package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Tb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0916a extends C0 implements InterfaceC0956u0, Ab.d, J {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ab.g f7721c;

    public AbstractC0916a(Ab.g gVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            T((InterfaceC0956u0) gVar.d(InterfaceC0956u0.f7773N));
        }
        this.f7721c = gVar.i0(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Tb.C0
    public String C() {
        return N.a(this) + " was cancelled";
    }

    protected void H0(Object obj) {
        t(obj);
    }

    public final void K0(L l10, Object obj, Function2 function2) {
        l10.b(function2, obj, this);
    }

    @Override // Tb.C0
    public final void S(Throwable th) {
        I.a(this.f7721c, th);
    }

    @Override // Tb.J
    public Ab.g X() {
        return this.f7721c;
    }

    @Override // Tb.C0, Tb.InterfaceC0956u0
    public boolean b() {
        return super.b();
    }

    @Override // Ab.d
    public final Ab.g getContext() {
        return this.f7721c;
    }

    @Override // Tb.C0
    public String l0() {
        String strB = F.b(this.f7721c);
        if (strB == null) {
            return super.l0();
        }
        return '\"' + strB + "\":" + super.l0();
    }

    @Override // Tb.C0
    protected final void q0(Object obj) {
        if (!(obj instanceof A)) {
            J0(obj);
        } else {
            A a10 = (A) obj;
            I0(a10.f7657a, a10.a());
        }
    }

    @Override // Ab.d
    public final void resumeWith(Object obj) {
        Object objH0 = h0(E.d(obj, null, 1, null));
        if (objH0 == D0.f7675b) {
            return;
        }
        H0(objH0);
    }

    protected void J0(Object obj) {
    }

    protected void I0(Throwable th, boolean z10) {
    }
}
