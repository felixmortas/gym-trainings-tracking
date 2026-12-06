package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC1203g;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: loaded from: classes.dex */
final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f13766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f13767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f13768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f13769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f13770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f13771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f13772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f13773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f13774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f13775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f13776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f13777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final String f13778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f13779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f13780o;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public N createFromParcel(Parcel parcel) {
            return new N(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public N[] newArray(int i10) {
            return new N[i10];
        }
    }

    N(Fragment fragment) {
        this.f13766a = fragment.getClass().getName();
        this.f13767b = fragment.mWho;
        this.f13768c = fragment.mFromLayout;
        this.f13769d = fragment.mInDynamicContainer;
        this.f13770e = fragment.mFragmentId;
        this.f13771f = fragment.mContainerId;
        this.f13772g = fragment.mTag;
        this.f13773h = fragment.mRetainInstance;
        this.f13774i = fragment.mRemoving;
        this.f13775j = fragment.mDetached;
        this.f13776k = fragment.mHidden;
        this.f13777l = fragment.mMaxState.ordinal();
        this.f13778m = fragment.mTargetWho;
        this.f13779n = fragment.mTargetRequestCode;
        this.f13780o = fragment.mUserVisibleHint;
    }

    Fragment d(AbstractC1195y abstractC1195y, ClassLoader classLoader) {
        Fragment fragmentA = abstractC1195y.a(classLoader, this.f13766a);
        fragmentA.mWho = this.f13767b;
        fragmentA.mFromLayout = this.f13768c;
        fragmentA.mInDynamicContainer = this.f13769d;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f13770e;
        fragmentA.mContainerId = this.f13771f;
        fragmentA.mTag = this.f13772g;
        fragmentA.mRetainInstance = this.f13773h;
        fragmentA.mRemoving = this.f13774i;
        fragmentA.mDetached = this.f13775j;
        fragmentA.mHidden = this.f13776k;
        fragmentA.mMaxState = AbstractC1203g.b.values()[this.f13777l];
        fragmentA.mTargetWho = this.f13778m;
        fragmentA.mTargetRequestCode = this.f13779n;
        fragmentA.mUserVisibleHint = this.f13780o;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        sb2.append("FragmentState{");
        sb2.append(this.f13766a);
        sb2.append(" (");
        sb2.append(this.f13767b);
        sb2.append(")}:");
        if (this.f13768c) {
            sb2.append(" fromLayout");
        }
        if (this.f13769d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f13771f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f13771f));
        }
        String str = this.f13772g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f13772g);
        }
        if (this.f13773h) {
            sb2.append(" retainInstance");
        }
        if (this.f13774i) {
            sb2.append(" removing");
        }
        if (this.f13775j) {
            sb2.append(" detached");
        }
        if (this.f13776k) {
            sb2.append(" hidden");
        }
        if (this.f13778m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f13778m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f13779n);
        }
        if (this.f13780o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f13766a);
        parcel.writeString(this.f13767b);
        parcel.writeInt(this.f13768c ? 1 : 0);
        parcel.writeInt(this.f13769d ? 1 : 0);
        parcel.writeInt(this.f13770e);
        parcel.writeInt(this.f13771f);
        parcel.writeString(this.f13772g);
        parcel.writeInt(this.f13773h ? 1 : 0);
        parcel.writeInt(this.f13774i ? 1 : 0);
        parcel.writeInt(this.f13775j ? 1 : 0);
        parcel.writeInt(this.f13776k ? 1 : 0);
        parcel.writeInt(this.f13777l);
        parcel.writeString(this.f13778m);
        parcel.writeInt(this.f13779n);
        parcel.writeInt(this.f13780o ? 1 : 0);
    }

    N(Parcel parcel) {
        this.f13766a = parcel.readString();
        this.f13767b = parcel.readString();
        this.f13768c = parcel.readInt() != 0;
        this.f13769d = parcel.readInt() != 0;
        this.f13770e = parcel.readInt();
        this.f13771f = parcel.readInt();
        this.f13772g = parcel.readString();
        this.f13773h = parcel.readInt() != 0;
        this.f13774i = parcel.readInt() != 0;
        this.f13775j = parcel.readInt() != 0;
        this.f13776k = parcel.readInt() != 0;
        this.f13777l = parcel.readInt();
        this.f13778m = parcel.readString();
        this.f13779n = parcel.readInt();
        this.f13780o = parcel.readInt() != 0;
    }
}
