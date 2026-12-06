package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Field f10913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f10914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f10915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f10916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Field f10917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f10918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Field f10919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f10920h;

    static class a {
        static void a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    static void a(Resources resources) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        b(resources);
    }

    private static void b(Resources resources) {
        Object obj;
        if (!f10920h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f10919g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
            }
            f10920h = true;
        }
        Field field = f10919g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e11) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f10914b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f10913a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
            }
            f10914b = true;
        }
        Field field2 = f10913a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e13) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
            }
        }
        if (obj2 != null) {
            c(obj2);
        }
    }

    private static void c(Object obj) {
        LongSparseArray longSparseArray;
        if (!f10916d) {
            try {
                f10915c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e10) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e10);
            }
            f10916d = true;
        }
        Class cls = f10915c;
        if (cls == null) {
            return;
        }
        if (!f10918f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f10917e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e11);
            }
            f10918f = true;
        }
        Field field = f10917e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e12) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e12);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            a.a(longSparseArray);
        }
    }
}
