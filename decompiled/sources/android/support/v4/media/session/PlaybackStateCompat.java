package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f10510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f10511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f10512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f10513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f10514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CharSequence f10515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f10516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List f10517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f10518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bundle f10519k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f10521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Bundle f10523d;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(Parcel parcel) {
            this.f10520a = parcel.readString();
            this.f10521b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10522c = parcel.readInt();
            this.f10523d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f10521b) + ", mIcon=" + this.f10522c + ", mExtras=" + this.f10523d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f10520a);
            TextUtils.writeToParcel(this.f10521b, parcel, i10);
            parcel.writeInt(this.f10522c);
            parcel.writeBundle(this.f10523d);
        }
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f10509a = parcel.readInt();
        this.f10510b = parcel.readLong();
        this.f10512d = parcel.readFloat();
        this.f10516h = parcel.readLong();
        this.f10511c = parcel.readLong();
        this.f10513e = parcel.readLong();
        this.f10515g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f10517i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f10518j = parcel.readLong();
        this.f10519k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f10514f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f10509a + ", position=" + this.f10510b + ", buffered position=" + this.f10511c + ", speed=" + this.f10512d + ", updated=" + this.f10516h + ", actions=" + this.f10513e + ", error code=" + this.f10514f + ", error message=" + this.f10515g + ", custom actions=" + this.f10517i + ", active item id=" + this.f10518j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10509a);
        parcel.writeLong(this.f10510b);
        parcel.writeFloat(this.f10512d);
        parcel.writeLong(this.f10516h);
        parcel.writeLong(this.f10511c);
        parcel.writeLong(this.f10513e);
        TextUtils.writeToParcel(this.f10515g, parcel, i10);
        parcel.writeTypedList(this.f10517i);
        parcel.writeLong(this.f10518j);
        parcel.writeBundle(this.f10519k);
        parcel.writeInt(this.f10514f);
    }
}
