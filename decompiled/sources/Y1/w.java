package Y1;

import android.database.Cursor;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F1.h f9732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F1.A f9733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F1.A f9734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final F1.A f9735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final F1.A f9736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final F1.A f9737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F1.A f9738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final F1.A f9739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final F1.A f9740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final F1.A f9741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final F1.A f9742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final F1.A f9743n;

    class a extends F1.A {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class b extends F1.A {
        b(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class c extends F1.A {
        c(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    class d extends F1.A {
        d(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    class e extends F1.i {
        e(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, u uVar) throws Throwable {
            String str = uVar.f9708a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, str);
            }
            B b10 = B.f9666a;
            kVar.K0(2, B.j(uVar.f9709b));
            String str2 = uVar.f9710c;
            if (str2 == null) {
                kVar.Z0(3);
            } else {
                kVar.w0(3, str2);
            }
            String str3 = uVar.f9711d;
            if (str3 == null) {
                kVar.Z0(4);
            } else {
                kVar.w0(4, str3);
            }
            byte[] bArrP = androidx.work.b.p(uVar.f9712e);
            if (bArrP == null) {
                kVar.Z0(5);
            } else {
                kVar.M0(5, bArrP);
            }
            byte[] bArrP2 = androidx.work.b.p(uVar.f9713f);
            if (bArrP2 == null) {
                kVar.Z0(6);
            } else {
                kVar.M0(6, bArrP2);
            }
            kVar.K0(7, uVar.f9714g);
            kVar.K0(8, uVar.f9715h);
            kVar.K0(9, uVar.f9716i);
            kVar.K0(10, uVar.f9718k);
            kVar.K0(11, B.a(uVar.f9719l));
            kVar.K0(12, uVar.f9720m);
            kVar.K0(13, uVar.f9721n);
            kVar.K0(14, uVar.f9722o);
            kVar.K0(15, uVar.f9723p);
            kVar.K0(16, uVar.f9724q ? 1L : 0L);
            kVar.K0(17, B.h(uVar.f9725r));
            kVar.K0(18, uVar.g());
            kVar.K0(19, uVar.f());
            T1.b bVar = uVar.f9717j;
            if (bVar == null) {
                kVar.Z0(20);
                kVar.Z0(21);
                kVar.Z0(22);
                kVar.Z0(23);
                kVar.Z0(24);
                kVar.Z0(25);
                kVar.Z0(26);
                kVar.Z0(27);
                return;
            }
            kVar.K0(20, B.g(bVar.d()));
            kVar.K0(21, bVar.g() ? 1L : 0L);
            kVar.K0(22, bVar.h() ? 1L : 0L);
            kVar.K0(23, bVar.f() ? 1L : 0L);
            kVar.K0(24, bVar.i() ? 1L : 0L);
            kVar.K0(25, bVar.b());
            kVar.K0(26, bVar.a());
            byte[] bArrI = B.i(bVar.c());
            if (bArrI == null) {
                kVar.Z0(27);
            } else {
                kVar.M0(27, bArrI);
            }
        }
    }

    class f extends F1.h {
        f(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // F1.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, u uVar) throws Throwable {
            String str = uVar.f9708a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, str);
            }
            B b10 = B.f9666a;
            kVar.K0(2, B.j(uVar.f9709b));
            String str2 = uVar.f9710c;
            if (str2 == null) {
                kVar.Z0(3);
            } else {
                kVar.w0(3, str2);
            }
            String str3 = uVar.f9711d;
            if (str3 == null) {
                kVar.Z0(4);
            } else {
                kVar.w0(4, str3);
            }
            byte[] bArrP = androidx.work.b.p(uVar.f9712e);
            if (bArrP == null) {
                kVar.Z0(5);
            } else {
                kVar.M0(5, bArrP);
            }
            byte[] bArrP2 = androidx.work.b.p(uVar.f9713f);
            if (bArrP2 == null) {
                kVar.Z0(6);
            } else {
                kVar.M0(6, bArrP2);
            }
            kVar.K0(7, uVar.f9714g);
            kVar.K0(8, uVar.f9715h);
            kVar.K0(9, uVar.f9716i);
            kVar.K0(10, uVar.f9718k);
            kVar.K0(11, B.a(uVar.f9719l));
            kVar.K0(12, uVar.f9720m);
            kVar.K0(13, uVar.f9721n);
            kVar.K0(14, uVar.f9722o);
            kVar.K0(15, uVar.f9723p);
            kVar.K0(16, uVar.f9724q ? 1L : 0L);
            kVar.K0(17, B.h(uVar.f9725r));
            kVar.K0(18, uVar.g());
            kVar.K0(19, uVar.f());
            T1.b bVar = uVar.f9717j;
            if (bVar != null) {
                kVar.K0(20, B.g(bVar.d()));
                kVar.K0(21, bVar.g() ? 1L : 0L);
                kVar.K0(22, bVar.h() ? 1L : 0L);
                kVar.K0(23, bVar.f() ? 1L : 0L);
                kVar.K0(24, bVar.i() ? 1L : 0L);
                kVar.K0(25, bVar.b());
                kVar.K0(26, bVar.a());
                byte[] bArrI = B.i(bVar.c());
                if (bArrI == null) {
                    kVar.Z0(27);
                } else {
                    kVar.M0(27, bArrI);
                }
            } else {
                kVar.Z0(20);
                kVar.Z0(21);
                kVar.Z0(22);
                kVar.Z0(23);
                kVar.Z0(24);
                kVar.Z0(25);
                kVar.Z0(26);
                kVar.Z0(27);
            }
            String str4 = uVar.f9708a;
            if (str4 == null) {
                kVar.Z0(28);
            } else {
                kVar.w0(28, str4);
            }
        }
    }

    class g extends F1.A {
        g(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class h extends F1.A {
        h(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    class i extends F1.A {
        i(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    class j extends F1.A {
        j(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class k extends F1.A {
        k(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    class l extends F1.A {
        l(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    class m extends F1.A {
        m(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public w(F1.u uVar) {
        this.f9730a = uVar;
        this.f9731b = new e(uVar);
        this.f9732c = new f(uVar);
        this.f9733d = new g(uVar);
        this.f9734e = new h(uVar);
        this.f9735f = new i(uVar);
        this.f9736g = new j(uVar);
        this.f9737h = new k(uVar);
        this.f9738i = new l(uVar);
        this.f9739j = new m(uVar);
        this.f9740k = new a(uVar);
        this.f9741l = new b(uVar);
        this.f9742m = new c(uVar);
        this.f9743n = new d(uVar);
    }

    public static List y() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.v
    public void a(String str) {
        this.f9730a.d();
        J1.k kVarB = this.f9733d.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9730a.e();
        try {
            kVarB.x();
            this.f9730a.B();
        } finally {
            this.f9730a.i();
            this.f9733d.h(kVarB);
        }
    }

    @Override // Y1.v
    public void b(u uVar) {
        this.f9730a.d();
        this.f9730a.e();
        try {
            this.f9731b.j(uVar);
            this.f9730a.B();
        } finally {
            this.f9730a.i();
        }
    }

    @Override // Y1.v
    public void c() {
        this.f9730a.d();
        J1.k kVarB = this.f9742m.b();
        this.f9730a.e();
        try {
            kVarB.x();
            this.f9730a.B();
        } finally {
            this.f9730a.i();
            this.f9742m.h(kVarB);
        }
    }

    @Override // Y1.v
    public void d(String str) {
        this.f9730a.d();
        J1.k kVarB = this.f9735f.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9730a.e();
        try {
            kVarB.x();
            this.f9730a.B();
        } finally {
            this.f9730a.i();
            this.f9735f.h(kVarB);
        }
    }

    @Override // Y1.v
    public List e(long j10) throws Throwable {
        F1.x xVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        xVarD.K0(1, j10);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                int i10 = iE14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                    T1.u uVarF = B.f(cursorB.getInt(iE2));
                    String string2 = cursorB.isNull(iE3) ? null : cursorB.getString(iE3);
                    String string3 = cursorB.isNull(iE4) ? null : cursorB.getString(iE4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6));
                    long j11 = cursorB.getLong(iE7);
                    long j12 = cursorB.getLong(iE8);
                    long j13 = cursorB.getLong(iE9);
                    int i11 = cursorB.getInt(iE10);
                    T1.a aVarC = B.c(cursorB.getInt(iE11));
                    long j14 = cursorB.getLong(iE12);
                    long j15 = cursorB.getLong(iE13);
                    int i12 = i10;
                    long j16 = cursorB.getLong(i12);
                    int i13 = iE;
                    int i14 = iE15;
                    long j17 = cursorB.getLong(i14);
                    iE15 = i14;
                    int i15 = iE16;
                    boolean z10 = cursorB.getInt(i15) != 0;
                    iE16 = i15;
                    int i16 = iE17;
                    T1.o oVarE = B.e(cursorB.getInt(i16));
                    iE17 = i16;
                    int i17 = iE18;
                    int i18 = cursorB.getInt(i17);
                    iE18 = i17;
                    int i19 = iE19;
                    int i20 = cursorB.getInt(i19);
                    iE19 = i19;
                    int i21 = iE20;
                    T1.l lVarD = B.d(cursorB.getInt(i21));
                    iE20 = i21;
                    int i22 = iE21;
                    boolean z11 = cursorB.getInt(i22) != 0;
                    iE21 = i22;
                    int i23 = iE22;
                    boolean z12 = cursorB.getInt(i23) != 0;
                    iE22 = i23;
                    int i24 = iE23;
                    boolean z13 = cursorB.getInt(i24) != 0;
                    iE23 = i24;
                    int i25 = iE24;
                    boolean z14 = cursorB.getInt(i25) != 0;
                    iE24 = i25;
                    int i26 = iE25;
                    long j18 = cursorB.getLong(i26);
                    iE25 = i26;
                    int i27 = iE26;
                    long j19 = cursorB.getLong(i27);
                    iE26 = i27;
                    int i28 = iE27;
                    iE27 = i28;
                    arrayList.add(new u(string, uVarF, string2, string3, bVarH, bVarH2, j11, j12, j13, new T1.b(lVarD, z11, z12, z13, z14, j18, j19, B.b(cursorB.isNull(i28) ? null : cursorB.getBlob(i28))), i11, aVarC, j14, j15, j16, j17, z10, oVarE, i18, i20));
                    iE = i13;
                    i10 = i12;
                }
                cursorB.close();
                xVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public List f() throws Throwable {
        F1.x xVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                int i10 = iE14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                    T1.u uVarF = B.f(cursorB.getInt(iE2));
                    String string2 = cursorB.isNull(iE3) ? null : cursorB.getString(iE3);
                    String string3 = cursorB.isNull(iE4) ? null : cursorB.getString(iE4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6));
                    long j10 = cursorB.getLong(iE7);
                    long j11 = cursorB.getLong(iE8);
                    long j12 = cursorB.getLong(iE9);
                    int i11 = cursorB.getInt(iE10);
                    T1.a aVarC = B.c(cursorB.getInt(iE11));
                    long j13 = cursorB.getLong(iE12);
                    long j14 = cursorB.getLong(iE13);
                    int i12 = i10;
                    long j15 = cursorB.getLong(i12);
                    int i13 = iE;
                    int i14 = iE15;
                    long j16 = cursorB.getLong(i14);
                    iE15 = i14;
                    int i15 = iE16;
                    boolean z10 = cursorB.getInt(i15) != 0;
                    iE16 = i15;
                    int i16 = iE17;
                    T1.o oVarE = B.e(cursorB.getInt(i16));
                    iE17 = i16;
                    int i17 = iE18;
                    int i18 = cursorB.getInt(i17);
                    iE18 = i17;
                    int i19 = iE19;
                    int i20 = cursorB.getInt(i19);
                    iE19 = i19;
                    int i21 = iE20;
                    T1.l lVarD = B.d(cursorB.getInt(i21));
                    iE20 = i21;
                    int i22 = iE21;
                    boolean z11 = cursorB.getInt(i22) != 0;
                    iE21 = i22;
                    int i23 = iE22;
                    boolean z12 = cursorB.getInt(i23) != 0;
                    iE22 = i23;
                    int i24 = iE23;
                    boolean z13 = cursorB.getInt(i24) != 0;
                    iE23 = i24;
                    int i25 = iE24;
                    boolean z14 = cursorB.getInt(i25) != 0;
                    iE24 = i25;
                    int i26 = iE25;
                    long j17 = cursorB.getLong(i26);
                    iE25 = i26;
                    int i27 = iE26;
                    long j18 = cursorB.getLong(i27);
                    iE26 = i27;
                    int i28 = iE27;
                    iE27 = i28;
                    arrayList.add(new u(string, uVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new T1.b(lVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i28) ? null : cursorB.getBlob(i28))), i11, aVarC, j13, j14, j15, j16, z10, oVarE, i18, i20));
                    iE = i13;
                    i10 = i12;
                }
                cursorB.close();
                xVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public List g(String str) {
        F1.x xVarD = F1.x.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.isNull(0) ? null : cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public T1.u h(String str) {
        F1.x xVarD = F1.x.d("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        T1.u uVarF = null;
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            if (cursorB.moveToFirst()) {
                Integer numValueOf = cursorB.isNull(0) ? null : Integer.valueOf(cursorB.getInt(0));
                if (numValueOf != null) {
                    B b10 = B.f9666a;
                    uVarF = B.f(numValueOf.intValue());
                }
            }
            return uVarF;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public u i(String str) throws Throwable {
        F1.x xVar;
        u uVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                if (cursorB.moveToFirst()) {
                    uVar = new u(cursorB.isNull(iE) ? null : cursorB.getString(iE), B.f(cursorB.getInt(iE2)), cursorB.isNull(iE3) ? null : cursorB.getString(iE3), cursorB.isNull(iE4) ? null : cursorB.getString(iE4), androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5)), androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6)), cursorB.getLong(iE7), cursorB.getLong(iE8), cursorB.getLong(iE9), new T1.b(B.d(cursorB.getInt(iE20)), cursorB.getInt(iE21) != 0, cursorB.getInt(iE22) != 0, cursorB.getInt(iE23) != 0, cursorB.getInt(iE24) != 0, cursorB.getLong(iE25), cursorB.getLong(iE26), B.b(cursorB.isNull(iE27) ? null : cursorB.getBlob(iE27))), cursorB.getInt(iE10), B.c(cursorB.getInt(iE11)), cursorB.getLong(iE12), cursorB.getLong(iE13), cursorB.getLong(iE14), cursorB.getLong(iE15), cursorB.getInt(iE16) != 0, B.e(cursorB.getInt(iE17)), cursorB.getInt(iE18), cursorB.getInt(iE19));
                } else {
                    uVar = null;
                }
                cursorB.close();
                xVar.k();
                return uVar;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public void j(String str, long j10) {
        this.f9730a.d();
        J1.k kVarB = this.f9737h.b();
        kVarB.K0(1, j10);
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.w0(2, str);
        }
        this.f9730a.e();
        try {
            kVarB.x();
            this.f9730a.B();
        } finally {
            this.f9730a.i();
            this.f9737h.h(kVarB);
        }
    }

    @Override // Y1.v
    public void k(u uVar) {
        this.f9730a.d();
        this.f9730a.e();
        try {
            this.f9732c.j(uVar);
            this.f9730a.B();
        } finally {
            this.f9730a.i();
        }
    }

    @Override // Y1.v
    public List l(String str) {
        F1.x xVarD = F1.x.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.isNull(0) ? null : cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public List m(String str) {
        F1.x xVarD = F1.x.d("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.h(cursorB.isNull(0) ? null : cursorB.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public List n(int i10) throws Throwable {
        F1.x xVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        xVarD.K0(1, i10);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                int i11 = iE14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                    T1.u uVarF = B.f(cursorB.getInt(iE2));
                    String string2 = cursorB.isNull(iE3) ? null : cursorB.getString(iE3);
                    String string3 = cursorB.isNull(iE4) ? null : cursorB.getString(iE4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6));
                    long j10 = cursorB.getLong(iE7);
                    long j11 = cursorB.getLong(iE8);
                    long j12 = cursorB.getLong(iE9);
                    int i12 = cursorB.getInt(iE10);
                    T1.a aVarC = B.c(cursorB.getInt(iE11));
                    long j13 = cursorB.getLong(iE12);
                    long j14 = cursorB.getLong(iE13);
                    int i13 = i11;
                    long j15 = cursorB.getLong(i13);
                    int i14 = iE;
                    int i15 = iE15;
                    long j16 = cursorB.getLong(i15);
                    iE15 = i15;
                    int i16 = iE16;
                    boolean z10 = cursorB.getInt(i16) != 0;
                    iE16 = i16;
                    int i17 = iE17;
                    T1.o oVarE = B.e(cursorB.getInt(i17));
                    iE17 = i17;
                    int i18 = iE18;
                    int i19 = cursorB.getInt(i18);
                    iE18 = i18;
                    int i20 = iE19;
                    int i21 = cursorB.getInt(i20);
                    iE19 = i20;
                    int i22 = iE20;
                    T1.l lVarD = B.d(cursorB.getInt(i22));
                    iE20 = i22;
                    int i23 = iE21;
                    boolean z11 = cursorB.getInt(i23) != 0;
                    iE21 = i23;
                    int i24 = iE22;
                    boolean z12 = cursorB.getInt(i24) != 0;
                    iE22 = i24;
                    int i25 = iE23;
                    boolean z13 = cursorB.getInt(i25) != 0;
                    iE23 = i25;
                    int i26 = iE24;
                    boolean z14 = cursorB.getInt(i26) != 0;
                    iE24 = i26;
                    int i27 = iE25;
                    long j17 = cursorB.getLong(i27);
                    iE25 = i27;
                    int i28 = iE26;
                    long j18 = cursorB.getLong(i28);
                    iE26 = i28;
                    int i29 = iE27;
                    iE27 = i29;
                    arrayList.add(new u(string, uVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new T1.b(lVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i29) ? null : cursorB.getBlob(i29))), i12, aVarC, j13, j14, j15, j16, z10, oVarE, i19, i21));
                    iE = i14;
                    i11 = i13;
                }
                cursorB.close();
                xVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public int o() {
        this.f9730a.d();
        J1.k kVarB = this.f9741l.b();
        this.f9730a.e();
        try {
            int iX = kVarB.x();
            this.f9730a.B();
            return iX;
        } finally {
            this.f9730a.i();
            this.f9741l.h(kVarB);
        }
    }

    @Override // Y1.v
    public int p(String str, long j10) {
        this.f9730a.d();
        J1.k kVarB = this.f9740k.b();
        kVarB.K0(1, j10);
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.w0(2, str);
        }
        this.f9730a.e();
        try {
            int iX = kVarB.x();
            this.f9730a.B();
            return iX;
        } finally {
            this.f9730a.i();
            this.f9740k.h(kVarB);
        }
    }

    @Override // Y1.v
    public List q(String str) {
        F1.x xVarD = F1.x.d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(new u.b(cursorB.isNull(0) ? null : cursorB.getString(0), B.f(cursorB.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public List r(int i10) throws Throwable {
        F1.x xVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        xVarD.K0(1, i10);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                int i11 = iE14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                    T1.u uVarF = B.f(cursorB.getInt(iE2));
                    String string2 = cursorB.isNull(iE3) ? null : cursorB.getString(iE3);
                    String string3 = cursorB.isNull(iE4) ? null : cursorB.getString(iE4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6));
                    long j10 = cursorB.getLong(iE7);
                    long j11 = cursorB.getLong(iE8);
                    long j12 = cursorB.getLong(iE9);
                    int i12 = cursorB.getInt(iE10);
                    T1.a aVarC = B.c(cursorB.getInt(iE11));
                    long j13 = cursorB.getLong(iE12);
                    long j14 = cursorB.getLong(iE13);
                    int i13 = i11;
                    long j15 = cursorB.getLong(i13);
                    int i14 = iE;
                    int i15 = iE15;
                    long j16 = cursorB.getLong(i15);
                    iE15 = i15;
                    int i16 = iE16;
                    boolean z10 = cursorB.getInt(i16) != 0;
                    iE16 = i16;
                    int i17 = iE17;
                    T1.o oVarE = B.e(cursorB.getInt(i17));
                    iE17 = i17;
                    int i18 = iE18;
                    int i19 = cursorB.getInt(i18);
                    iE18 = i18;
                    int i20 = iE19;
                    int i21 = cursorB.getInt(i20);
                    iE19 = i20;
                    int i22 = iE20;
                    T1.l lVarD = B.d(cursorB.getInt(i22));
                    iE20 = i22;
                    int i23 = iE21;
                    boolean z11 = cursorB.getInt(i23) != 0;
                    iE21 = i23;
                    int i24 = iE22;
                    boolean z12 = cursorB.getInt(i24) != 0;
                    iE22 = i24;
                    int i25 = iE23;
                    boolean z13 = cursorB.getInt(i25) != 0;
                    iE23 = i25;
                    int i26 = iE24;
                    boolean z14 = cursorB.getInt(i26) != 0;
                    iE24 = i26;
                    int i27 = iE25;
                    long j17 = cursorB.getLong(i27);
                    iE25 = i27;
                    int i28 = iE26;
                    long j18 = cursorB.getLong(i28);
                    iE26 = i28;
                    int i29 = iE27;
                    iE27 = i29;
                    arrayList.add(new u(string, uVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new T1.b(lVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i29) ? null : cursorB.getBlob(i29))), i12, aVarC, j13, j14, j15, j16, z10, oVarE, i19, i21));
                    iE = i14;
                    i11 = i13;
                }
                cursorB.close();
                xVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public void s(String str, androidx.work.b bVar) throws Throwable {
        this.f9730a.d();
        J1.k kVarB = this.f9736g.b();
        byte[] bArrP = androidx.work.b.p(bVar);
        if (bArrP == null) {
            kVarB.Z0(1);
        } else {
            kVarB.M0(1, bArrP);
        }
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.w0(2, str);
        }
        this.f9730a.e();
        try {
            kVarB.x();
            this.f9730a.B();
        } finally {
            this.f9730a.i();
            this.f9736g.h(kVarB);
        }
    }

    @Override // Y1.v
    public int t(T1.u uVar, String str) {
        this.f9730a.d();
        J1.k kVarB = this.f9734e.b();
        kVarB.K0(1, B.j(uVar));
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.w0(2, str);
        }
        this.f9730a.e();
        try {
            int iX = kVarB.x();
            this.f9730a.B();
            return iX;
        } finally {
            this.f9730a.i();
            this.f9734e.h(kVarB);
        }
    }

    @Override // Y1.v
    public List u() throws Throwable {
        F1.x xVar;
        F1.x xVarD = F1.x.d("SELECT * FROM workspec WHERE state=1", 0);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, SentryThread.JsonKeys.STATE);
            int iE3 = H1.a.e(cursorB, "worker_class_name");
            int iE4 = H1.a.e(cursorB, "input_merger_class_name");
            int iE5 = H1.a.e(cursorB, "input");
            int iE6 = H1.a.e(cursorB, "output");
            int iE7 = H1.a.e(cursorB, "initial_delay");
            int iE8 = H1.a.e(cursorB, "interval_duration");
            int iE9 = H1.a.e(cursorB, "flex_duration");
            int iE10 = H1.a.e(cursorB, "run_attempt_count");
            int iE11 = H1.a.e(cursorB, "backoff_policy");
            int iE12 = H1.a.e(cursorB, "backoff_delay_duration");
            int iE13 = H1.a.e(cursorB, "last_enqueue_time");
            int iE14 = H1.a.e(cursorB, "minimum_retention_duration");
            xVar = xVarD;
            try {
                int iE15 = H1.a.e(cursorB, "schedule_requested_at");
                int iE16 = H1.a.e(cursorB, "run_in_foreground");
                int iE17 = H1.a.e(cursorB, "out_of_quota_policy");
                int iE18 = H1.a.e(cursorB, "period_count");
                int iE19 = H1.a.e(cursorB, "generation");
                int iE20 = H1.a.e(cursorB, "required_network_type");
                int iE21 = H1.a.e(cursorB, "requires_charging");
                int iE22 = H1.a.e(cursorB, "requires_device_idle");
                int iE23 = H1.a.e(cursorB, "requires_battery_not_low");
                int iE24 = H1.a.e(cursorB, "requires_storage_not_low");
                int iE25 = H1.a.e(cursorB, "trigger_content_update_delay");
                int iE26 = H1.a.e(cursorB, "trigger_max_content_delay");
                int iE27 = H1.a.e(cursorB, "content_uri_triggers");
                int i10 = iE14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                    T1.u uVarF = B.f(cursorB.getInt(iE2));
                    String string2 = cursorB.isNull(iE3) ? null : cursorB.getString(iE3);
                    String string3 = cursorB.isNull(iE4) ? null : cursorB.getString(iE4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iE5) ? null : cursorB.getBlob(iE5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iE6) ? null : cursorB.getBlob(iE6));
                    long j10 = cursorB.getLong(iE7);
                    long j11 = cursorB.getLong(iE8);
                    long j12 = cursorB.getLong(iE9);
                    int i11 = cursorB.getInt(iE10);
                    T1.a aVarC = B.c(cursorB.getInt(iE11));
                    long j13 = cursorB.getLong(iE12);
                    long j14 = cursorB.getLong(iE13);
                    int i12 = i10;
                    long j15 = cursorB.getLong(i12);
                    int i13 = iE;
                    int i14 = iE15;
                    long j16 = cursorB.getLong(i14);
                    iE15 = i14;
                    int i15 = iE16;
                    boolean z10 = cursorB.getInt(i15) != 0;
                    iE16 = i15;
                    int i16 = iE17;
                    T1.o oVarE = B.e(cursorB.getInt(i16));
                    iE17 = i16;
                    int i17 = iE18;
                    int i18 = cursorB.getInt(i17);
                    iE18 = i17;
                    int i19 = iE19;
                    int i20 = cursorB.getInt(i19);
                    iE19 = i19;
                    int i21 = iE20;
                    T1.l lVarD = B.d(cursorB.getInt(i21));
                    iE20 = i21;
                    int i22 = iE21;
                    boolean z11 = cursorB.getInt(i22) != 0;
                    iE21 = i22;
                    int i23 = iE22;
                    boolean z12 = cursorB.getInt(i23) != 0;
                    iE22 = i23;
                    int i24 = iE23;
                    boolean z13 = cursorB.getInt(i24) != 0;
                    iE23 = i24;
                    int i25 = iE24;
                    boolean z14 = cursorB.getInt(i25) != 0;
                    iE24 = i25;
                    int i26 = iE25;
                    long j17 = cursorB.getLong(i26);
                    iE25 = i26;
                    int i27 = iE26;
                    long j18 = cursorB.getLong(i27);
                    iE26 = i27;
                    int i28 = iE27;
                    iE27 = i28;
                    arrayList.add(new u(string, uVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new T1.b(lVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i28) ? null : cursorB.getBlob(i28))), i11, aVarC, j13, j14, j15, j16, z10, oVarE, i18, i20));
                    iE = i13;
                    i10 = i12;
                }
                cursorB.close();
                xVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarD;
        }
    }

    @Override // Y1.v
    public boolean v() {
        boolean z10 = false;
        F1.x xVarD = F1.x.d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f9730a.d();
        Cursor cursorB = H1.b.b(this.f9730a, xVarD, false, null);
        try {
            if (cursorB.moveToFirst() && cursorB.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.v
    public int w(String str) {
        this.f9730a.d();
        J1.k kVarB = this.f9739j.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9730a.e();
        try {
            int iX = kVarB.x();
            this.f9730a.B();
            return iX;
        } finally {
            this.f9730a.i();
            this.f9739j.h(kVarB);
        }
    }

    @Override // Y1.v
    public int x(String str) {
        this.f9730a.d();
        J1.k kVarB = this.f9738i.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9730a.e();
        try {
            int iX = kVarB.x();
            this.f9730a.B();
            return iX;
        } finally {
            this.f9730a.i();
            this.f9738i.h(kVarB);
        }
    }
}
