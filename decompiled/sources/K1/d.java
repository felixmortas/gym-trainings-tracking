package K1;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements J1.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f4203h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J1.h.a f4206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f4209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4210g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private K1.c f4211a;

        public b(K1.c cVar) {
            this.f4211a = cVar;
        }

        public final K1.c a() {
            return this.f4211a;
        }

        public final void b(K1.c cVar) {
            this.f4211a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0092c f4212h = new C0092c(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f4214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final J1.h.a f4215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f4216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final L1.a f4218f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4219g;

        private static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f4220a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Throwable f4221b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b callbackName, Throwable cause) {
                super(cause);
                q.g(callbackName, "callbackName");
                q.g(cause, "cause");
                this.f4220a = callbackName;
                this.f4221b = cause;
            }

            public final b a() {
                return this.f4220a;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f4221b;
            }
        }

        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* JADX INFO: renamed from: K1.d$c$c, reason: collision with other inner class name */
        public static final class C0092c {
            public /* synthetic */ C0092c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final K1.c a(b refHolder, SQLiteDatabase sqLiteDatabase) {
                q.g(refHolder, "refHolder");
                q.g(sqLiteDatabase, "sqLiteDatabase");
                K1.c cVarA = refHolder.a();
                if (cVarA != null && cVarA.d(sqLiteDatabase)) {
                    return cVarA;
                }
                K1.c cVar = new K1.c(sqLiteDatabase);
                refHolder.b(cVar);
                return cVar;
            }

            private C0092c() {
            }
        }

        /* JADX INFO: renamed from: K1.d$c$d, reason: collision with other inner class name */
        public /* synthetic */ class C0093d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f4228a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f4228a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b dbRef, final J1.h.a callback, boolean z10) {
            String string;
            super(context, str, null, callback.f4129a, new DatabaseErrorHandler() { // from class: K1.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    d.c.b(callback, dbRef, sQLiteDatabase);
                }
            });
            q.g(context, "context");
            q.g(dbRef, "dbRef");
            q.g(callback, "callback");
            this.f4213a = context;
            this.f4214b = dbRef;
            this.f4215c = callback;
            this.f4216d = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                q.f(string, "randomUUID().toString()");
            } else {
                string = str;
            }
            File cacheDir = context.getCacheDir();
            q.f(cacheDir, "context.cacheDir");
            this.f4218f = new L1.a(string, cacheDir, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(J1.h.a callback, b dbRef, SQLiteDatabase dbObj) {
            q.g(callback, "$callback");
            q.g(dbRef, "$dbRef");
            C0092c c0092c = f4212h;
            q.f(dbObj, "dbObj");
            callback.c(c0092c.a(dbRef, dbObj));
        }

        private final SQLiteDatabase j(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                q.f(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            q.f(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final SQLiteDatabase k(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            if (databaseName != null && (parentFile = this.f4213a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return j(z10);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return j(z10);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
                        Throwable cause = aVar.getCause();
                        int i10 = C0093d.f4228a[aVar.a().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || !(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else if (!(th instanceof SQLiteException) || databaseName == null || !this.f4216d) {
                        throw th;
                    }
                    this.f4213a.deleteDatabase(databaseName);
                    try {
                        return j(z10);
                    } catch (a e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                L1.a.c(this.f4218f, false, 1, null);
                super.close();
                this.f4214b.b(null);
                this.f4219g = false;
            } finally {
                this.f4218f.d();
            }
        }

        public final J1.g d(boolean z10) {
            J1.g gVarI;
            try {
                this.f4218f.b((this.f4219g || getDatabaseName() == null) ? false : true);
                this.f4217e = false;
                SQLiteDatabase sQLiteDatabaseK = k(z10);
                if (this.f4217e) {
                    close();
                    gVarI = d(z10);
                } else {
                    gVarI = i(sQLiteDatabaseK);
                }
                return gVarI;
            } finally {
                this.f4218f.d();
            }
        }

        public final K1.c i(SQLiteDatabase sqLiteDatabase) {
            q.g(sqLiteDatabase, "sqLiteDatabase");
            return f4212h.a(this.f4214b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            q.g(db2, "db");
            try {
                this.f4215c.b(i(db2));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            q.g(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f4215c.d(i(sqLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
            q.g(db2, "db");
            this.f4217e = true;
            try {
                this.f4215c.e(i(db2), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db2) {
            q.g(db2, "db");
            if (!this.f4217e) {
                try {
                    this.f4215c.f(i(db2));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.f4219g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            q.g(sqLiteDatabase, "sqLiteDatabase");
            this.f4217e = true;
            try {
                this.f4215c.g(i(sqLiteDatabase), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    /* JADX INFO: renamed from: K1.d$d, reason: collision with other inner class name */
    static final class C0094d extends r implements Function0 {
        C0094d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            c cVar;
            if (d.this.f4205b == null || !d.this.f4207d) {
                cVar = new c(d.this.f4204a, d.this.f4205b, new b(null), d.this.f4206c, d.this.f4208e);
            } else {
                cVar = new c(d.this.f4204a, new File(J1.d.a(d.this.f4204a), d.this.f4205b).getAbsolutePath(), new b(null), d.this.f4206c, d.this.f4208e);
            }
            J1.b.d(cVar, d.this.f4210g);
            return cVar;
        }
    }

    public d(Context context, String str, J1.h.a callback, boolean z10, boolean z11) {
        q.g(context, "context");
        q.g(callback, "callback");
        this.f4204a = context;
        this.f4205b = str;
        this.f4206c = callback;
        this.f4207d = z10;
        this.f4208e = z11;
        this.f4209f = k.a(new C0094d());
    }

    private final c o() {
        return (c) this.f4209f.getValue();
    }

    @Override // J1.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f4209f.i()) {
            o().close();
        }
    }

    @Override // J1.h
    public String getDatabaseName() {
        return this.f4205b;
    }

    @Override // J1.h
    public J1.g getWritableDatabase() {
        return o().d(true);
    }

    @Override // J1.h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f4209f.i()) {
            J1.b.d(o(), z10);
        }
        this.f4210g = z10;
    }
}
