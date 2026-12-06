package Y1;

import android.database.Cursor;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9679b;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // F1.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(J1.k kVar, d dVar) {
            if (dVar.a() == null) {
                kVar.Z0(1);
            } else {
                kVar.w0(1, dVar.a());
            }
            if (dVar.b() == null) {
                kVar.Z0(2);
            } else {
                kVar.K0(2, dVar.b().longValue());
            }
        }
    }

    public f(F1.u uVar) {
        this.f9678a = uVar;
        this.f9679b = new a(uVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.e
    public void a(d dVar) {
        this.f9678a.d();
        this.f9678a.e();
        try {
            this.f9679b.j(dVar);
            this.f9678a.B();
        } finally {
            this.f9678a.i();
        }
    }

    @Override // Y1.e
    public Long b(String str) {
        F1.x xVarD = F1.x.d("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            xVarD.Z0(1);
        } else {
            xVarD.w0(1, str);
        }
        this.f9678a.d();
        Long lValueOf = null;
        Cursor cursorB = H1.b.b(this.f9678a, xVarD, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            xVarD.k();
        }
    }
}
