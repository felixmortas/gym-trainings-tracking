package Y1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F1.A f9686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F1.A f9687d;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, i iVar) {
            String str = iVar.f9681a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, str);
            }
            kVar.K0(2, iVar.a());
            kVar.K0(3, iVar.f9683c);
        }
    }

    class b extends F1.A {
        b(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    class c extends F1.A {
        c(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(F1.u uVar) {
        this.f9684a = uVar;
        this.f9685b = new a(uVar);
        this.f9686c = new b(uVar);
        this.f9687d = new c(uVar);
    }

    public static List h() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.j
    public i a(String str, int i10) {
        F1.x xVarD = F1.x.d("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        xVarD.K0(2, i10);
        this.f9684a.d();
        i iVar = null;
        String string = null;
        Cursor cursorB = H1.b.b(this.f9684a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "work_spec_id");
            int iE2 = H1.a.e(cursorB, "generation");
            int iE3 = H1.a.e(cursorB, "system_id");
            if (cursorB.moveToFirst()) {
                if (!cursorB.isNull(iE)) {
                    string = cursorB.getString(iE);
                }
                iVar = new i(string, cursorB.getInt(iE2), cursorB.getInt(iE3));
            }
            return iVar;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.j
    public i b(m mVar) {
        return j.a.a(this, mVar);
    }

    @Override // Y1.j
    public List c() {
        F1.x xVarD = F1.x.d("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f9684a.d();
        Cursor cursorB = H1.b.b(this.f9684a, xVarD, false, null);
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

    @Override // Y1.j
    public void d(i iVar) {
        this.f9684a.d();
        this.f9684a.e();
        try {
            this.f9685b.j(iVar);
            this.f9684a.B();
        } finally {
            this.f9684a.i();
        }
    }

    @Override // Y1.j
    public void e(m mVar) {
        j.a.b(this, mVar);
    }

    @Override // Y1.j
    public void f(String str, int i10) {
        this.f9684a.d();
        J1.k kVarB = this.f9686c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        kVarB.K0(2, i10);
        this.f9684a.e();
        try {
            kVarB.x();
            this.f9684a.B();
        } finally {
            this.f9684a.i();
            this.f9686c.h(kVarB);
        }
    }

    @Override // Y1.j
    public void g(String str) {
        this.f9684a.d();
        J1.k kVarB = this.f9687d.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9684a.e();
        try {
            kVarB.x();
            this.f9684a.B();
        } finally {
            this.f9684a.i();
            this.f9687d.h(kVarB);
        }
    }
}
