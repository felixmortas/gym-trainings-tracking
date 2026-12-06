package P7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.onesignal.session.internal.outcomes.impl.m;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public class c extends SQLiteOpenHelper implements O7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5827b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f5828c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f5829d = {"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f5830a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(m mVar, Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, context, (i11 & 4) != 0 ? 9 : i10);
    }

    private final void M(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e10) {
            e10.printStackTrace();
        }
    }

    private final void V(SQLiteDatabase sQLiteDatabase) {
        this.f5830a.b(sQLiteDatabase);
    }

    private final void X(SQLiteDatabase sQLiteDatabase) {
        M(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        M(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
    }

    private final void Y(SQLiteDatabase sQLiteDatabase) {
        M(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        M(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
        M(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
    }

    private final void a0(SQLiteDatabase sQLiteDatabase) {
        M(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
    }

    private final void b0(SQLiteDatabase sQLiteDatabase) {
        M(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
        V(sQLiteDatabase);
    }

    private final void d0(SQLiteDatabase sQLiteDatabase) {
        M(sQLiteDatabase, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
    }

    private final synchronized void f0(SQLiteDatabase sQLiteDatabase) {
        this.f5830a.c(sQLiteDatabase);
        this.f5830a.a(sQLiteDatabase);
    }

    private final void i0(SQLiteDatabase sQLiteDatabase) {
        this.f5830a.d(sQLiteDatabase);
    }

    private final SQLiteDatabase k() {
        SQLiteDatabase writableDatabase;
        synchronized (f5828c) {
            try {
                writableDatabase = getWritableDatabase();
                q.d(writableDatabase);
            } catch (SQLiteCantOpenDatabaseException e10) {
                throw e10;
            } catch (SQLiteDatabaseLockedException e11) {
                throw e11;
            }
        }
        return writableDatabase;
    }

    private final SQLiteDatabase o() {
        SQLiteDatabase sQLiteDatabaseK;
        synchronized (f5828c) {
            int i10 = 0;
            while (true) {
                try {
                    sQLiteDatabaseK = k();
                } catch (SQLiteCantOpenDatabaseException e10) {
                    i10++;
                    if (i10 >= 5) {
                        throw e10;
                    }
                    SystemClock.sleep(i10 * 400);
                } catch (SQLiteDatabaseLockedException e11) {
                    i10++;
                    if (i10 >= 5) {
                        throw e11;
                    }
                    SystemClock.sleep(i10 * 400);
                }
            }
        }
        return sQLiteDatabaseK;
    }

    private final synchronized void v(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < 2 && i11 >= 2) {
            try {
                X(sQLiteDatabase);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 < 3 && i11 >= 3) {
            Y(sQLiteDatabase);
        }
        if (i10 < 4 && i11 >= 4) {
            a0(sQLiteDatabase);
        }
        if (i10 < 5 && i11 >= 5) {
            b0(sQLiteDatabase);
        }
        if (i10 == 5 && i11 >= 6) {
            V(sQLiteDatabase);
        }
        if (i10 < 7 && i11 >= 7) {
            d0(sQLiteDatabase);
        }
        if (i10 < 8 && i11 >= 8) {
            f0(sQLiteDatabase);
        }
        if (i10 < 9 && i11 >= 9) {
            i0(sQLiteDatabase);
        }
    }

    @Override // O7.b
    public void a(String table, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, Function1 action) throws IOException {
        Cursor cursorQuery;
        q.g(table, "table");
        q.g(action, "action");
        synchronized (f5828c) {
            try {
                if (str5 == null) {
                    cursorQuery = o().query(table, strArr, str, strArr2, str2, str3, str4);
                    q.f(cursorQuery, "query(...)");
                } else {
                    cursorQuery = o().query(table, strArr, str, strArr2, str2, str3, str4, str5);
                    q.f(cursorQuery, "query(...)");
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            action.invoke(new P7.a(cursorQuery));
            Gb.c.a(cursorQuery, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Gb.c.a(cursorQuery, th2);
                throw th3;
            }
        }
    }

    @Override // O7.b
    public int b(String table, ContentValues values, String str, String[] strArr) {
        String str2;
        String str3;
        q.g(table, "table");
        q.g(values, "values");
        String string = values.toString();
        q.f(string, "toString(...)");
        int iUpdate = 0;
        if (string.length() == 0) {
            return 0;
        }
        synchronized (f5828c) {
            try {
                SQLiteDatabase sQLiteDatabaseO = o();
                try {
                    try {
                        sQLiteDatabaseO.beginTransaction();
                        iUpdate = sQLiteDatabaseO.update(table, values, str, strArr);
                        sQLiteDatabaseO.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseO.endTransaction();
                        } catch (SQLiteException e10) {
                            e = e10;
                            str3 = "Error closing transaction! ";
                            com.onesignal.debug.internal.logging.a.e(str3, e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            str2 = "Error closing transaction! ";
                            com.onesignal.debug.internal.logging.a.e(str2, e);
                        }
                    } catch (Throwable th) {
                        try {
                            try {
                                sQLiteDatabaseO.endTransaction();
                            } catch (IllegalStateException e12) {
                                com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e12);
                            }
                        } catch (SQLiteException e13) {
                            com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e13);
                        }
                        throw th;
                    }
                } catch (SQLiteException e14) {
                    com.onesignal.debug.internal.logging.a.e("Error updating on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e14);
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e15) {
                        e = e15;
                        str3 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str3, e);
                    } catch (IllegalStateException e16) {
                        e = e16;
                        str2 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str2, e);
                    }
                } catch (IllegalStateException e17) {
                    com.onesignal.debug.internal.logging.a.e("Error under update transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e17);
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e18) {
                        e = e18;
                        str3 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str3, e);
                    } catch (IllegalStateException e19) {
                        e = e19;
                        str2 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str2, e);
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iUpdate;
    }

    @Override // O7.b
    public void d(String table, String str, ContentValues contentValues) {
        String str2;
        String str3;
        q.g(table, "table");
        synchronized (f5828c) {
            SQLiteDatabase sQLiteDatabaseO = o();
            try {
                try {
                    sQLiteDatabaseO.beginTransaction();
                    sQLiteDatabaseO.insertOrThrow(table, str, contentValues);
                    sQLiteDatabaseO.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        str3 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str3, e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        str2 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str2, e);
                    }
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e12) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e12);
                    } catch (IllegalStateException e13) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e13);
                    }
                    throw th;
                }
            } catch (SQLiteException e14) {
                com.onesignal.debug.internal.logging.a.e("Error inserting or throw on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e14);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e15) {
                    e = e15;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e16) {
                    e = e16;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            } catch (IllegalStateException e17) {
                com.onesignal.debug.internal.logging.a.e("Error under inserting or throw transaction under table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e17);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e18) {
                    e = e18;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e19) {
                    e = e19;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            }
            H h10 = H.f36859a;
        }
    }

    @Override // O7.b
    public void i(String table, String str, String[] strArr) {
        String str2;
        String str3;
        q.g(table, "table");
        synchronized (f5828c) {
            SQLiteDatabase sQLiteDatabaseO = o();
            try {
                try {
                    sQLiteDatabaseO.beginTransaction();
                    sQLiteDatabaseO.delete(table, str, strArr);
                    sQLiteDatabaseO.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        str3 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str3, e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        str2 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str2, e);
                    }
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e12) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e12);
                    } catch (IllegalStateException e13) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e13);
                    }
                    throw th;
                }
            } catch (SQLiteException e14) {
                com.onesignal.debug.internal.logging.a.e("Error deleting on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e14);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e15) {
                    e = e15;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e16) {
                    e = e16;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            } catch (IllegalStateException e17) {
                com.onesignal.debug.internal.logging.a.e("Error under delete transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e17);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e18) {
                    e = e18;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e19) {
                    e = e19;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            }
            H h10 = H.f36859a;
        }
    }

    @Override // O7.b
    public void j(String table, String str, ContentValues contentValues) {
        String str2;
        String str3;
        q.g(table, "table");
        synchronized (f5828c) {
            SQLiteDatabase sQLiteDatabaseO = o();
            try {
                try {
                    sQLiteDatabaseO.beginTransaction();
                    sQLiteDatabaseO.insert(table, str, contentValues);
                    sQLiteDatabaseO.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        str3 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str3, e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        str2 = "Error closing transaction! ";
                        com.onesignal.debug.internal.logging.a.e(str2, e);
                    }
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseO.endTransaction();
                    } catch (SQLiteException e12) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e12);
                    } catch (IllegalStateException e13) {
                        com.onesignal.debug.internal.logging.a.e("Error closing transaction! ", e13);
                    }
                    throw th;
                }
            } catch (SQLiteException e14) {
                com.onesignal.debug.internal.logging.a.e("Error inserting on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e14);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e15) {
                    e = e15;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e16) {
                    e = e16;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            } catch (IllegalStateException e17) {
                com.onesignal.debug.internal.logging.a.e("Error under inserting transaction under table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e17);
                try {
                    sQLiteDatabaseO.endTransaction();
                } catch (SQLiteException e18) {
                    e = e18;
                    str3 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str3, e);
                } catch (IllegalStateException e19) {
                    e = e19;
                    str2 = "Error closing transaction! ";
                    com.onesignal.debug.internal.logging.a.e(str2, e);
                }
            }
            H h10 = H.f36859a;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) {
        q.g(db2, "db");
        db2.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
        db2.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        db2.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        db2.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        for (String str : f5829d) {
            db2.execSQL(str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db2, int i10, int i11) throws IOException {
        q.g(db2, "db");
        com.onesignal.debug.internal.logging.a.x("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.", null, 2, null);
        Cursor cursorRawQuery = db2.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList<String> arrayList = new ArrayList(cursorRawQuery.getCount());
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                q.f(string, "getString(...)");
                arrayList.add(string);
            }
            for (String str : arrayList) {
                if (!Rb.m.I(str, "sqlite_", false, 2, null)) {
                    db2.execSQL("DROP TABLE IF EXISTS " + str);
                }
            }
            H h10 = H.f36859a;
            Gb.c.a(cursorRawQuery, null);
            onCreate(db2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int i10, int i11) {
        q.g(db2, "db");
        com.onesignal.debug.internal.logging.a.d("OneSignal Database onUpgrade from: " + i10 + " to: " + i11, null, 2, null);
        try {
            v(db2, i10, i11);
        } catch (SQLiteException e10) {
            com.onesignal.debug.internal.logging.a.e("Error in upgrade, migration may have already run! Skipping!", e10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m _outcomeTableProvider, Context context, int i10) {
        super(context, "OneSignal.db", (SQLiteDatabase.CursorFactory) null, i10);
        q.g(_outcomeTableProvider, "_outcomeTableProvider");
        this.f5830a = _outcomeTableProvider;
    }
}
