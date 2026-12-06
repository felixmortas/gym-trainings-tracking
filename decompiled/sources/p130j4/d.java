package p130j4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p019b4.c;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f30520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f30521b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f30522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f30523b;

        public a c(c cVar, c.b bVar, c cVar2) {
            if (this.f30523b == null) {
                this.f30523b = new ArrayList();
            }
            this.f30523b.add(bVar);
            if (cVar2 != null) {
                e(cVar, cVar2);
            }
            return this;
        }

        public d d() {
            return new d(this);
        }

        public a e(c cVar, c cVar2) {
            if (this.f30522a == null) {
                this.f30522a = new HashMap();
            }
            this.f30522a.put(cVar, cVar2);
            return this;
        }
    }

    public Map a() {
        return this.f30520a;
    }

    public List b() {
        return this.f30521b;
    }

    private d(a aVar) {
        this.f30520a = aVar.f30522a;
        this.f30521b = aVar.f30523b;
    }
}
