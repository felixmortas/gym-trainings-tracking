package F4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC1191u;
import com.facebook.C1378a;
import com.facebook.EnumC1420l;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0760n extends F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f2515f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f2514e = new b(null);
    public static final Parcelable.Creator<C0760n> CREATOR = new a();

    /* JADX INFO: renamed from: F4.n$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0760n createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C0760n(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0760n[] newArray(int i10) {
            return new C0760n[i10];
        }
    }

    /* JADX INFO: renamed from: F4.n$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized ScheduledThreadPoolExecutor a() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
            try {
                if (C0760n.f2515f == null) {
                    C0760n.f2515f = new ScheduledThreadPoolExecutor(1);
                }
                scheduledThreadPoolExecutor = C0760n.f2515f;
                if (scheduledThreadPoolExecutor == null) {
                    kotlin.jvm.internal.q.v("backgroundExecutor");
                    scheduledThreadPoolExecutor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return scheduledThreadPoolExecutor;
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0760n(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2516d = "device_auth";
    }

    private final void N(C0767v.e eVar) {
        AbstractActivityC1191u abstractActivityC1191uB = v().B();
        if (abstractActivityC1191uB == null || abstractActivityC1191uB.isFinishing()) {
            return;
        }
        C0759m c0759mJ = J();
        c0759mJ.show(abstractActivityC1191uB.getSupportFragmentManager(), "login_with_facebook");
        c0759mJ.Y(eVar);
    }

    @Override // F4.F
    public int G(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        N(request);
        return 1;
    }

    protected C0759m J() {
        return new C0759m();
    }

    public void K() {
        v().z(C0767v.f.f2583i.a(v().H(), "User canceled log in."));
    }

    public void L(Exception ex) {
        kotlin.jvm.internal.q.g(ex, "ex");
        v().z(C0767v.f.c.d(C0767v.f.f2583i, v().H(), null, ex.getMessage(), null, 8, null));
    }

    public void M(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC1420l enumC1420l, Date date, Date date2, Date date3) {
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        kotlin.jvm.internal.q.g(userId, "userId");
        v().z(C0767v.f.f2583i.e(v().H(), new C1378a(accessToken, applicationId, userId, collection, collection2, collection3, enumC1420l, date, date2, date3, null, 1024, null)));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F
    public String x() {
        return this.f2516d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C0760n(Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.q.g(parcel, "parcel");
        this.f2516d = "device_auth";
    }
}
