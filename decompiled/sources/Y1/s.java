package Y1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F1.u f9698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1.i f9699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F1.A f9700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F1.A f9701d;

    class a extends F1.i {
        a(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // F1.i
        public /* bridge */ /* synthetic */ void i(J1.k kVar, Object obj) {
            android.support.v4.media.session.b.a(obj);
            k(kVar, null);
        }

        public void k(J1.k kVar, q qVar) {
            throw null;
        }
    }

    class b extends F1.A {
        b(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends F1.A {
        c(F1.u uVar) {
            super(uVar);
        }

        @Override // F1.A
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public s(F1.u uVar) {
        this.f9698a = uVar;
        this.f9699b = new a(uVar);
        this.f9700c = new b(uVar);
        this.f9701d = new c(uVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y1.r
    public void a(String str) {
        this.f9698a.d();
        J1.k kVarB = this.f9700c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.w0(1, str);
        }
        this.f9698a.e();
        try {
            kVarB.x();
            this.f9698a.B();
        } finally {
            this.f9698a.i();
            this.f9700c.h(kVarB);
        }
    }

    @Override // Y1.r
    public void b() {
        this.f9698a.d();
        J1.k kVarB = this.f9701d.b();
        this.f9698a.e();
        try {
            kVarB.x();
            this.f9698a.B();
        } finally {
            this.f9698a.i();
            this.f9701d.h(kVarB);
        }
    }
}
