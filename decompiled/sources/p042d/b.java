package p042d;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f27318a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f27319b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p042d.a f27320c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: d.b$b, reason: collision with other inner class name */
    class BinderC0519b extends p042d.a.AbstractBinderC0517a {
        BinderC0519b() {
        }

        @Override // p042d.a
        public void L(int i10, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f27319b;
            if (handler != null) {
                handler.post(bVar.new c(i10, bundle));
            } else {
                bVar.d(i10, bundle);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f27322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f27323b;

        c(int i10, Bundle bundle) {
            this.f27322a = i10;
            this.f27323b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d(this.f27322a, this.f27323b);
        }
    }

    b(Parcel parcel) {
        this.f27320c = p042d.a.AbstractBinderC0517a.a(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f27320c == null) {
                    this.f27320c = new BinderC0519b();
                }
                parcel.writeStrongBinder(this.f27320c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void d(int i10, Bundle bundle) {
    }
}
