package p007a6;

import S5.AbstractC0905q;
import android.os.IBinder;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a.AbstractBinderC0212a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10282a;

    private b(Object obj) {
        this.f10282a = obj;
    }

    public static Object c(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f10282a;
        }
        IBinder iBinderAsBinder = aVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        AbstractC0905q.l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }

    public static a i0(Object obj) {
        return new b(obj);
    }
}
