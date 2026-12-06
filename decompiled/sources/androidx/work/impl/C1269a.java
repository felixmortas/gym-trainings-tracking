package androidx.work.impl;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: androidx.work.impl.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1269a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1269a f16578a = new C1269a();

    private C1269a() {
    }

    public final File a(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        kotlin.jvm.internal.q.f(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
