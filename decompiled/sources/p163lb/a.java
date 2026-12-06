package p163lb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f31907a = a().a();

    /* JADX INFO: renamed from: lb.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0579a {
        AbstractC0579a() {
        }

        public abstract a a();

        abstract AbstractC0579a b(List list);

        public AbstractC0579a c(List list) {
            if (list != null) {
                list = Collections.unmodifiableList(new ArrayList(list));
            }
            return b(list);
        }
    }

    a() {
    }

    public static AbstractC0579a a() {
        return new b.C0580b();
    }

    public abstract List b();

    public abstract List c();

    public boolean d() {
        return b() != null;
    }
}
