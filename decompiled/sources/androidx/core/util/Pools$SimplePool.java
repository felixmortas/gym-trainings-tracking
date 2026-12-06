package androidx.core.util;

import L.e;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f12889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12890b;

    public Pools$SimplePool(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12889a = new Object[i10];
    }

    private final boolean a(Object obj) {
        int i10 = this.f12890b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f12889a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // L.e
    public Object acquire() {
        int i10 = this.f12890b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f12889a[i11];
        q.e(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f12889a[i11] = null;
        this.f12890b--;
        return obj;
    }

    @Override // L.e
    public boolean release(Object instance) {
        q.g(instance, "instance");
        if (a(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f12890b;
        Object[] objArr = this.f12889a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f12890b = i10 + 1;
        return true;
    }
}
