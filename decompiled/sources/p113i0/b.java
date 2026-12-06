package p113i0;

import androidx.lifecycle.I;
import androidx.lifecycle.L;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements L.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f[] f29439b;

    public b(f... initializers) {
        q.g(initializers, "initializers");
        this.f29439b = initializers;
    }

    @Override // androidx.lifecycle.L.b
    public I b(Class modelClass, a extras) {
        q.g(modelClass, "modelClass");
        q.g(extras, "extras");
        I i10 = null;
        for (f fVar : this.f29439b) {
            if (q.b(fVar.a(), modelClass)) {
                Object objInvoke = fVar.b().invoke(extras);
                i10 = objInvoke instanceof I ? (I) objInvoke : null;
            }
        }
        if (i10 != null) {
            return i10;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
