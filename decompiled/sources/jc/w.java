package jc;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f30626a = new LinkedHashMap();

    public final v a() {
        return new v(this.f30626a);
    }

    public final i b(String key, i element) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(element, "element");
        return (i) this.f30626a.put(key, element);
    }
}
