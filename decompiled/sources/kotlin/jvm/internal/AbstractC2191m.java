package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2191m extends AbstractC2183e implements InterfaceC2190l, Pb.e {
    private final int arity;
    private final int flags;

    public AbstractC2191m(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    protected Pb.b computeReflected() {
        return K.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2191m) {
            AbstractC2191m abstractC2191m = (AbstractC2191m) obj;
            return getName().equals(abstractC2191m.getName()) && getSignature().equals(abstractC2191m.getSignature()) && this.flags == abstractC2191m.flags && this.arity == abstractC2191m.arity && q.b(getBoundReceiver(), abstractC2191m.getBoundReceiver()) && q.b(getOwner(), abstractC2191m.getOwner());
        }
        if (obj instanceof Pb.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC2190l
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // Pb.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // Pb.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // Pb.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // Pb.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC2183e, Pb.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        Pb.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC2183e
    public Pb.e getReflected() {
        return (Pb.e) super.getReflected();
    }
}
