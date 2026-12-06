package A5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import io.sentry.clientreport.DiscardedEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public class M implements InterfaceC0687d, B5.b, InterfaceC0686c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p222q5.c f499f = p222q5.c.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C5.a f501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5.a f502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC0688e f503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f504e;

    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f506b;

        private c(String str, String str2) {
            this.f505a = str;
            this.f506b = str2;
        }
    }

    interface d {
        Object a();
    }

    M(C5.a aVar, C5.a aVar2, AbstractC0688e abstractC0688e, U u10, Provider provider) {
        this.f500a = u10;
        this.f501b = aVar;
        this.f502c = aVar2;
        this.f503d = abstractC0688e;
        this.f504e = provider;
    }

    private Long A1(SQLiteDatabase sQLiteDatabase, p248s5.o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(D5.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) M1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: A5.n
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.B0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long B0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    private boolean C1() {
        return x1() * y1() >= this.f503d.f();
    }

    private List D1(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC0694k abstractC0694k = (AbstractC0694k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC0694k.c()))) {
                s5.i.a aVarL = abstractC0694k.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC0694k.c()))) {
                    aVarL.c(cVar.f505a, cVar.f506b);
                }
                listIterator.set(AbstractC0694k.a(abstractC0694k.c(), abstractC0694k.d(), aVarL.d()));
            }
        }
        return list;
    }

    private List E1(SQLiteDatabase sQLiteDatabase, final p248s5.o oVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lA1 = A1(sQLiteDatabase, oVar);
        if (lA1 == null) {
            return arrayList;
        }
        M1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lA1.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: A5.x
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.g1(this.f560a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map F1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((AbstractC0694k) list.get(i10)).c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        M1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: A5.z
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.R0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] G1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void H1(p287v5.a.C0644a c0644a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0644a.a(p287v5.d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] I1(long j10) {
        return (byte[]) M1(v1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: A5.B
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.b0((Cursor) obj);
            }
        });
    }

    private Object J1(d dVar, b bVar) {
        long jA = this.f502c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f502c.a() >= ((long) this.f503d.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static p222q5.c K1(String str) {
        return str == null ? f499f : p222q5.c.b(str);
    }

    private static String L1(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((AbstractC0694k) it.next()).c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static /* synthetic */ SQLiteDatabase M(Throwable th) {
        throw new B5.a("Timed out while trying to open db.", th);
    }

    static Object M1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object N0(Throwable th) {
        throw new B5.a("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object O0(String str, v5.c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) M1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.d())}), new b() { // from class: A5.y
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.d())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put(DiscardedEvent.JsonKeys.REASON, Integer.valueOf(bVar.d()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object R0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Object V(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.b(cursor.getInt(0), v5.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Integer W0(final M m10, long j10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        String[] strArr = {String.valueOf(j10)};
        M1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: A5.s
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.V(this.f554a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object X(final M m10, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        M1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: A5.v
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.v(this.f559a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean Y(M m10, p248s5.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lA1 = m10.A1(sQLiteDatabase, oVar);
        return lA1 == null ? Boolean.FALSE : (Boolean) M1(m10.v1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lA1.toString()}), new b() { // from class: A5.u
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object a0(long j10, p248s5.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(D5.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(D5.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] b0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ List d0(SQLiteDatabase sQLiteDatabase) {
        return (List) M1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: A5.K
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.o((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ p287v5.a f0(M m10, Map map, p287v5.a.C0644a c0644a, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            v5.c.b bVarR1 = m10.r1(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p287v5.c.c().c(bVarR1).b(j10).a());
        }
        m10.H1(c0644a, map);
        c0644a.e(m10.z1());
        c0644a.d(m10.w1());
        c0644a.c((String) m10.f504e.get());
        return c0644a.b();
    }

    public static /* synthetic */ Object g1(M m10, List list, p248s5.o oVar, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            s5.i.a aVarK = p248s5.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z10) {
                aVarK.h(new p248s5.h(K1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new p248s5.h(K1(cursor.getString(4)), m10.I1(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC0694k.a(j10, oVar, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ Object i1(M m10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m10.f501b.a()).execute();
        return null;
    }

    public static /* synthetic */ p287v5.f j(long j10, Cursor cursor) {
        cursor.moveToNext();
        return p287v5.f.c().c(cursor.getLong(0)).b(j10).a();
    }

    public static /* synthetic */ Long j0(M m10, p248s5.i iVar, p248s5.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m10.C1()) {
            m10.b(1L, v5.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jT1 = m10.t1(sQLiteDatabase, oVar);
        int iE = m10.f503d.e();
        byte[] bArrA = iVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jT1));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ List k(M m10, p248s5.o oVar, SQLiteDatabase sQLiteDatabase) {
        List listE1 = m10.E1(sQLiteDatabase, oVar, m10.f503d.d());
        for (p222q5.e eVar : p222q5.e.values()) {
            if (eVar != oVar.d()) {
                int iD = m10.f503d.d() - listE1.size();
                if (iD <= 0) {
                    break;
                }
                listE1.addAll(m10.E1(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return m10.D1(listE1, m10.F1(sQLiteDatabase, listE1));
    }

    public static /* synthetic */ List o(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(p248s5.o.a().b(cursor.getString(1)).d(D5.a.b(cursor.getInt(2))).c(G1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ p287v5.a o1(final M m10, String str, final Map map, final p287v5.a.C0644a c0644a, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        return (p287v5.a) M1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: A5.A
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.f0(this.f485a, map, c0644a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long p1(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ Object q0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ p287v5.f q1(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (p287v5.f) M1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: A5.D
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.j(j10, (Cursor) obj);
            }
        });
    }

    private v5.c.b r1(int i10) {
        v5.c.b bVar = v5.c.b.REASON_UNKNOWN;
        if (i10 == bVar.d()) {
            return bVar;
        }
        v5.c.b bVar2 = v5.c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.d()) {
            return bVar2;
        }
        v5.c.b bVar3 = v5.c.b.CACHE_FULL;
        if (i10 == bVar3.d()) {
            return bVar3;
        }
        v5.c.b bVar4 = v5.c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.d()) {
            return bVar4;
        }
        v5.c.b bVar5 = v5.c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.d()) {
            return bVar5;
        }
        v5.c.b bVar6 = v5.c.b.INVALID_PAYLOD;
        if (i10 == bVar6.d()) {
            return bVar6;
        }
        v5.c.b bVar7 = v5.c.b.SERVER_ERROR;
        if (i10 == bVar7.d()) {
            return bVar7;
        }
        p300w5.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    private void s1(final SQLiteDatabase sQLiteDatabase) {
        J1(new d() { // from class: A5.l
            @Override // A5.M.d
            public final Object a() {
                return M.q0(sQLiteDatabase);
            }
        }, new b() { // from class: A5.w
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.N0((Throwable) obj);
            }
        });
    }

    private long t1(SQLiteDatabase sQLiteDatabase, p248s5.o oVar) {
        Long lA1 = A1(sQLiteDatabase, oVar);
        if (lA1 != null) {
            return lA1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(D5.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ Object v(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.b(cursor.getInt(0), v5.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private p287v5.b w1() {
        return p287v5.b.b().b(p287v5.e.c().b(u1()).c(AbstractC0688e.f538a.f()).a()).a();
    }

    private long x1() {
        return v1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long y1() {
        return v1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private p287v5.f z1() {
        final long jA = this.f501b.a();
        return (p287v5.f) B1(new b() { // from class: A5.C
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.q1(jA, (SQLiteDatabase) obj);
            }
        });
    }

    Object B1(b bVar) {
        SQLiteDatabase sQLiteDatabaseV1 = v1();
        sQLiteDatabaseV1.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseV1);
            sQLiteDatabaseV1.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseV1.endTransaction();
        }
    }

    @Override // A5.InterfaceC0687d
    public AbstractC0694k C0(final p248s5.o oVar, final p248s5.i iVar) {
        p300w5.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) B1(new b() { // from class: A5.I
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.j0(this.f491a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC0694k.a(jLongValue, oVar, iVar);
    }

    @Override // A5.InterfaceC0687d
    public Iterable E() {
        return (Iterable) B1(new b() { // from class: A5.G
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.d0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // A5.InterfaceC0687d
    public boolean X0(final p248s5.o oVar) {
        return ((Boolean) B1(new b() { // from class: A5.o
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.Y(this.f546a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // A5.InterfaceC0686c
    public void a() {
        B1(new b() { // from class: A5.q
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.i1(this.f550a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // A5.InterfaceC0686c
    public void b(final long j10, final v5.c.b bVar, final String str) {
        B1(new b() { // from class: A5.r
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.O0(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f500a.close();
    }

    @Override // B5.b
    public Object d(B5.b.a aVar) {
        SQLiteDatabase sQLiteDatabaseV1 = v1();
        s1(sQLiteDatabaseV1);
        try {
            Object objExecute = aVar.execute();
            sQLiteDatabaseV1.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseV1.endTransaction();
        }
    }

    @Override // A5.InterfaceC0687d
    public int e() {
        final long jA = this.f501b.a() - this.f503d.c();
        return ((Integer) B1(new b() { // from class: A5.J
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.W0(this.f494a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // A5.InterfaceC0687d
    public long e1(p248s5.o oVar) {
        return ((Long) M1(v1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(D5.a.a(oVar.d()))}), new b() { // from class: A5.H
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.p1((Cursor) obj);
            }
        })).longValue();
    }

    @Override // A5.InterfaceC0686c
    public p287v5.a i() {
        final p287v5.a.C0644a c0644aE = p287v5.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p287v5.a) B1(new b() { // from class: A5.t
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.o1(this.f555a, str, map, c0644aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // A5.InterfaceC0687d
    public void k0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + L1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            B1(new b() { // from class: A5.L
                @Override // A5.M.b
                public final Object apply(Object obj) {
                    return M.X(this.f496a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // A5.InterfaceC0687d
    public void r(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            v1().compileStatement("DELETE FROM events WHERE _id in " + L1(iterable)).execute();
        }
    }

    @Override // A5.InterfaceC0687d
    public void r0(final p248s5.o oVar, final long j10) {
        B1(new b() { // from class: A5.p
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.a0(j10, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    long u1() {
        return x1() * y1();
    }

    SQLiteDatabase v1() {
        final U u10 = this.f500a;
        Objects.requireNonNull(u10);
        return (SQLiteDatabase) J1(new d() { // from class: A5.E
            @Override // A5.M.d
            public final Object a() {
                return u10.getWritableDatabase();
            }
        }, new b() { // from class: A5.F
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.M((Throwable) obj);
            }
        });
    }

    @Override // A5.InterfaceC0687d
    public Iterable y0(final p248s5.o oVar) {
        return (Iterable) B1(new b() { // from class: A5.m
            @Override // A5.M.b
            public final Object apply(Object obj) {
                return M.k(this.f544a, oVar, (SQLiteDatabase) obj);
            }
        });
    }
}
