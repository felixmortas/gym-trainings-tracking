package F4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC1191u;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2304g;

/* JADX INFO: renamed from: F4.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0765t extends J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f2530f = new b(null);
    public static final Parcelable.Creator<C0765t> CREATOR = new a();

    /* JADX INFO: renamed from: F4.t$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0765t createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C0765t(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0765t[] newArray(int i10) {
            return new C0765t[i10];
        }
    }

    /* JADX INFO: renamed from: F4.t$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0765t(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2531e = "katana_proxy_auth";
    }

    @Override // F4.F
    public boolean F() {
        return true;
    }

    @Override // F4.F
    public int G(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        boolean z10 = com.facebook.M.f19269t && C2304g.a() != null && request.E().b();
        String strA = C0767v.f2546m.a();
        AbstractActivityC1191u abstractActivityC1191uB = v().B();
        String strJ = request.j();
        Set setI = request.I();
        boolean zO = request.O();
        boolean zL = request.L();
        EnumC0751e enumC0751eZ = request.z();
        if (enumC0751eZ == null) {
            enumC0751eZ = EnumC0751e.NONE;
        }
        EnumC0751e enumC0751e = enumC0751eZ;
        String strO = o(request.o());
        String strV = request.v();
        String strG = request.G();
        boolean zK = request.K();
        boolean zM = request.M();
        boolean zX = request.X();
        String strH = request.H();
        String strW = request.w();
        EnumC0747a enumC0747aX = request.x();
        List listQ = p286v4.M.q(abstractActivityC1191uB, strJ, setI, strA, zO, zL, enumC0751e, strO, strV, z10, strG, zK, zM, zX, strH, strW, enumC0747aX != null ? enumC0747aX.name() : null, request.J(), request.D(), request.C(), request.d());
        d("e2e", strA);
        Iterator it = listQ.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10++;
            if (S((Intent) it.next(), C0767v.f2546m.b())) {
                return i10;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F
    public String x() {
        return this.f2531e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0765t(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2531e = "katana_proxy_auth";
    }
}
