package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2183e implements Pb.b, Serializable {
    public static final Object NO_RECEIVER = a.f31003a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient Pb.b reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.e$a */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f31003a = new a();

        private a() {
        }

        private Object readResolve() {
            return f31003a;
        }
    }

    protected AbstractC2183e(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }

    @Override // Pb.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // Pb.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public Pb.b compute() {
        Pb.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        Pb.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    protected abstract Pb.b computeReflected();

    @Override // Pb.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // Pb.b
    public String getName() {
        return this.name;
    }

    public Pb.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? K.c(cls) : K.b(cls);
    }

    @Override // Pb.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected Pb.b getReflected() {
        Pb.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new Ib.b();
    }

    @Override // Pb.b
    public Pb.m getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // Pb.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // Pb.b
    public Pb.n getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // Pb.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // Pb.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // Pb.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // Pb.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
