package p113i0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f29437a = new LinkedHashMap();

    /* JADX INFO: renamed from: i0.a$a, reason: collision with other inner class name */
    public static final class C0554a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0554a f29438b = new C0554a();

        private C0554a() {
        }

        @Override // p113i0.a
        public Object a(b key) {
            q.g(key, "key");
            return null;
        }
    }

    public interface b {
    }

    public abstract Object a(b bVar);

    public final Map b() {
        return this.f29437a;
    }
}
