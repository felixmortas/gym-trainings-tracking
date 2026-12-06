package Y1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9696b;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, n nVar) {
            if (nVar.a() == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, nVar.a());
            }
            if (nVar.b() == null) {
                kVar.Z0(2);
            } else {
                kVar.w0(2, nVar.b());
            }
        }
    }

    public p(F1.u uVar) {
        this.f9695a = uVar;
        this.f9696b = new a(uVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.o
    public List a(String str) {
        F1.x xVarD = F1.x.d("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9695a.d();
        Cursor cursorB = H1.b.b(this.f9695a, xVarD, false, null);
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

    @Override // Y1.o
    public void b(n nVar) {
        this.f9695a.d();
        this.f9695a.e();
        try {
            this.f9696b.j(nVar);
            this.f9695a.B();
        } finally {
            this.f9695a.i();
        }
    }
}
