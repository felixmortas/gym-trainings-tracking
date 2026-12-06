package p070f;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentSender f27780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f27781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f27779e = new c(null);
    public static final Parcelable.Creator<g> CREATOR = new b();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntentSender f27784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f27785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27787d;

        public a(IntentSender intentSender) {
            q.g(intentSender, "intentSender");
            this.f27784a = intentSender;
        }

        public final g a() {
            return new g(this.f27784a, this.f27785b, this.f27786c, this.f27787d);
        }

        public final a b(Intent intent) {
            this.f27785b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f27787d = i10;
            this.f27786c = i11;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(PendingIntent pendingIntent) {
            q.g(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            q.f(intentSender, "pendingIntent.intentSender");
            this(intentSender);
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel inParcel) {
            q.g(inParcel, "inParcel");
            return new g(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public g(IntentSender intentSender, Intent intent, int i10, int i11) {
        q.g(intentSender, "intentSender");
        this.f27780a = intentSender;
        this.f27781b = intent;
        this.f27782c = i10;
        this.f27783d = i11;
    }

    public final Intent d() {
        return this.f27781b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int j() {
        return this.f27782c;
    }

    public final int o() {
        return this.f27783d;
    }

    public final IntentSender v() {
        return this.f27780a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        q.g(dest, "dest");
        dest.writeParcelable(this.f27780a, i10);
        dest.writeParcelable(this.f27781b, i10);
        dest.writeInt(this.f27782c);
        dest.writeInt(this.f27783d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Parcel parcel) {
        q.g(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        q.d(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
