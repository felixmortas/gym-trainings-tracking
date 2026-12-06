package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1198b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static C1198b f14128c = new C1198b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14129a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14130b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.b$a */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f14131a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f14132b;

        a(Map map) {
            this.f14132b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC1203g.a aVar = (AbstractC1203g.a) entry.getValue();
                List arrayList = (List) this.f14131a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f14131a.put(aVar, arrayList);
                }
                arrayList.add((C0262b) entry.getKey());
            }
        }

        private static void b(List list, InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0262b) list.get(size)).a(interfaceC1211o, aVar, obj);
                }
            }
        }

        void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar, Object obj) {
            b((List) this.f14131a.get(aVar), interfaceC1211o, aVar, obj);
            b((List) this.f14131a.get(AbstractC1203g.a.ON_ANY), interfaceC1211o, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0262b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f14133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f14134b;

        C0262b(int i10, Method method) {
            this.f14133a = i10;
            this.f14134b = method;
            method.setAccessible(true);
        }

        void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar, Object obj) {
            try {
                int i10 = this.f14133a;
                if (i10 == 0) {
                    this.f14134b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f14134b.invoke(obj, interfaceC1211o);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f14134b.invoke(obj, interfaceC1211o, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0262b)) {
                return false;
            }
            C0262b c0262b = (C0262b) obj;
            return this.f14133a == c0262b.f14133a && this.f14134b.getName().equals(c0262b.f14134b.getName());
        }

        public int hashCode() {
            return (this.f14133a * 31) + this.f14134b.getName().hashCode();
        }
    }

    C1198b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f14132b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f14132b.entrySet()) {
                e(map, (C0262b) entry.getKey(), (AbstractC1203g.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            w wVar = (w) method.getAnnotation(w.class);
            if (wVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC1211o.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC1203g.a aVarValue = wVar.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC1203g.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC1203g.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new C0262b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f14129a.put(cls, aVar);
        this.f14130b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map map, C0262b c0262b, AbstractC1203g.a aVar, Class cls) {
        AbstractC1203g.a aVar2 = (AbstractC1203g.a) map.get(c0262b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0262b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0262b.f14134b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f14129a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f14130b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((w) method.getAnnotation(w.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f14130b.put(cls, Boolean.FALSE);
        return false;
    }
}
