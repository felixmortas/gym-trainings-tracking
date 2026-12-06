package O5;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Messenger f5473a;

    public l(IBinder iBinder) {
        this.f5473a = new Messenger(iBinder);
    }

    public final IBinder d() {
        Messenger messenger = this.f5473a;
        messenger.getClass();
        return messenger.getBinder();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return d().equals(((l) obj).d());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final void j(Message message) throws RemoteException {
        Messenger messenger = this.f5473a;
        messenger.getClass();
        messenger.send(message);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Messenger messenger = this.f5473a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
