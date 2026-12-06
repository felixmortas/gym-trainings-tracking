package F1;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f2166a = new t();

    private t() {
    }

    public static final u.a a(Context context, Class klass, String str) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(klass, "klass");
        if (str == null || Rb.m.b0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new u.a(context, klass, str);
    }

    public static final Object b(Class klass, String suffix) {
        String str;
        kotlin.jvm.internal.q.g(klass, "klass");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        Package r10 = klass.getPackage();
        kotlin.jvm.internal.q.d(r10);
        String fullPackage = r10.getName();
        String canonicalName = klass.getCanonicalName();
        kotlin.jvm.internal.q.d(canonicalName);
        kotlin.jvm.internal.q.f(fullPackage, "fullPackage");
        if (fullPackage.length() != 0) {
            canonicalName = canonicalName.substring(fullPackage.length() + 1);
            kotlin.jvm.internal.q.f(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str2 = Rb.m.D(canonicalName, com.amazon.a.a.o.c.a.b.f17916a, '_', false, 4, null) + suffix;
        try {
            if (fullPackage.length() == 0) {
                str = str2;
            } else {
                str = fullPackage + com.amazon.a.a.o.c.a.b.f17916a + str2;
            }
            Class<?> cls = Class.forName(str, true, klass.getClassLoader());
            kotlin.jvm.internal.q.e(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            return cls.newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + klass.getCanonicalName() + ". " + str2 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + klass + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + klass + ".canonicalName");
        }
    }

    public static final u.a c(Context context, Class klass) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(klass, "klass");
        return new u.a(context, klass, null);
    }
}
