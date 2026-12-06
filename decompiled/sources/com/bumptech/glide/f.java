package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18986a;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f18987a = new HashMap();

        a() {
        }

        f b() {
            return new f(this);
        }
    }

    f(a aVar) {
        this.f18986a = Collections.unmodifiableMap(new HashMap(aVar.f18987a));
    }

    public boolean a(Class cls) {
        return this.f18986a.containsKey(cls);
    }
}
