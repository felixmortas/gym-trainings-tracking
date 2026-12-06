package Y1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class A implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F1.A f9663c;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, y yVar) {
            if (yVar.a() == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, yVar.a());
            }
            if (yVar.b() == null) {
                kVar.Z0(2);
            } else {
                kVar.w0(2, yVar.b());
            }
        }
    }

    class b extends F1.A {
        b(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public A(F1.u uVar) {
        this.f9661a = uVar;
        this.f9662b = new a(uVar);
        this.f9663c = new b(uVar);
    }

    public static List e() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.z
    public List a(String str) {
        F1.x xVarD = F1.x.d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9661a.d();
        Cursor cursorB = H1.b.b(this.f9661a, xVarD, false, null);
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

    @Override // Y1.z
    public void b(String str) {
        this.f9661a.d();
        J1.k kVarB = this.f9663c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9661a.e();
        try {
            kVarB.x();
            this.f9661a.B();
        } finally {
            this.f9661a.i();
            this.f9663c.h(kVarB);
        }
    }

    @Override // Y1.z
    public void c(y yVar) {
        this.f9661a.d();
        this.f9661a.e();
        try {
            this.f9662b.j(yVar);
            this.f9661a.B();
        } finally {
            this.f9661a.i();
        }
    }

    @Override // Y1.z
    public void d(String str, Set set) {
        z.a.a(this, str, set);
    }
}
