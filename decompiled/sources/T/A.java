package T;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Ab.g.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7312c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7313d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f7314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f7315b;

    public static final class a {

        /* JADX INFO: renamed from: T.A$a$a, reason: collision with other inner class name */
        public static final class C0153a implements Ab.g.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0153a f7316a = new C0153a();

            private C0153a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public A(A a10, j instance) {
        kotlin.jvm.internal.q.g(instance, "instance");
        this.f7314a = a10;
        this.f7315b = instance;
    }

    @Override // Ab.g
    public Ab.g N0(Ab.g.c cVar) {
        return Ab.g.b.a.c(this, cVar);
    }

    public final void c(h candidate) {
        kotlin.jvm.internal.q.g(candidate, "candidate");
        if (this.f7315b == candidate) {
            throw new IllegalStateException(f7313d.toString());
        }
        A a10 = this.f7314a;
        if (a10 != null) {
            a10.c(candidate);
        }
    }

    @Override // Ab.g.b, Ab.g
    public Ab.g.b d(Ab.g.c cVar) {
        return Ab.g.b.a.b(this, cVar);
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 function2) {
        return Ab.g.b.a.a(this, obj, function2);
    }

    @Override // Ab.g.b
    public Ab.g.c getKey() {
        return a.C0153a.f7316a;
    }

    @Override // Ab.g
    public Ab.g i0(Ab.g gVar) {
        return Ab.g.b.a.d(this, gVar);
    }
}
