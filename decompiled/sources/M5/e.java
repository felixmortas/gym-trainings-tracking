package M5;

import S5.AbstractC0903o;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class e extends T5.a {
    public static final Parcelable.Creator<e> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f4721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4723c;

    public static class a extends T5.a {
        public static final Parcelable.Creator<a> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f4724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4725b;

        a(byte[] bArr, String str) {
            this.f4724a = bArr;
            this.f4725b = str;
        }

        public byte[] d() {
            return this.f4724a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return Arrays.equals(this.f4724a, ((a) obj).f4724a);
        }

        public int hashCode() {
            return AbstractC0903o.b(Integer.valueOf(Arrays.hashCode(this.f4724a)));
        }

        public final String j() {
            return this.f4725b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iA = T5.c.a(parcel);
            T5.c.e(parcel, 1, d(), false);
            T5.c.m(parcel, 2, this.f4725b, false);
            T5.c.b(parcel, iA);
        }
    }

    e(Bundle bundle, List list) {
        this.f4721a = bundle;
        this.f4722b = list;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            map.put(aVar.j(), aVar);
        }
        this.f4723c = map;
    }

    public Map d() {
        return Collections.unmodifiableMap(this.f4723c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        Bundle bundle = this.f4721a;
        int iA = T5.c.a(parcel);
        T5.c.d(parcel, 1, bundle, false);
        T5.c.p(parcel, 2, this.f4722b, false);
        T5.c.b(parcel, iA);
    }
}
