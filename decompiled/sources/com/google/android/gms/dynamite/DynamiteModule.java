package com.google.android.gms.dynamite;

import S5.AbstractC0903o;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DynamiteModule {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f21093g = new ThreadLocal();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f21094h = new com.google.android.gms.dynamite.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.InterfaceC0368a f21095i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21087a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21088b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f21089c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f21090d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f21091e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f21092f = new h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f21096j = new i();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        public interface InterfaceC0368a {
        }
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC0903o.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }
}
