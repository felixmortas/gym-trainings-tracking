package M5;

import S5.AbstractC0905q;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends T5.a {
    public static final Parcelable.Creator<c> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4714b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f4715a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4716b = false;

        public c a() {
            return new c(this.f4715a, this.f4716b);
        }

        public a b(List list) {
            AbstractC0905q.m(list, "Keys cannot be set to null");
            this.f4715a = list;
            return this;
        }
    }

    c(List list, boolean z10) {
        if (z10) {
            boolean z11 = true;
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            AbstractC0905q.o(z11, "deleteAll was set to true but other constraint(s) was also provided: keys");
        }
        this.f4714b = z10;
        this.f4713a = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                AbstractC0905q.g(str, "Element in keys cannot be null or empty");
                this.f4713a.add(str);
            }
        }
    }

    public boolean d() {
        return this.f4714b;
    }

    public List j() {
        return Collections.unmodifiableList(this.f4713a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.n(parcel, 1, j(), false);
        T5.c.c(parcel, 2, d());
        T5.c.b(parcel, iA);
    }
}
