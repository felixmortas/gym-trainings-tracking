package p012ab;

import Ya.f;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f10402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f10403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f10404c = new ArrayList();

    private static final class b {
        static /* synthetic */ Predicate a(b bVar) {
            throw null;
        }

        static /* synthetic */ Object b(b bVar) {
            throw null;
        }
    }

    private static class c implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f10405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f10406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f10407c;

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object apply(f fVar) {
            Object objApply;
            w wVar = this.f10405a;
            if (wVar != null && (objApply = wVar.apply(fVar)) != null) {
                return objApply;
            }
            Iterator it = this.f10407c.iterator();
            while (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                if (b.a(null).test(fVar)) {
                    return b.b(null);
                }
            }
            return this.f10406b;
        }

        public String toString() {
            StringJoiner stringJoiner = new StringJoiner(", ", "ScopeConfiguratorImpl{", "}");
            if (this.f10405a != null) {
                stringJoiner.add("baseScopeConfigurator=" + this.f10405a);
            }
            if (this.f10406b != null) {
                stringJoiner.add("defaultScopeConfig=" + this.f10406b);
            }
            stringJoiner.add("conditions=" + ((String) this.f10407c.stream().map(new Function() { // from class: ab.y
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    b.a(obj);
                    return Objects.toString(null);
                }
            }).collect(Collectors.joining(com.amazon.a.a.o.b.f.f17904a, "[", "]"))));
            return stringJoiner.toString();
        }

        private c(w wVar, Object obj, List list) {
            this.f10405a = wVar;
            this.f10406b = obj;
            this.f10407c = list;
        }
    }

    x(w wVar) {
        this.f10402a = wVar;
    }

    public w a() {
        return new c(this.f10402a, this.f10403b, this.f10404c);
    }
}
