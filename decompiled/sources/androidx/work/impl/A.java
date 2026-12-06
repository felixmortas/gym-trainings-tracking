package androidx.work.impl;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f16498a = new A();

    private A() {
    }

    private final File c(Context context) {
        return new File(C1269a.f16578a.a(context), "androidx.work.workdb");
    }

    public static final void d(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        A a10 = f16498a;
        if (a10.b(context).exists()) {
            T1.k.e().a(B.f16499a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry entry : a10.e(context).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        T1.k.e().k(B.f16499a, "Over-writing contents of " + file2);
                    }
                    T1.k.e().a(B.f16499a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
                }
            }
        }
    }

    public final File a(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        return c(context);
    }

    public final File b(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.q.f(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final Map e(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        File fileB = b(context);
        File fileA = a(context);
        String[] strArr = B.f16500b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Ob.k.d(L.e(strArr.length), 16));
        for (String str : strArr) {
            p293vb.q qVarA = p293vb.w.a(new File(fileB.getPath() + str), new File(fileA.getPath() + str));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return L.p(linkedHashMap, p293vb.w.a(fileB, fileA));
    }
}
