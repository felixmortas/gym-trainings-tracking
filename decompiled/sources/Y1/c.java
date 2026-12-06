package Y1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC1033b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9674b;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, C1032a c1032a) {
            if (c1032a.b() == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, c1032a.b());
            }
            if (c1032a.a() == null) {
                kVar.Z0(2);
            } else {
                kVar.w0(2, c1032a.a());
            }
        }
    }

    public c(F1.u uVar) {
        this.f9673a = uVar;
        this.f9674b = new a(uVar);
    }

    public static List e() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.InterfaceC1033b
    public void a(C1032a c1032a) {
        this.f9673a.d();
        this.f9673a.e();
        try {
            this.f9674b.j(c1032a);
            this.f9673a.B();
        } finally {
            this.f9673a.i();
        }
    }

    @Override // Y1.InterfaceC1033b
    public List b(String str) {
        F1.x xVarD = F1.x.d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9673a.d();
        Cursor cursorB = H1.b.b(this.f9673a, xVarD, false, null);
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

    @Override // Y1.InterfaceC1033b
    public boolean c(String str) {
        F1.x xVarD = F1.x.d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9673a.d();
        boolean z10 = false;
        Cursor cursorB = H1.b.b(this.f9673a, xVarD, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }

    @Override // Y1.InterfaceC1033b
    public boolean d(String str) {
        F1.x xVarD = F1.x.d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9673a.d();
        boolean z10 = false;
        Cursor cursorB = H1.b.b(this.f9673a, xVarD, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }
}
