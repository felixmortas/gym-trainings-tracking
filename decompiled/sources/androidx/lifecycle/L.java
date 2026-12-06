package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f14049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f14050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p113i0.a f14051c;

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14057a = a.f14058a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f14058a = new a();

            private a() {
            }
        }

        default I a(Class modelClass) {
            kotlin.jvm.internal.q.g(modelClass, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        default I b(Class modelClass, p113i0.a extras) {
            kotlin.jvm.internal.q.g(modelClass, "modelClass");
            kotlin.jvm.internal.q.g(extras, "extras");
            return a(modelClass);
        }
    }

    public static class c implements b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static c f14060c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f14059b = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i0.a.b f14061d = a.C0260a.f14062a;

        public static final class a {

            /* JADX INFO: renamed from: androidx.lifecycle.L$c$a$a, reason: collision with other inner class name */
            private static final class C0260a implements i0.a.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0260a f14062a = new C0260a();

                private C0260a() {
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a() {
                if (c.f14060c == null) {
                    c.f14060c = new c();
                }
                c cVar = c.f14060c;
                kotlin.jvm.internal.q.d(cVar);
                return cVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.L.b
        public I a(Class modelClass) throws InvocationTargetException {
            kotlin.jvm.internal.q.g(modelClass, "modelClass");
            try {
                Object objNewInstance = modelClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                kotlin.jvm.internal.q.f(objNewInstance, "{\n                modelC…wInstance()\n            }");
                return (I) objNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            }
        }
    }

    public static class d {
        public abstract void c(I i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public L(N store, b factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.q.g(store, "store");
        kotlin.jvm.internal.q.g(factory, "factory");
    }

    public I a(Class modelClass) {
        kotlin.jvm.internal.q.g(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    public I b(String key, Class modelClass) {
        I iA;
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(modelClass, "modelClass");
        I iB = this.f14049a.b(key);
        if (!modelClass.isInstance(iB)) {
            p113i0.d dVar = new p113i0.d(this.f14051c);
            dVar.c(c.f14061d, key);
            try {
                iA = this.f14050b.b(modelClass, dVar);
            } catch (AbstractMethodError unused) {
                iA = this.f14050b.a(modelClass);
            }
            this.f14049a.d(key, iA);
            return iA;
        }
        Object obj = this.f14050b;
        d dVar2 = obj instanceof d ? (d) obj : null;
        if (dVar2 != null) {
            kotlin.jvm.internal.q.d(iB);
            dVar2.c(iB);
        }
        kotlin.jvm.internal.q.e(iB, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return iB;
    }

    public static class a extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static a f14053g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Application f14055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0258a f14052f = new C0258a(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final i0.a.b f14054h = C0258a.C0259a.f14056a;

        /* JADX INFO: renamed from: androidx.lifecycle.L$a$a, reason: collision with other inner class name */
        public static final class C0258a {

            /* JADX INFO: renamed from: androidx.lifecycle.L$a$a$a, reason: collision with other inner class name */
            private static final class C0259a implements i0.a.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0259a f14056a = new C0259a();

                private C0259a() {
                }
            }

            public /* synthetic */ C0258a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(O owner) {
                kotlin.jvm.internal.q.g(owner, "owner");
                return owner instanceof InterfaceC1202f ? ((InterfaceC1202f) owner).getDefaultViewModelProviderFactory() : c.f14059b.a();
            }

            public final a b(Application application) {
                kotlin.jvm.internal.q.g(application, "application");
                if (a.f14053g == null) {
                    a.f14053g = new a(application);
                }
                a aVar = a.f14053g;
                kotlin.jvm.internal.q.d(aVar);
                return aVar;
            }

            private C0258a() {
            }
        }

        private a(Application application, int i10) {
            this.f14055e = application;
        }

        private final I g(Class cls, Application application) {
            if (!AbstractC1197a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                I i10 = (I) cls.getConstructor(Application.class).newInstance(application);
                kotlin.jvm.internal.q.f(i10, "{\n                try {\n…          }\n            }");
                return i10;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.L.c, androidx.lifecycle.L.b
        public I a(Class modelClass) {
            kotlin.jvm.internal.q.g(modelClass, "modelClass");
            Application application = this.f14055e;
            if (application != null) {
                return g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.L.b
        public I b(Class modelClass, p113i0.a extras) {
            kotlin.jvm.internal.q.g(modelClass, "modelClass");
            kotlin.jvm.internal.q.g(extras, "extras");
            if (this.f14055e != null) {
                return a(modelClass);
            }
            Application application = (Application) extras.a(f14054h);
            if (application != null) {
                return g(modelClass, application);
            }
            if (AbstractC1197a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.q.g(application, "application");
        }
    }

    public L(N store, b factory, p113i0.a defaultCreationExtras) {
        kotlin.jvm.internal.q.g(store, "store");
        kotlin.jvm.internal.q.g(factory, "factory");
        kotlin.jvm.internal.q.g(defaultCreationExtras, "defaultCreationExtras");
        this.f14049a = store;
        this.f14050b = factory;
        this.f14051c = defaultCreationExtras;
    }

    public /* synthetic */ L(N n10, b bVar, p113i0.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n10, bVar, (i10 & 4) != 0 ? p113i0.a.C0554a.f29438b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public L(O owner) {
        this(owner.getViewModelStore(), a.f14052f.a(owner), M.a(owner));
        kotlin.jvm.internal.q.g(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public L(O owner, b factory) {
        this(owner.getViewModelStore(), factory, M.a(owner));
        kotlin.jvm.internal.q.g(owner, "owner");
        kotlin.jvm.internal.q.g(factory, "factory");
    }
}
