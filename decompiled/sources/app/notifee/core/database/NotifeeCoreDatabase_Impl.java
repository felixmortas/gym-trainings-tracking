package app.notifee.core.database;

import F1.f;
import F1.o;
import F1.w;
import G1.b;
import H1.e;
import J1.g;
import J1.h;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mc.t;
import mc.u;

/* JADX INFO: loaded from: classes.dex */
public final class NotifeeCoreDatabase_Impl extends NotifeeCoreDatabase {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile t f16793s;

    @Override // app.notifee.core.database.NotifeeCoreDatabase
    public t E() {
        t tVar;
        if (this.f16793s != null) {
            return this.f16793s;
        }
        synchronized (this) {
            try {
                if (this.f16793s == null) {
                    this.f16793s = new u(this);
                }
                tVar = this.f16793s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    @Override // F1.u
    public o g() {
        return new o(this, new HashMap(0), new HashMap(0), "work_data");
    }

    @Override // F1.u
    public h h(f fVar) {
        return fVar.f2093c.a(h.b.a(fVar.f2091a).d(fVar.f2092b).c(new w(fVar, new a(2), "24b2477514809255df232947ce7928c4", "1ddaa4b892e61b0f7010597ddc582ed3")).b());
    }

    @Override // F1.u
    public List j(Map map) {
        return Arrays.asList(new b[0]);
    }

    @Override // F1.u
    public Set o() {
        return new HashSet();
    }

    @Override // F1.u
    public Map p() {
        HashMap map = new HashMap();
        map.put(t.class, Collections.EMPTY_LIST);
        return map;
    }

    public class a extends w.b {
        public a(int i10) {
            super(i10);
        }

        @Override // F1.w.b
        public void a(g gVar) {
            gVar.u("CREATE TABLE IF NOT EXISTS `work_data` (`id` TEXT NOT NULL, `notification` BLOB, `trigger` BLOB, `with_alarm_manager` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))");
            gVar.u("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.u("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '24b2477514809255df232947ce7928c4')");
        }

        @Override // F1.w.b
        public void b(g gVar) {
            gVar.u("DROP TABLE IF EXISTS `work_data`");
            if (((F1.u) NotifeeCoreDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.get(i10)).b(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void c(g gVar) {
            if (((F1.u) NotifeeCoreDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.get(i10)).a(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void d(g gVar) {
            ((F1.u) NotifeeCoreDatabase_Impl.this).f2168a = gVar;
            NotifeeCoreDatabase_Impl.this.u(gVar);
            if (((F1.u) NotifeeCoreDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) NotifeeCoreDatabase_Impl.this).f2175h.get(i10)).c(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void f(g gVar) throws IOException {
            H1.b.a(gVar);
        }

        @Override // F1.w.b
        public w.c g(g gVar) {
            HashMap map = new HashMap(4);
            map.put("id", new e.a("id", "TEXT", true, 1, null, 1));
            map.put("notification", new e.a("notification", "BLOB", false, 0, null, 1));
            map.put("trigger", new e.a("trigger", "BLOB", false, 0, null, 1));
            map.put("with_alarm_manager", new e.a("with_alarm_manager", "INTEGER", true, 0, "0", 1));
            e eVar = new e("work_data", map, new HashSet(0), new HashSet(0));
            e eVarA = e.a(gVar, "work_data");
            if (eVar.equals(eVarA)) {
                return new w.c(true, null);
            }
            return new w.c(false, "work_data(app.notifee.core.database.WorkDataEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
        }

        @Override // F1.w.b
        public void e(g gVar) {
        }
    }
}
