package p113i0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f29442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f29443b;

    public f(Class clazz, Function1 initializer) {
        q.g(clazz, "clazz");
        q.g(initializer, "initializer");
        this.f29442a = clazz;
        this.f29443b = initializer;
    }

    public final Class a() {
        return this.f29442a;
    }

    public final Function1 b() {
        return this.f29443b;
    }
}
