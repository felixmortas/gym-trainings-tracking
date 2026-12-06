package Fc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f2997d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f2998e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f2999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3001c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f3002a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f3003b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f3004c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f3005d = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class f3006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class f3007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f3008g;

        a() {
        }

        private boolean b(Method method, Class cls) {
            this.f3005d.setLength(0);
            this.f3005d.append(method.getName());
            StringBuilder sb2 = this.f3005d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f3005d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f3004c.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f3004c.put(string, cls2);
            return false;
        }

        boolean a(Method method, Class cls) {
            Object objPut = this.f3003b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f3003b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class cls) {
            this.f3007f = cls;
            this.f3006e = cls;
            this.f3008g = false;
        }

        void d() {
            if (this.f3008g) {
                this.f3007f = null;
                return;
            }
            Class superclass = this.f3007f.getSuperclass();
            this.f3007f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f3007f = null;
            }
        }

        void e() {
            this.f3002a.clear();
            this.f3003b.clear();
            this.f3004c.clear();
            this.f3005d.setLength(0);
            this.f3006e = null;
            this.f3007f = null;
            this.f3008g = false;
        }
    }

    p(List list, boolean z10, boolean z11) {
        this.f2999a = list;
        this.f3000b = z10;
        this.f3001c = z11;
    }

    private List b(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f3007f != null) {
            f(aVarG);
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private List c(Class cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f3007f != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f3007f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f3007f.getMethods();
                aVar.f3008g = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        m mVar = (m) method.getAnnotation(m.class);
                        if (mVar != null) {
                            Class<?> cls = parameterTypes[0];
                            if (aVar.a(method, cls)) {
                                aVar.f3002a.add(new o(method, cls, mVar.threadMode(), mVar.priority(), mVar.sticky()));
                            }
                        }
                    } else if (this.f3000b && method.isAnnotationPresent(m.class)) {
                        throw new e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f3000b && method.isAnnotationPresent(m.class)) {
                    throw new e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e10) {
            String str = "Could not inspect methods of " + aVar.f3007f.getName();
            throw new e(this.f3001c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e10);
        }
    }

    private List e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f3002a);
        aVar.e();
        synchronized (f2998e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f2998e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private Hc.a f(a aVar) {
        aVar.getClass();
        List list = this.f2999a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
        return null;
    }

    private a g() {
        synchronized (f2998e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f2998e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    List a(Class cls) {
        Map map = f2997d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listC = this.f3001c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
