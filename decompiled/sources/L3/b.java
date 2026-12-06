package L3;

import java.util.ArrayList;
import java.util.List;
import p285v3.n;
import p285v3.o;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p285v3.f f4482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f4483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f4484c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f4485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f4486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f4487c;

        static /* bridge */ /* synthetic */ W3.g c(a aVar) {
            aVar.getClass();
            return null;
        }

        public a e(p143k4.a aVar) {
            if (this.f4485a == null) {
                this.f4485a = new ArrayList();
            }
            this.f4485a.add(aVar);
            return this;
        }

        public b f() {
            return new b(this);
        }
    }

    public static a e() {
        return new a();
    }

    public p285v3.f a() {
        return this.f4482a;
    }

    public n b() {
        return this.f4484c;
    }

    public W3.g c() {
        return null;
    }

    public h d() {
        return this.f4483b;
    }

    private b(a aVar) {
        this.f4482a = aVar.f4485a != null ? p285v3.f.b(aVar.f4485a) : null;
        this.f4484c = aVar.f4486b != null ? aVar.f4486b : o.a(Boolean.FALSE);
        this.f4483b = aVar.f4487c;
        a.c(aVar);
    }
}
