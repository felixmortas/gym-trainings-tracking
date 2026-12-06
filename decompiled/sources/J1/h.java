package J1;

import Rb.m;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public interface h extends Closeable {

    public static abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0086a f4128b = new C0086a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4129a;

        /* JADX INFO: renamed from: J1.h$a$a, reason: collision with other inner class name */
        public static final class C0086a {
            public /* synthetic */ C0086a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0086a() {
            }
        }

        public a(int i10) {
            this.f4129a = i10;
        }

        private final void a(String str) {
            if (m.x(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = q.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                J1.b.a(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void b(g db2) {
            q.g(db2, "db");
        }

        public void c(g db2) {
            q.g(db2, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            List listS = null;
            try {
                try {
                    listS = db2.s();
                } catch (SQLiteException unused) {
                }
                try {
                    db2.close();
                } catch (IOException unused2) {
                }
                if (listS != null) {
                    return;
                }
            } finally {
                if (listS != null) {
                    Iterator it = listS.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        q.f(obj, "p.second");
                        a((String) obj);
                    }
                } else {
                    String path2 = db2.getPath();
                    if (path2 != null) {
                        a(path2);
                    }
                }
            }
        }

        public abstract void d(g gVar);

        public abstract void e(g gVar, int i10, int i11);

        public void f(g db2) {
            q.g(db2, "db");
        }

        public abstract void g(g gVar, int i10, int i11);
    }

    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0087b f4130f = new C0087b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f4131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f4133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f4135e;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f4136a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f4137b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private a f4138c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f4139d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f4140e;

            public a(Context context) {
                q.g(context, "context");
                this.f4136a = context;
            }

            public a a(boolean z10) {
                this.f4140e = z10;
                return this;
            }

            public b b() {
                String str;
                a aVar = this.f4138c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f4139d && ((str = this.f4137b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f4136a, this.f4137b, aVar, this.f4139d, this.f4140e);
            }

            public a c(a callback) {
                q.g(callback, "callback");
                this.f4138c = callback;
                return this;
            }

            public a d(String str) {
                this.f4137b = str;
                return this;
            }

            public a e(boolean z10) {
                this.f4139d = z10;
                return this;
            }
        }

        /* JADX INFO: renamed from: J1.h$b$b, reason: collision with other inner class name */
        public static final class C0087b {
            public /* synthetic */ C0087b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Context context) {
                q.g(context, "context");
                return new a(context);
            }

            private C0087b() {
            }
        }

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            q.g(context, "context");
            q.g(callback, "callback");
            this.f4131a = context;
            this.f4132b = str;
            this.f4133c = callback;
            this.f4134d = z10;
            this.f4135e = z11;
        }

        public static final a a(Context context) {
            return f4130f.a(context);
        }
    }

    public interface c {
        h a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    g getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z10);
}
