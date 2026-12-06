package K1;

import J1.j;
import J1.k;
import Jb.o;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes.dex */
public final class c implements J1.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4197c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f4198d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f4199e = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f4200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4201b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends r implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f4202a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar) {
            super(4);
            this.f4202a = jVar;
        }

        @Override // Jb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteCursor invoke(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            j jVar = this.f4202a;
            q.d(sQLiteQuery);
            jVar.b(new g(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public c(SQLiteDatabase delegate) {
        q.g(delegate, "delegate");
        this.f4200a = delegate;
        this.f4201b = delegate.getAttachedDbs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor i(o tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        q.g(tmp0, "$tmp0");
        return (Cursor) tmp0.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor j(j query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        q.g(query, "$query");
        q.d(sQLiteQuery);
        query.b(new g(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // J1.g
    public Cursor A(final j query, CancellationSignal cancellationSignal) {
        q.g(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f4200a;
        String strA = query.a();
        String[] strArr = f4199e;
        q.d(cancellationSignal);
        return J1.b.c(sQLiteDatabase, strA, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: K1.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return c.j(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }

    @Override // J1.g
    public k A0(String sql) {
        q.g(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f4200a.compileStatement(sql);
        q.f(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new h(sQLiteStatementCompileStatement);
    }

    @Override // J1.g
    public void J() {
        this.f4200a.setTransactionSuccessful();
    }

    @Override // J1.g
    public void K(String sql, Object[] bindArgs) {
        q.g(sql, "sql");
        q.g(bindArgs, "bindArgs");
        this.f4200a.execSQL(sql, bindArgs);
    }

    @Override // J1.g
    public void L() {
        this.f4200a.beginTransactionNonExclusive();
    }

    @Override // J1.g
    public int L0(String table, int i10, ContentValues values, String str, Object[] objArr) {
        q.g(table, "table");
        q.g(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append(f4198d[i10]);
        sb2.append(table);
        sb2.append(" SET ");
        int i11 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i11 > 0 ? com.amazon.a.a.o.b.f.f17904a : "");
            sb2.append(str2);
            objArr2[i11] = values.get(str2);
            sb2.append("=?");
            i11++;
        }
        if (objArr != null) {
            for (int i12 = size; i12 < length; i12++) {
                objArr2[i12] = objArr[i12 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        String string = sb2.toString();
        q.f(string, "StringBuilder().apply(builderAction).toString()");
        k kVarA0 = A0(string);
        J1.a.f4120c.b(kVarA0, objArr2);
        return kVarA0.x();
    }

    @Override // J1.g
    public Cursor P0(String query) {
        q.g(query, "query");
        return u0(new J1.a(query));
    }

    @Override // J1.g
    public void Q() {
        this.f4200a.endTransaction();
    }

    @Override // J1.g
    public boolean b1() {
        return this.f4200a.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4200a.close();
    }

    public final boolean d(SQLiteDatabase sqLiteDatabase) {
        q.g(sqLiteDatabase, "sqLiteDatabase");
        return q.b(this.f4200a, sqLiteDatabase);
    }

    @Override // J1.g
    public boolean f1() {
        return J1.b.b(this.f4200a);
    }

    @Override // J1.g
    public String getPath() {
        return this.f4200a.getPath();
    }

    @Override // J1.g
    public boolean isOpen() {
        return this.f4200a.isOpen();
    }

    @Override // J1.g
    public void q() {
        this.f4200a.beginTransaction();
    }

    @Override // J1.g
    public List s() {
        return this.f4201b;
    }

    @Override // J1.g
    public void u(String sql) {
        q.g(sql, "sql");
        this.f4200a.execSQL(sql);
    }

    @Override // J1.g
    public Cursor u0(j query) {
        q.g(query, "query");
        final b bVar = new b(query);
        Cursor cursorRawQueryWithFactory = this.f4200a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: K1.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return c.i(bVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.a(), f4199e, null);
        q.f(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }
}
