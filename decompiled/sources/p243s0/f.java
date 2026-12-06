package p243s0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import io.sentry.SentryEnvelopeItemHeader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p191o0.AbstractC2240a;
import p217q0.a;
import p217q0.b;
import p217q0.d;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f35491c = {"name", SentryEnvelopeItemHeader.JsonKeys.LENGTH, "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f35492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35493b;

    public f(b bVar) {
        this.f35492a = bVar;
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor c() {
        AbstractC2240a.e(this.f35493b);
        return this.f35492a.getReadableDatabase().query(this.f35493b, f35491c, null, null, null, null, null);
    }

    private static String d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    public Map b() throws a {
        try {
            Cursor cursorC = c();
            try {
                HashMap map = new HashMap(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    map.put((String) AbstractC2240a.e(cursorC.getString(0)), new e(cursorC.getLong(1), cursorC.getLong(2)));
                }
                cursorC.close();
                return map;
            } catch (Throwable th) {
                if (cursorC != null) {
                    try {
                        cursorC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void e(long j10) throws a {
        try {
            String hexString = Long.toHexString(j10);
            this.f35493b = d(hexString);
            if (d.b(this.f35492a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f35492a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    d.d(writableDatabase, 2, hexString, 1);
                    a(writableDatabase, this.f35493b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f35493b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void f(String str) throws a {
        AbstractC2240a.e(this.f35493b);
        try {
            this.f35492a.getWritableDatabase().delete(this.f35493b, "name = ?", new String[]{str});
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void g(Set set) throws a {
        AbstractC2240a.e(this.f35493b);
        try {
            SQLiteDatabase writableDatabase = this.f35492a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f35493b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void h(String str, long j10, long j11) throws a {
        AbstractC2240a.e(this.f35493b);
        try {
            SQLiteDatabase writableDatabase = this.f35492a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put(SentryEnvelopeItemHeader.JsonKeys.LENGTH, Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow(this.f35493b, null, contentValues);
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }
}
