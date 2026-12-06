package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f14159a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f14160b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f14161c = new HashMap();

    private s() {
    }

    private final InterfaceC1201e a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.q.f(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            android.support.v4.media.session.b.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor b(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String name = cls.getCanonicalName();
            String fullPackage = r10 != null ? r10.getName() : "";
            kotlin.jvm.internal.q.f(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                kotlin.jvm.internal.q.f(name, "name");
                name = name.substring(fullPackage.length() + 1);
                kotlin.jvm.internal.q.f(name, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.q.f(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strC = c(name);
            if (fullPackage.length() != 0) {
                strC = fullPackage + com.amazon.a.a.o.c.a.b.f17916a + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            kotlin.jvm.internal.q.e(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String className) {
        kotlin.jvm.internal.q.g(className, "className");
        return Rb.m.E(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f14160b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && InterfaceC1210n.class.isAssignableFrom(cls);
    }

    public static final InterfaceC1207k f(Object object) {
        kotlin.jvm.internal.q.g(object, "object");
        boolean z10 = object instanceof InterfaceC1207k;
        boolean z11 = object instanceof DefaultLifecycleObserver;
        if (z10 && z11) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, (InterfaceC1207k) object);
        }
        if (z11) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, null);
        }
        if (z10) {
            return (InterfaceC1207k) object;
        }
        Class<?> cls = object.getClass();
        s sVar = f14159a;
        if (sVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(object);
        }
        Object obj = f14161c.get(cls);
        kotlin.jvm.internal.q.d(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            sVar.a((Constructor) list.get(0), object);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        InterfaceC1201e[] interfaceC1201eArr = new InterfaceC1201e[size];
        for (int i10 = 0; i10 < size; i10++) {
            f14159a.a((Constructor) list.get(i10), object);
            interfaceC1201eArr[i10] = null;
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC1201eArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f14161c.put(cls, AbstractC2399p.e(constructorB));
            return 2;
        }
        if (C1198b.f14128c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            kotlin.jvm.internal.q.f(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f14161c.get(superclass);
            kotlin.jvm.internal.q.d(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.q.f(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (e(intrface)) {
                kotlin.jvm.internal.q.f(intrface, "intrface");
                if (d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f14161c.get(intrface);
                kotlin.jvm.internal.q.d(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f14161c.put(cls, arrayList);
        return 2;
    }
}
