package M5;

import S5.AbstractC0905q;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends T5.a {
    public static final Parcelable.Creator<d> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4718b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f4719a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4720b = false;

        public d a() {
            return new d(this.f4719a, this.f4720b);
        }

        public a b(boolean z10) {
            this.f4720b = z10;
            return this;
        }
    }

    d(List list, boolean z10) {
        if (z10) {
            boolean z11 = true;
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            AbstractC0905q.o(z11, "retrieveAll was set to true but other constraint(s) was also provided: keys");
        }
        this.f4718b = z10;
        this.f4717a = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                AbstractC0905q.g(str, "Element in keys cannot be null or empty");
                this.f4717a.add(str);
            }
        }
    }

    public List d() {
        return Collections.unmodifiableList(this.f4717a);
    }

    public boolean j() {
        return this.f4718b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.n(parcel, 1, d(), false);
        T5.c.c(parcel, 2, j());
        T5.c.b(parcel, iA);
    }
}
