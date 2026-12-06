package androidx.work;

import T1.h;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends h {
    private final Object c(Object obj, Object obj2, Class cls) {
        int length = Array.getLength(obj);
        Object newArray = Array.newInstance((Class<?>) cls, length + 1);
        System.arraycopy(obj, 0, newArray, 0, length);
        Array.set(newArray, length, obj2);
        q.f(newArray, "newArray");
        return newArray;
    }

    private final Object d(Object obj, Object obj2) {
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2);
        Class<?> componentType = obj.getClass().getComponentType();
        q.d(componentType);
        Object newArray = Array.newInstance(componentType, length + length2);
        System.arraycopy(obj, 0, newArray, 0, length);
        System.arraycopy(obj2, 0, newArray, length, length2);
        q.f(newArray, "newArray");
        return newArray;
    }

    private final Object e(Object obj, Class cls) {
        Object newArray = Array.newInstance((Class<?>) cls, 1);
        Array.set(newArray, 0, obj);
        q.f(newArray, "newArray");
        return newArray;
    }

    @Override // T1.h
    public b b(List inputs) throws Throwable {
        q.g(inputs, "inputs");
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator it = inputs.iterator();
        while (it.hasNext()) {
            Map mapL = ((b) it.next()).l();
            q.f(mapL, "input.keyValueMap");
            for (Map.Entry entry : mapL.entrySet()) {
                String key = (String) entry.getKey();
                Object value = entry.getValue();
                Class<?> cls = value != null ? value.getClass() : String.class;
                Object obj = map.get(key);
                q.f(key, "key");
                if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    if (q.b(cls2, cls)) {
                        q.f(value, "value");
                        value = d(obj, value);
                    } else {
                        if (!q.b(cls2.getComponentType(), cls)) {
                            throw new IllegalArgumentException();
                        }
                        value = c(obj, value, cls);
                    }
                } else if (!cls.isArray()) {
                    value = e(value, cls);
                }
                q.f(value, "if (existingValue == nul…      }\n                }");
                map.put(key, value);
            }
        }
        aVar.d(map);
        b bVarA = aVar.a();
        q.f(bVarA, "output.build()");
        return bVarA;
    }
}
