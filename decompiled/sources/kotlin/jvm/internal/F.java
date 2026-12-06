package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F extends AbstractC2183e implements Pb.i {
    private final boolean syntheticJavaProperty;

    public F(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.AbstractC2183e
    public Pb.b compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F) {
            F f10 = (F) obj;
            return getOwner().equals(f10.getOwner()) && getName().equals(f10.getName()) && getSignature().equals(f10.getSignature()) && q.b(getBoundReceiver(), f10.getBoundReceiver());
        }
        if (obj instanceof Pb.i) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // Pb.i
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // Pb.i
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        Pb.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC2183e
    public Pb.i getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (Pb.i) super.getReflected();
    }
}
