package F4;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.EnumC1420l;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F4.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0764s extends J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EnumC1420l f2529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f2527g = new b(null);
    public static final Parcelable.Creator<C0764s> CREATOR = new a();

    /* JADX INFO: renamed from: F4.s$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0764s createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C0764s(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0764s[] newArray(int i10) {
            return new C0764s[i10];
        }
    }

    /* JADX INFO: renamed from: F4.s$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0764s(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2528e = "instagram_login";
        this.f2529f = EnumC1420l.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // F4.F
    public int G(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        C0767v.c cVar = C0767v.f2546m;
        String strA = cVar.a();
        Context contextB = v().B();
        if (contextB == null) {
            contextB = com.facebook.M.m();
        }
        String strJ = request.j();
        Set setI = request.I();
        boolean zO = request.O();
        boolean zL = request.L();
        EnumC0751e enumC0751eZ = request.z();
        if (enumC0751eZ == null) {
            enumC0751eZ = EnumC0751e.NONE;
        }
        Intent intentK = p286v4.M.k(contextB, strJ, setI, strA, zO, zL, enumC0751eZ, o(request.o()), request.v(), request.G(), request.K(), request.M(), request.X());
        d("e2e", strA);
        return S(intentK, cVar.b()) ? 1 : 0;
    }

    @Override // F4.J
    public EnumC1420l L() {
        return this.f2529f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        super.writeToParcel(dest, i10);
    }

    @Override // F4.F
    public String x() {
        return this.f2528e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0764s(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2528e = "instagram_login";
        this.f2529f = EnumC1420l.INSTAGRAM_APPLICATION_WEB;
    }
}
