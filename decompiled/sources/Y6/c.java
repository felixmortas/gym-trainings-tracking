package Y6;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9841b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f9843b = null;

        b(String str) {
            this.f9842a = str;
        }

        public c a() {
            return new c(this.f9842a, this.f9843b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f9843b)));
        }

        public b b(Annotation annotation) {
            if (this.f9843b == null) {
                this.f9843b = new HashMap();
            }
            this.f9843b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f9840a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f9841b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9840a.equals(cVar.f9840a) && this.f9841b.equals(cVar.f9841b);
    }

    public int hashCode() {
        return (this.f9840a.hashCode() * 31) + this.f9841b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f9840a + ", properties=" + this.f9841b.values() + "}";
    }

    private c(String str, Map map) {
        this.f9840a = str;
        this.f9841b = map;
    }
}
