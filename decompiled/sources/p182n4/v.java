package p182n4;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f32542a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f32543b = new k();

    private Object b(Object obj) {
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            this.f32542a.remove(obj);
        }
        return obj;
    }

    @Override // p182n4.B
    public void c(Object obj) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f32542a.add(obj);
        }
        if (zAdd) {
            this.f32543b.e(a(obj), obj);
        }
    }

    @Override // p182n4.B
    public Object get(int i10) {
        return b(this.f32543b.a(i10));
    }

    @Override // p182n4.B
    public Object pop() {
        return b(this.f32543b.f());
    }
}
