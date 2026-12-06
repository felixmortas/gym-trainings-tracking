package F1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class d implements J1.h, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J1.h f2063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0746c f2064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f2065c;

    public static final class a implements J1.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0746c f2066a;

        /* JADX INFO: renamed from: F1.d$a$a, reason: collision with other inner class name */
        static final class C0048a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0048a f2067a = new C0048a();

            C0048a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke(J1.g obj) {
                kotlin.jvm.internal.q.g(obj, "obj");
                return obj.s();
            }
        }

        static final class b extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f2068a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f2068a = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(J1.g db2) {
                kotlin.jvm.internal.q.g(db2, "db");
                db2.u(this.f2068a);
                return null;
            }
        }

        static final class c extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f2069a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f2070b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f2069a = str;
                this.f2070b = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(J1.g db2) {
                kotlin.jvm.internal.q.g(db2, "db");
                db2.K(this.f2069a, this.f2070b);
                return null;
            }
        }

        /* JADX INFO: renamed from: F1.d$a$d, reason: collision with other inner class name */
        /* synthetic */ class C0049d extends AbstractC2192n implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0049d f2071a = new C0049d();

            C0049d() {
                super(1, J1.g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(J1.g p10) {
                kotlin.jvm.internal.q.g(p10, "p0");
                return Boolean.valueOf(p10.b1());
            }
        }

        static final class e extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f2072a = new e();

            e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(J1.g db2) {
                kotlin.jvm.internal.q.g(db2, "db");
                return Boolean.valueOf(db2.f1());
            }
        }

        static final class f extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f2073a = new f();

            f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(J1.g obj) {
                kotlin.jvm.internal.q.g(obj, "obj");
                return obj.getPath();
            }
        }

        static final class g extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f2074a = new g();

            g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(J1.g it) {
                kotlin.jvm.internal.q.g(it, "it");
                return null;
            }
        }

        static final class h extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f2075a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f2076b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ContentValues f2077c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f2078d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Object[] f2079e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f2075a = str;
                this.f2076b = i10;
                this.f2077c = contentValues;
                this.f2078d = str2;
                this.f2079e = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(J1.g db2) {
                kotlin.jvm.internal.q.g(db2, "db");
                return Integer.valueOf(db2.L0(this.f2075a, this.f2076b, this.f2077c, this.f2078d, this.f2079e));
            }
        }

        public a(C0746c autoCloser) {
            kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
            this.f2066a = autoCloser;
        }

        @Override // J1.g
        public Cursor A(J1.j query, CancellationSignal cancellationSignal) {
            kotlin.jvm.internal.q.g(query, "query");
            try {
                return new c(this.f2066a.j().A(query, cancellationSignal), this.f2066a);
            } catch (Throwable th) {
                this.f2066a.e();
                throw th;
            }
        }

        @Override // J1.g
        public J1.k A0(String sql) {
            kotlin.jvm.internal.q.g(sql, "sql");
            return new b(sql, this.f2066a);
        }

        @Override // J1.g
        public void J() {
            H h10;
            J1.g gVarH = this.f2066a.h();
            if (gVarH != null) {
                gVarH.J();
                h10 = H.f36859a;
            } else {
                h10 = null;
            }
            if (h10 == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // J1.g
        public void K(String sql, Object[] bindArgs) {
            kotlin.jvm.internal.q.g(sql, "sql");
            kotlin.jvm.internal.q.g(bindArgs, "bindArgs");
            this.f2066a.g(new c(sql, bindArgs));
        }

        @Override // J1.g
        public void L() {
            try {
                this.f2066a.j().L();
            } catch (Throwable th) {
                this.f2066a.e();
                throw th;
            }
        }

        @Override // J1.g
        public int L0(String table, int i10, ContentValues values, String str, Object[] objArr) {
            kotlin.jvm.internal.q.g(table, "table");
            kotlin.jvm.internal.q.g(values, "values");
            return ((Number) this.f2066a.g(new h(table, i10, values, str, objArr))).intValue();
        }

        @Override // J1.g
        public Cursor P0(String query) {
            kotlin.jvm.internal.q.g(query, "query");
            try {
                return new c(this.f2066a.j().P0(query), this.f2066a);
            } catch (Throwable th) {
                this.f2066a.e();
                throw th;
            }
        }

        @Override // J1.g
        public void Q() {
            if (this.f2066a.h() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                J1.g gVarH = this.f2066a.h();
                kotlin.jvm.internal.q.d(gVarH);
                gVarH.Q();
            } finally {
                this.f2066a.e();
            }
        }

        public final void a() {
            this.f2066a.g(g.f2074a);
        }

        @Override // J1.g
        public boolean b1() {
            if (this.f2066a.h() == null) {
                return false;
            }
            return ((Boolean) this.f2066a.g(C0049d.f2071a)).booleanValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f2066a.d();
        }

        @Override // J1.g
        public boolean f1() {
            return ((Boolean) this.f2066a.g(e.f2072a)).booleanValue();
        }

        @Override // J1.g
        public String getPath() {
            return (String) this.f2066a.g(f.f2073a);
        }

        @Override // J1.g
        public boolean isOpen() {
            J1.g gVarH = this.f2066a.h();
            if (gVarH == null) {
                return false;
            }
            return gVarH.isOpen();
        }

        @Override // J1.g
        public void q() {
            try {
                this.f2066a.j().q();
            } catch (Throwable th) {
                this.f2066a.e();
                throw th;
            }
        }

        @Override // J1.g
        public List s() {
            return (List) this.f2066a.g(C0048a.f2067a);
        }

        @Override // J1.g
        public void u(String sql) {
            kotlin.jvm.internal.q.g(sql, "sql");
            this.f2066a.g(new b(sql));
        }

        @Override // J1.g
        public Cursor u0(J1.j query) {
            kotlin.jvm.internal.q.g(query, "query");
            try {
                return new c(this.f2066a.j().u0(query), this.f2066a);
            } catch (Throwable th) {
                this.f2066a.e();
                throw th;
            }
        }
    }

    private static final class c implements Cursor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cursor f2087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0746c f2088b;

        public c(Cursor delegate, C0746c autoCloser) {
            kotlin.jvm.internal.q.g(delegate, "delegate");
            kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
            this.f2087a = delegate;
            this.f2088b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f2087a.close();
            this.f2088b.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f2087a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f2087a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f2087a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f2087a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f2087a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f2087a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f2087a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f2087a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f2087a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f2087a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f2087a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f2087a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f2087a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f2087a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return J1.c.a(this.f2087a);
        }

        @Override // android.database.Cursor
        public List getNotificationUris() {
            return J1.f.a(this.f2087a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f2087a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f2087a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f2087a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f2087a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f2087a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f2087a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f2087a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f2087a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f2087a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f2087a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f2087a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f2087a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f2087a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f2087a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f2087a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f2087a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f2087a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f2087a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f2087a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f2087a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f2087a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle extras) {
            kotlin.jvm.internal.q.g(extras, "extras");
            J1.e.a(this.f2087a, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f2087a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver cr, List uris) {
            kotlin.jvm.internal.q.g(cr, "cr");
            kotlin.jvm.internal.q.g(uris, "uris");
            J1.f.b(this.f2087a, cr, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f2087a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f2087a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public d(J1.h delegate, C0746c autoCloser) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
        this.f2063a = delegate;
        this.f2064b = autoCloser;
        autoCloser.k(getDelegate());
        this.f2065c = new a(autoCloser);
    }

    @Override // J1.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2065c.close();
    }

    @Override // J1.h
    public String getDatabaseName() {
        return this.f2063a.getDatabaseName();
    }

    @Override // F1.g
    public J1.h getDelegate() {
        return this.f2063a;
    }

    @Override // J1.h
    public J1.g getWritableDatabase() {
        this.f2065c.a();
        return this.f2065c;
    }

    @Override // J1.h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f2063a.setWriteAheadLoggingEnabled(z10);
    }

    private static final class b implements J1.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0746c f2081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f2082c;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f2083a = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke(J1.k obj) {
                kotlin.jvm.internal.q.g(obj, "obj");
                return Long.valueOf(obj.n0());
            }
        }

        /* JADX INFO: renamed from: F1.d$b$b, reason: collision with other inner class name */
        static final class C0050b extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1 f2085b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0050b(Function1 function1) {
                super(1);
                this.f2085b = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(J1.g db2) {
                kotlin.jvm.internal.q.g(db2, "db");
                J1.k kVarA0 = db2.A0(b.this.f2080a);
                b.this.d(kVarA0);
                return this.f2085b.invoke(kVarA0);
            }
        }

        static final class c extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f2086a = new c();

            c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(J1.k obj) {
                kotlin.jvm.internal.q.g(obj, "obj");
                return Integer.valueOf(obj.x());
            }
        }

        public b(String sql, C0746c autoCloser) {
            kotlin.jvm.internal.q.g(sql, "sql");
            kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
            this.f2080a = sql;
            this.f2081b = autoCloser;
            this.f2082c = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(J1.k kVar) {
            Iterator it = this.f2082c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC2399p.t();
                }
                Object obj = this.f2082c.get(i10);
                if (obj == null) {
                    kVar.Z0(i11);
                } else if (obj instanceof Long) {
                    kVar.K0(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    kVar.C(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    kVar.w0(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    kVar.M0(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        private final Object i(Function1 function1) {
            return this.f2081b.g(new C0050b(function1));
        }

        private final void j(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            if (i11 >= this.f2082c.size() && (size = this.f2082c.size()) <= i11) {
                while (true) {
                    this.f2082c.add(null);
                    if (size == i11) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.f2082c.set(i11, obj);
        }

        @Override // J1.i
        public void C(int i10, double d10) {
            j(i10, Double.valueOf(d10));
        }

        @Override // J1.i
        public void K0(int i10, long j10) {
            j(i10, Long.valueOf(j10));
        }

        @Override // J1.i
        public void M0(int i10, byte[] value) {
            kotlin.jvm.internal.q.g(value, "value");
            j(i10, value);
        }

        @Override // J1.i
        public void Z0(int i10) {
            j(i10, null);
        }

        @Override // J1.k
        public long n0() {
            return ((Number) i(a.f2083a)).longValue();
        }

        @Override // J1.i
        public void w0(int i10, String value) {
            kotlin.jvm.internal.q.g(value, "value");
            j(i10, value);
        }

        @Override // J1.k
        public int x() {
            return ((Number) i(c.f2086a)).intValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
