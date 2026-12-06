package p293vb;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: renamed from: vb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2329g implements Lazy, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36868a;

    public C2329g(Object obj) {
        this.f36868a = obj;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return this.f36868a;
    }

    @Override // kotlin.Lazy
    public boolean i() {
        return true;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
