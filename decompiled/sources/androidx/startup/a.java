package androidx.startup;

import M1.b;
import M1.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f16014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f16015e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f16018c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f16017b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f16016a = new HashMap();

    a(Context context) {
        this.f16018c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (O1.a.h()) {
            try {
                O1.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                O1.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f16016a.containsKey(cls)) {
            objB = this.f16016a.get(cls);
        } else {
            set.add(cls);
            try {
                M1.a aVar = (M1.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f16016a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f16018c);
                set.remove(cls);
                this.f16016a.put(cls, objB);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        O1.a.f();
        return objB;
    }

    public static a e(Context context) {
        if (f16014d == null) {
            synchronized (f16015e) {
                try {
                    if (f16014d == null) {
                        f16014d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16014d;
    }

    void a() {
        try {
            try {
                O1.a.c("Startup");
                b(this.f16018c.getPackageManager().getProviderInfo(new ComponentName(this.f16018c.getPackageName(), InitializationProvider.class.getName()), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).metaData);
                O1.a.f();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } catch (Throwable th) {
            O1.a.f();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f16018c.getString(b.f4680a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (M1.a.class.isAssignableFrom(cls)) {
                            this.f16017b.add(cls);
                        }
                    }
                }
                Iterator it = this.f16017b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f16015e) {
            try {
                objD = this.f16016a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f16017b.contains(cls);
    }
}
