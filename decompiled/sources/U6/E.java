package U6;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class E implements InterfaceC0995d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f8405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f8406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f8407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f8408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f8409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f8410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0995d f8411g;

    private static class a implements p036c7.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f8412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p036c7.c f8413b;

        public a(Set set, p036c7.c cVar) {
            this.f8412a = set;
            this.f8413b = cVar;
        }
    }

    E(C0994c c0994c, InterfaceC0995d interfaceC0995d) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : c0994c.g()) {
            if (qVar.d()) {
                if (qVar.f()) {
                    hashSet4.add(qVar.b());
                } else {
                    hashSet.add(qVar.b());
                }
            } else if (qVar.c()) {
                hashSet3.add(qVar.b());
            } else if (qVar.f()) {
                hashSet5.add(qVar.b());
            } else {
                hashSet2.add(qVar.b());
            }
        }
        if (!c0994c.k().isEmpty()) {
            hashSet.add(D.b(p036c7.c.class));
        }
        this.f8405a = Collections.unmodifiableSet(hashSet);
        this.f8406b = Collections.unmodifiableSet(hashSet2);
        this.f8407c = Collections.unmodifiableSet(hashSet3);
        this.f8408d = Collections.unmodifiableSet(hashSet4);
        this.f8409e = Collections.unmodifiableSet(hashSet5);
        this.f8410f = c0994c.k();
        this.f8411g = interfaceC0995d;
    }

    @Override // U6.InterfaceC0995d
    public Object a(Class cls) {
        if (!this.f8405a.contains(D.b(cls))) {
            throw new s(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objA = this.f8411g.a(cls);
        return !cls.equals(p036c7.c.class) ? objA : new a(this.f8410f, (p036c7.c) objA);
    }

    @Override // U6.InterfaceC0995d
    public p078f7.b c(D d10) {
        if (this.f8406b.contains(d10)) {
            return this.f8411g.c(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<%s>.", d10));
    }

    @Override // U6.InterfaceC0995d
    public p078f7.b d(D d10) {
        if (this.f8409e.contains(d10)) {
            return this.f8411g.d(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", d10));
    }

    @Override // U6.InterfaceC0995d
    public Set e(D d10) {
        if (this.f8408d.contains(d10)) {
            return this.f8411g.e(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Set<%s>.", d10));
    }

    @Override // U6.InterfaceC0995d
    public Object f(D d10) {
        if (this.f8405a.contains(d10)) {
            return this.f8411g.f(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency %s.", d10));
    }

    @Override // U6.InterfaceC0995d
    public p078f7.b g(Class cls) {
        return c(D.b(cls));
    }
}
