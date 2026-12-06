package p240ra;

import X9.g;
import X9.p;
import Ya.f;
import p067ea.h;
import p095ga.i;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements p054db.a {

    public static abstract class a {
        public abstract b a();

        public abstract a b(g gVar);

        public abstract a c(p pVar);

        public abstract a d(String str);

        public abstract a e(f fVar);

        public abstract a f(Long l10);

        public abstract a g(c cVar);

        public abstract a h(h hVar);

        public abstract a i(String str);

        public abstract a j(i iVar);

        public abstract a k(Long l10);

        public abstract a l(Integer num);
    }

    public static a k() {
        return new ra.a.b();
    }

    @Override // p040cb.a
    public abstract p b();

    @Override // p040cb.a
    public abstract String g();

    @Override // p054db.a, p040cb.a
    public abstract g getAttributes();

    @Override // p054db.a
    public Y9.g h() {
        return Y9.g.a().c(getAttributes()).a();
    }
}
