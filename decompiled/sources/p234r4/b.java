package p234r4;

import java.util.Arrays;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35115a;

    public b(int i10) {
        this.f35115a = i10;
    }

    public final int a() {
        return this.f35115a;
    }

    public String toString() {
        N n10 = N.f30998a;
        String str = String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f35115a)}, 1));
        q.f(str, "format(...)");
        return str;
    }
}
