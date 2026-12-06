package T1;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7621d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f7622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y1.u f7623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7624c;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f7625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private UUID f7627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Y1.u f7628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f7629e;

        public a(Class workerClass) {
            kotlin.jvm.internal.q.g(workerClass, "workerClass");
            this.f7625a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.q.f(uuidRandomUUID, "randomUUID()");
            this.f7627c = uuidRandomUUID;
            String string = this.f7627c.toString();
            kotlin.jvm.internal.q.f(string, "id.toString()");
            String name = workerClass.getName();
            kotlin.jvm.internal.q.f(name, "workerClass.name");
            this.f7628d = new Y1.u(string, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.q.f(name2, "workerClass.name");
            this.f7629e = U.g(name2);
        }

        public final a a(String tag) {
            kotlin.jvm.internal.q.g(tag, "tag");
            this.f7629e.add(tag);
            return g();
        }

        public final w b() {
            w wVarC = c();
            T1.b bVar = this.f7628d.f9717j;
            boolean z10 = bVar.e() || bVar.f() || bVar.g() || bVar.h();
            Y1.u uVar = this.f7628d;
            if (uVar.f9724q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (uVar.f9714g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.q.f(uuidRandomUUID, "randomUUID()");
            k(uuidRandomUUID);
            return wVarC;
        }

        public abstract w c();

        public final boolean d() {
            return this.f7626b;
        }

        public final UUID e() {
            return this.f7627c;
        }

        public final Set f() {
            return this.f7629e;
        }

        public abstract a g();

        public final Y1.u h() {
            return this.f7628d;
        }

        public final a i(T1.a backoffPolicy, long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.q.g(backoffPolicy, "backoffPolicy");
            kotlin.jvm.internal.q.g(timeUnit, "timeUnit");
            this.f7626b = true;
            Y1.u uVar = this.f7628d;
            uVar.f9719l = backoffPolicy;
            uVar.k(timeUnit.toMillis(j10));
            return g();
        }

        public final a j(T1.b constraints) {
            kotlin.jvm.internal.q.g(constraints, "constraints");
            this.f7628d.f9717j = constraints;
            return g();
        }

        public final a k(UUID id) {
            kotlin.jvm.internal.q.g(id, "id");
            this.f7627c = id;
            String string = id.toString();
            kotlin.jvm.internal.q.f(string, "id.toString()");
            this.f7628d = new Y1.u(string, this.f7628d);
            return g();
        }

        public a l(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.q.g(timeUnit, "timeUnit");
            this.f7628d.f9714g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f7628d.f9714g) {
                return g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a m(androidx.work.b inputData) {
            kotlin.jvm.internal.q.g(inputData, "inputData");
            this.f7628d.f9712e = inputData;
            return g();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public w(UUID id, Y1.u workSpec, Set tags) {
        kotlin.jvm.internal.q.g(id, "id");
        kotlin.jvm.internal.q.g(workSpec, "workSpec");
        kotlin.jvm.internal.q.g(tags, "tags");
        this.f7622a = id;
        this.f7623b = workSpec;
        this.f7624c = tags;
    }

    public UUID a() {
        return this.f7622a;
    }

    public final String b() {
        String string = a().toString();
        kotlin.jvm.internal.q.f(string, "id.toString()");
        return string;
    }

    public final Set c() {
        return this.f7624c;
    }

    public final Y1.u d() {
        return this.f7623b;
    }
}
