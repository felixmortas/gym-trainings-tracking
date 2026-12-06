package K7;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f4325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f4326c;

    public f(Class<?> clazz) {
        q.g(clazz, "clazz");
        this.f4325b = clazz;
    }

    private final boolean d(Constructor constructor, a aVar) {
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        q.f(genericParameterTypes, "getGenericParameterTypes(...)");
        for (Type type : genericParameterTypes) {
            if (type instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                q.f(actualTypeArguments, "getActualTypeArguments(...)");
                Type type2 = (Type) AbstractC2392i.C(actualTypeArguments);
                if (!(type2 instanceof WildcardType)) {
                    if (type2 instanceof Class) {
                        if (!aVar.d((Class) type2)) {
                            com.onesignal.debug.internal.logging.a.f("Constructor " + constructor + " could not find service: " + type2, null, 2, null);
                        }
                    }
                    return false;
                }
                Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                q.f(upperBounds, "getUpperBounds(...)");
                Type type3 = (Type) AbstractC2392i.B(upperBounds);
                if ((type3 instanceof Class) && !aVar.d((Class) type3)) {
                    com.onesignal.debug.internal.logging.a.f("Constructor " + constructor + " could not find service: " + type3, null, 2, null);
                    return false;
                }
            } else {
                if (!(type instanceof Class)) {
                    com.onesignal.debug.internal.logging.a.f("Constructor " + constructor + " could not identify param type: " + type, null, 2, null);
                    return false;
                }
                if (!aVar.d((Class) type)) {
                    com.onesignal.debug.internal.logging.a.f("Constructor " + constructor + " could not find service: " + type, null, 2, null);
                    return false;
                }
            }
        }
        return true;
    }

    @Override // K7.d
    public Object c(a provider) {
        q.g(provider, "provider");
        Object obj = this.f4326c;
        if (obj != null) {
            return obj;
        }
        Constructor<?>[] constructors = this.f4325b.getConstructors();
        q.f(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            q.d(constructor);
            if (d(constructor, provider)) {
                ArrayList arrayList = new ArrayList();
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                q.f(genericParameterTypes, "getGenericParameterTypes(...)");
                for (Type type : genericParameterTypes) {
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        q.f(actualTypeArguments, "getActualTypeArguments(...)");
                        Type type2 = (Type) AbstractC2392i.C(actualTypeArguments);
                        if (type2 instanceof WildcardType) {
                            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                            q.f(upperBounds, "getUpperBounds(...)");
                            Type type3 = (Type) AbstractC2392i.B(upperBounds);
                            if (type3 instanceof Class) {
                                arrayList.add(provider.j((Class) type3));
                            } else {
                                arrayList.add(null);
                            }
                        } else if (type2 instanceof Class) {
                            arrayList.add(provider.j((Class) type2));
                        } else {
                            arrayList.add(null);
                        }
                    } else if (type instanceof Class) {
                        arrayList.add(provider.l((Class) type));
                    } else {
                        arrayList.add(null);
                    }
                }
                Object[] array = arrayList.toArray(new Object[0]);
                this.f4326c = constructor.newInstance(Arrays.copyOf(array, array.length));
                break;
            }
        }
        return this.f4326c;
    }
}
