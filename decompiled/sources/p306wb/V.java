package p306wb;

import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.q;
import p319xb.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class V {
    public static Set a(Set builder) {
        q.g(builder, "builder");
        return ((j) builder).c();
    }

    public static Set b() {
        return new j();
    }

    public static Set c(int i10) {
        return new j(i10);
    }

    public static Set d(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        q.f(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
