package mc;

import F1.A;
import F1.x;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F1.u f32298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F1.i f32299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F1.h f32300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f32301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f32302e;

    public class a extends F1.i {
        public a(u uVar, F1.u uVar2) {
            super(uVar2);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR REPLACE INTO `work_data` (`id`,`notification`,`trigger`,`with_alarm_manager`) VALUES (?,?,?,?)";
        }

        @Override // F1.i
        public void i(J1.k kVar, Object obj) {
            v vVar = (v) obj;
            String str = vVar.f32303a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, str);
            }
            byte[] bArr = vVar.f32304b;
            if (bArr == null) {
                kVar.Z0(2);
            } else {
                kVar.M0(2, bArr);
            }
            byte[] bArr2 = vVar.f32305c;
            if (bArr2 == null) {
                kVar.Z0(3);
            } else {
                kVar.M0(3, bArr2);
            }
            Boolean bool = vVar.f32306d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                kVar.Z0(4);
            } else {
                kVar.K0(4, numValueOf.intValue());
            }
        }
    }

    public class b extends F1.h {
        public b(u uVar, F1.u uVar2) {
            super(uVar2);
        }

        @Override // F1.A
        public String e() {
            return "UPDATE OR REPLACE `work_data` SET `id` = ?,`notification` = ?,`trigger` = ?,`with_alarm_manager` = ? WHERE `id` = ?";
        }

        @Override // F1.h
        public void i(J1.k kVar, Object obj) {
            v vVar = (v) obj;
            String str = vVar.f32303a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, str);
            }
            byte[] bArr = vVar.f32304b;
            if (bArr == null) {
                kVar.Z0(2);
            } else {
                kVar.M0(2, bArr);
            }
            byte[] bArr2 = vVar.f32305c;
            if (bArr2 == null) {
                kVar.Z0(3);
            } else {
                kVar.M0(3, bArr2);
            }
            Boolean bool = vVar.f32306d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                kVar.Z0(4);
            } else {
                kVar.K0(4, numValueOf.intValue());
            }
            String str2 = vVar.f32303a;
            if (str2 == null) {
                kVar.Z0(5);
            } else {
                kVar.w0(5, str2);
            }
        }
    }

    public class c extends A {
        public c(u uVar, F1.u uVar2) {
            super(uVar2);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM work_data";
        }
    }

    public class d extends A {
        public d(u uVar, F1.u uVar2) {
            super(uVar2);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM work_data WHERE id = ?";
        }
    }

    public u(F1.u uVar) {
        this.f32298a = uVar;
        this.f32299b = new a(this, uVar);
        this.f32300c = new b(this, uVar);
        this.f32301d = new c(this, uVar);
        this.f32302e = new d(this, uVar);
    }

    @Override // mc.t
    public void a(v vVar) {
        this.f32298a.d();
        this.f32298a.e();
        try {
            this.f32300c.j(vVar);
            this.f32298a.B();
        } finally {
            this.f32298a.i();
        }
    }

    @Override // mc.t
    public void b(v vVar) {
        this.f32298a.d();
        this.f32298a.e();
        try {
            this.f32299b.j(vVar);
            this.f32298a.B();
        } finally {
            this.f32298a.i();
        }
    }

    @Override // mc.t
    public v c(String str) {
        boolean z10 = true;
        x xVarD = x.d("SELECT * from work_data WHERE id = ?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f32298a.d();
        v vVar = null;
        Boolean boolValueOf = null;
        Cursor cursorB = H1.b.b(this.f32298a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, "notification");
            int iE3 = H1.a.e(cursorB, "trigger");
            int iE4 = H1.a.e(cursorB, "with_alarm_manager");
            if (cursorB.moveToFirst()) {
                String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                byte[] blob = cursorB.isNull(iE2) ? null : cursorB.getBlob(iE2);
                byte[] blob2 = cursorB.isNull(iE3) ? null : cursorB.getBlob(iE3);
                Integer numValueOf = cursorB.isNull(iE4) ? null : Integer.valueOf(cursorB.getInt(iE4));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z10 = false;
                    }
                    boolValueOf = Boolean.valueOf(z10);
                }
                vVar = new v(string, blob, blob2, boolValueOf);
            }
            return vVar;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // mc.t
    public List d(Boolean bool) {
        Boolean boolValueOf;
        x xVarD = x.d("SELECT * FROM work_data WHERE with_alarm_manager = ?", 1);
        Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
        if (numValueOf == null) {
            xVarD.Z0(1);
        } else {
            xVarD.K0(1, numValueOf.intValue());
        }
        this.f32298a.d();
        Cursor cursorB = H1.b.b(this.f32298a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, "notification");
            int iE3 = H1.a.e(cursorB, "trigger");
            int iE4 = H1.a.e(cursorB, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                byte[] blob = cursorB.isNull(iE2) ? null : cursorB.getBlob(iE2);
                byte[] blob2 = cursorB.isNull(iE3) ? null : cursorB.getBlob(iE3);
                Integer numValueOf2 = cursorB.isNull(iE4) ? null : Integer.valueOf(cursorB.getInt(iE4));
                if (numValueOf2 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                arrayList.add(new v(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // mc.t
    public void a(String str) {
        this.f32298a.d();
        J1.k kVarB = this.f32302e.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f32298a.e();
        try {
            kVarB.x();
            this.f32298a.B();
        } finally {
            this.f32298a.i();
            this.f32302e.h(kVarB);
        }
    }

    @Override // mc.t
    public void b() {
        this.f32298a.d();
        J1.k kVarB = this.f32301d.b();
        this.f32298a.e();
        try {
            kVarB.x();
            this.f32298a.B();
        } finally {
            this.f32298a.i();
            this.f32301d.h(kVarB);
        }
    }

    @Override // mc.t
    public List a() {
        Boolean boolValueOf;
        x xVarD = x.d("SELECT * FROM work_data", 0);
        this.f32298a.d();
        Cursor cursorB = H1.b.b(this.f32298a, xVarD, false, null);
        try {
            int iE = H1.a.e(cursorB, "id");
            int iE2 = H1.a.e(cursorB, "notification");
            int iE3 = H1.a.e(cursorB, "trigger");
            int iE4 = H1.a.e(cursorB, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.isNull(iE) ? null : cursorB.getString(iE);
                byte[] blob = cursorB.isNull(iE2) ? null : cursorB.getBlob(iE2);
                byte[] blob2 = cursorB.isNull(iE3) ? null : cursorB.getBlob(iE3);
                Integer numValueOf = cursorB.isNull(iE4) ? null : Integer.valueOf(cursorB.getInt(iE4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                arrayList.add(new v(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // mc.t
    public void a(List list) {
        this.f32298a.d();
        StringBuilder sbB = H1.d.b();
        sbB.append("DELETE FROM work_data WHERE id in (");
        H1.d.a(sbB, list.size());
        sbB.append(")");
        J1.k kVarF = this.f32298a.f(sbB.toString());
        Iterator it = list.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                kVarF.Z0(i10);
            } else {
                kVarF.w0(i10, str);
            }
            i10++;
        }
        this.f32298a.e();
        try {
            kVarF.x();
            this.f32298a.B();
        } finally {
            this.f32298a.i();
        }
    }
}
