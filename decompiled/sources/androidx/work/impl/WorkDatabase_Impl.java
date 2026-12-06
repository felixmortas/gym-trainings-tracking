package androidx.work.impl;

import Y1.InterfaceC1033b;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import io.sentry.protocol.SentryThread;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile Y1.v f16570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile InterfaceC1033b f16571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile Y1.z f16572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile Y1.j f16573t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Y1.o f16574u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile Y1.r f16575v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile Y1.e f16576w;

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC1033b E() {
        InterfaceC1033b interfaceC1033b;
        if (this.f16571r != null) {
            return this.f16571r;
        }
        synchronized (this) {
            try {
                if (this.f16571r == null) {
                    this.f16571r = new Y1.c(this);
                }
                interfaceC1033b = this.f16571r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1033b;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.e F() {
        Y1.e eVar;
        if (this.f16576w != null) {
            return this.f16576w;
        }
        synchronized (this) {
            try {
                if (this.f16576w == null) {
                    this.f16576w = new Y1.f(this);
                }
                eVar = this.f16576w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.j G() {
        Y1.j jVar;
        if (this.f16573t != null) {
            return this.f16573t;
        }
        synchronized (this) {
            try {
                if (this.f16573t == null) {
                    this.f16573t = new Y1.k(this);
                }
                jVar = this.f16573t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.o H() {
        Y1.o oVar;
        if (this.f16574u != null) {
            return this.f16574u;
        }
        synchronized (this) {
            try {
                if (this.f16574u == null) {
                    this.f16574u = new Y1.p(this);
                }
                oVar = this.f16574u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.r I() {
        Y1.r rVar;
        if (this.f16575v != null) {
            return this.f16575v;
        }
        synchronized (this) {
            try {
                if (this.f16575v == null) {
                    this.f16575v = new Y1.s(this);
                }
                rVar = this.f16575v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.v J() {
        Y1.v vVar;
        if (this.f16570q != null) {
            return this.f16570q;
        }
        synchronized (this) {
            try {
                if (this.f16570q == null) {
                    this.f16570q = new Y1.w(this);
                }
                vVar = this.f16570q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public Y1.z K() {
        Y1.z zVar;
        if (this.f16572s != null) {
            return this.f16572s;
        }
        synchronized (this) {
            try {
                if (this.f16572s == null) {
                    this.f16572s = new Y1.A(this);
                }
                zVar = this.f16572s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    @Override // F1.u
    protected F1.o g() {
        return new F1.o(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // F1.u
    protected J1.h h(F1.f fVar) {
        return fVar.f2093c.a(J1.h.b.a(fVar.f2091a).d(fVar.f2092b).c(new F1.w(fVar, new a(16), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e")).b());
    }

    @Override // F1.u
    public List j(Map map) {
        return Arrays.asList(new C(), new D());
    }

    @Override // F1.u
    public Set o() {
        return new HashSet();
    }

    @Override // F1.u
    protected Map p() {
        HashMap map = new HashMap();
        map.put(Y1.v.class, Y1.w.y());
        map.put(InterfaceC1033b.class, Y1.c.e());
        map.put(Y1.z.class, Y1.A.e());
        map.put(Y1.j.class, Y1.k.h());
        map.put(Y1.o.class, Y1.p.c());
        map.put(Y1.r.class, Y1.s.c());
        map.put(Y1.e.class, Y1.f.c());
        map.put(Y1.g.class, Y1.h.a());
        return map;
    }

    class a extends F1.w.b {
        a(int i10) {
            super(i10);
        }

        @Override // F1.w.b
        public void a(J1.g gVar) {
            gVar.u("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            gVar.u("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            gVar.u("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            gVar.u("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.u("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.u("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            gVar.u("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.u("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            gVar.u("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.u("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        }

        @Override // F1.w.b
        public void b(J1.g gVar) {
            gVar.u("DROP TABLE IF EXISTS `Dependency`");
            gVar.u("DROP TABLE IF EXISTS `WorkSpec`");
            gVar.u("DROP TABLE IF EXISTS `WorkTag`");
            gVar.u("DROP TABLE IF EXISTS `SystemIdInfo`");
            gVar.u("DROP TABLE IF EXISTS `WorkName`");
            gVar.u("DROP TABLE IF EXISTS `WorkProgress`");
            gVar.u("DROP TABLE IF EXISTS `Preference`");
            if (((F1.u) WorkDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) WorkDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) WorkDatabase_Impl.this).f2175h.get(i10)).b(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void c(J1.g gVar) {
            if (((F1.u) WorkDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) WorkDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) WorkDatabase_Impl.this).f2175h.get(i10)).a(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void d(J1.g gVar) {
            ((F1.u) WorkDatabase_Impl.this).f2168a = gVar;
            gVar.u("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.u(gVar);
            if (((F1.u) WorkDatabase_Impl.this).f2175h != null) {
                int size = ((F1.u) WorkDatabase_Impl.this).f2175h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((F1.u.b) ((F1.u) WorkDatabase_Impl.this).f2175h.get(i10)).c(gVar);
                }
            }
        }

        @Override // F1.w.b
        public void f(J1.g gVar) throws IOException {
            H1.b.a(gVar);
        }

        @Override // F1.w.b
        public F1.w.c g(J1.g gVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new H1.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new H1.e.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new H1.e.C0069e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new H1.e.C0069e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            H1.e eVar = new H1.e("Dependency", map, hashSet, hashSet2);
            H1.e eVarA = H1.e.a(gVar, "Dependency");
            if (!eVar.equals(eVarA)) {
                return new F1.w.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
            }
            HashMap map2 = new HashMap(27);
            map2.put("id", new H1.e.a("id", "TEXT", true, 1, null, 1));
            map2.put(SentryThread.JsonKeys.STATE, new H1.e.a(SentryThread.JsonKeys.STATE, "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new H1.e.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new H1.e.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new H1.e.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new H1.e.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new H1.e.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new H1.e.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new H1.e.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new H1.e.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new H1.e.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new H1.e.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new H1.e.a("last_enqueue_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new H1.e.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new H1.e.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new H1.e.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new H1.e.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new H1.e.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new H1.e.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("required_network_type", new H1.e.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("requires_charging", new H1.e.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new H1.e.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new H1.e.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new H1.e.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new H1.e.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new H1.e.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new H1.e.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new H1.e.C0069e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new H1.e.C0069e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            H1.e eVar2 = new H1.e("WorkSpec", map2, hashSet3, hashSet4);
            H1.e eVarA2 = H1.e.a(gVar, "WorkSpec");
            if (!eVar2.equals(eVarA2)) {
                return new F1.w.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new H1.e.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new H1.e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new H1.e.C0069e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            H1.e eVar3 = new H1.e("WorkTag", map3, hashSet5, hashSet6);
            H1.e eVarA3 = H1.e.a(gVar, "WorkTag");
            if (!eVar3.equals(eVarA3)) {
                return new F1.w.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new H1.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new H1.e.a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new H1.e.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            H1.e eVar4 = new H1.e("SystemIdInfo", map4, hashSet7, new HashSet(0));
            H1.e eVarA4 = H1.e.a(gVar, "SystemIdInfo");
            if (!eVar4.equals(eVarA4)) {
                return new F1.w.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + eVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new H1.e.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new H1.e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new H1.e.C0069e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            H1.e eVar5 = new H1.e("WorkName", map5, hashSet8, hashSet9);
            H1.e eVarA5 = H1.e.a(gVar, "WorkName");
            if (!eVar5.equals(eVarA5)) {
                return new F1.w.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + eVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new H1.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put(ReactProgressBarViewManager.PROP_PROGRESS, new H1.e.a(ReactProgressBarViewManager.PROP_PROGRESS, "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new H1.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            H1.e eVar6 = new H1.e("WorkProgress", map6, hashSet10, new HashSet(0));
            H1.e eVarA6 = H1.e.a(gVar, "WorkProgress");
            if (!eVar6.equals(eVarA6)) {
                return new F1.w.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + eVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put(SubscriberAttributeKt.JSON_NAME_KEY, new H1.e.a(SubscriberAttributeKt.JSON_NAME_KEY, "TEXT", true, 1, null, 1));
            map7.put("long_value", new H1.e.a("long_value", "INTEGER", false, 0, null, 1));
            H1.e eVar7 = new H1.e("Preference", map7, new HashSet(0), new HashSet(0));
            H1.e eVarA7 = H1.e.a(gVar, "Preference");
            if (eVar7.equals(eVarA7)) {
                return new F1.w.c(true, null);
            }
            return new F1.w.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + eVarA7);
        }

        @Override // F1.w.b
        public void e(J1.g gVar) {
        }
    }
}
