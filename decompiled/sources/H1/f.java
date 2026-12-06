package H1;

import J1.g;
import android.database.Cursor;
import io.sentry.Session;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    private static final Map a(g gVar, String str) throws IOException {
        Cursor cursorP0 = gVar.P0("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorP0.getColumnCount() <= 0) {
                Map mapH = L.h();
                Gb.c.a(cursorP0, null);
                return mapH;
            }
            int columnIndex = cursorP0.getColumnIndex("name");
            int columnIndex2 = cursorP0.getColumnIndex("type");
            int columnIndex3 = cursorP0.getColumnIndex("notnull");
            int columnIndex4 = cursorP0.getColumnIndex("pk");
            int columnIndex5 = cursorP0.getColumnIndex("dflt_value");
            Map mapC = L.c();
            while (cursorP0.moveToNext()) {
                String name = cursorP0.getString(columnIndex);
                String type = cursorP0.getString(columnIndex2);
                boolean z10 = cursorP0.getInt(columnIndex3) != 0;
                int i10 = cursorP0.getInt(columnIndex4);
                String string = cursorP0.getString(columnIndex5);
                q.f(name, "name");
                q.f(type, "type");
                mapC.put(name, new e.a(name, type, z10, i10, string, 2));
            }
            Map mapB = L.b(mapC);
            Gb.c.a(cursorP0, null);
            return mapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorP0, th);
                throw th2;
            }
        }
    }

    private static final List b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex(Session.JsonKeys.SEQ);
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        List listC = AbstractC2399p.c();
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(columnIndex);
            int i11 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            q.f(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            q.f(string2, "cursor.getString(toColumnIndex)");
            listC.add(new e.d(i10, i11, string, string2));
        }
        return AbstractC2399p.x0(AbstractC2399p.a(listC));
    }

    private static final Set c(g gVar, String str) throws IOException {
        Cursor cursorP0 = gVar.P0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorP0.getColumnIndex("id");
            int columnIndex2 = cursorP0.getColumnIndex(Session.JsonKeys.SEQ);
            int columnIndex3 = cursorP0.getColumnIndex("table");
            int columnIndex4 = cursorP0.getColumnIndex("on_delete");
            int columnIndex5 = cursorP0.getColumnIndex("on_update");
            List listB = b(cursorP0);
            cursorP0.moveToPosition(-1);
            Set setB = U.b();
            while (cursorP0.moveToNext()) {
                if (cursorP0.getInt(columnIndex2) == 0) {
                    int i10 = cursorP0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<e.d> arrayList3 = new ArrayList();
                    for (Object obj : listB) {
                        if (((e.d) obj).c() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (e.d dVar : arrayList3) {
                        arrayList.add(dVar.b());
                        arrayList2.add(dVar.e());
                    }
                    String string = cursorP0.getString(columnIndex3);
                    q.f(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorP0.getString(columnIndex4);
                    q.f(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorP0.getString(columnIndex5);
                    q.f(string3, "cursor.getString(onUpdateColumnIndex)");
                    setB.add(new e.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set setA = U.a(setB);
            Gb.c.a(cursorP0, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorP0, th);
                throw th2;
            }
        }
    }

    private static final e.C0069e d(g gVar, String str, boolean z10) throws IOException {
        Cursor cursorP0 = gVar.P0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorP0.getColumnIndex("seqno");
            int columnIndex2 = cursorP0.getColumnIndex("cid");
            int columnIndex3 = cursorP0.getColumnIndex("name");
            int columnIndex4 = cursorP0.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorP0.moveToNext()) {
                    if (cursorP0.getInt(columnIndex2) >= 0) {
                        int i10 = cursorP0.getInt(columnIndex);
                        String columnName = cursorP0.getString(columnIndex3);
                        String str2 = cursorP0.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i10);
                        q.f(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                q.f(collectionValues, "columnsMap.values");
                List listF0 = AbstractC2399p.F0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                q.f(collectionValues2, "ordersMap.values");
                e.C0069e c0069e = new e.C0069e(str, z10, listF0, AbstractC2399p.F0(collectionValues2));
                Gb.c.a(cursorP0, null);
                return c0069e;
            }
            Gb.c.a(cursorP0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorP0, th);
                throw th2;
            }
        }
    }

    private static final Set e(g gVar, String str) throws IOException {
        Cursor cursorP0 = gVar.P0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorP0.getColumnIndex("name");
            int columnIndex2 = cursorP0.getColumnIndex("origin");
            int columnIndex3 = cursorP0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setB = U.b();
                while (cursorP0.moveToNext()) {
                    if (q.b("c", cursorP0.getString(columnIndex2))) {
                        String name = cursorP0.getString(columnIndex);
                        boolean z10 = true;
                        if (cursorP0.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        q.f(name, "name");
                        e.C0069e c0069eD = d(gVar, name, z10);
                        if (c0069eD == null) {
                            Gb.c.a(cursorP0, null);
                            return null;
                        }
                        setB.add(c0069eD);
                    }
                }
                Set setA = U.a(setB);
                Gb.c.a(cursorP0, null);
                return setA;
            }
            Gb.c.a(cursorP0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorP0, th);
                throw th2;
            }
        }
    }

    public static final e f(g database, String tableName) {
        q.g(database, "database");
        q.g(tableName, "tableName");
        return new e(tableName, a(database, tableName), c(database, tableName), e(database, tableName));
    }
}
