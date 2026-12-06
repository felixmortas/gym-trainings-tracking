package p113i0;

import Ib.a;
import androidx.lifecycle.L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f29440a = new ArrayList();

    public final void a(Pb.c clazz, Function1 initializer) {
        q.g(clazz, "clazz");
        q.g(initializer, "initializer");
        this.f29440a.add(new f(a.a(clazz), initializer));
    }

    public final L.b b() {
        f[] fVarArr = (f[]) this.f29440a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
