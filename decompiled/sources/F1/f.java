package F1;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J1.h.c f2093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u.e f2094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u.d f2097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f2098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f2099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Intent f2100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f2103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f2104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f2105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable f2106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f2107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f2108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f2109s;

    public f(Context context, String str, J1.h.c sqliteOpenHelperFactory, u.e migrationContainer, List list, boolean z10, u.d journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, u.f fVar, List typeConverters, List autoMigrationSpecs) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        kotlin.jvm.internal.q.g(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.q.g(journalMode, "journalMode");
        kotlin.jvm.internal.q.g(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.q.g(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.q.g(typeConverters, "typeConverters");
        kotlin.jvm.internal.q.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f2091a = context;
        this.f2092b = str;
        this.f2093c = sqliteOpenHelperFactory;
        this.f2094d = migrationContainer;
        this.f2095e = list;
        this.f2096f = z10;
        this.f2097g = journalMode;
        this.f2098h = queryExecutor;
        this.f2099i = transactionExecutor;
        this.f2100j = intent;
        this.f2101k = z11;
        this.f2102l = z12;
        this.f2103m = set;
        this.f2104n = str2;
        this.f2105o = file;
        this.f2106p = callable;
        this.f2107q = typeConverters;
        this.f2108r = autoMigrationSpecs;
        this.f2109s = intent != null;
    }

    public boolean a(int i10, int i11) {
        Set set;
        return (i10 <= i11 || !this.f2102l) && this.f2101k && ((set = this.f2103m) == null || !set.contains(Integer.valueOf(i10)));
    }
}
