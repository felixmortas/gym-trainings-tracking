package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f10473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f10474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f10475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f10476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f10477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f10478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f10479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaDescription f10480i;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.d(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    private static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f10482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f10483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f10484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f10485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f10486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f10487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f10488h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f10481a, this.f10482b, this.f10483c, this.f10484d, this.f10485e, this.f10486f, this.f10487g, this.f10488h);
        }

        public d b(CharSequence charSequence) {
            this.f10484d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f10487g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f10485e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f10486f = uri;
            return this;
        }

        public d f(String str) {
            this.f10481a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f10488h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f10483c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f10482b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f10472a = str;
        this.f10473b = charSequence;
        this.f10474c = charSequence2;
        this.f10475d = charSequence3;
        this.f10476e = bitmap;
        this.f10477f = uri;
        this.f10478g = bundle;
        this.f10479h = uri2;
    }

    public static MediaDescriptionCompat d(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        d dVar = new d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        dVar.f(b.g(mediaDescription));
        dVar.i(b.i(mediaDescription));
        dVar.h(b.h(mediaDescription));
        dVar.b(b.c(mediaDescription));
        dVar.d(b.e(mediaDescription));
        dVar.e(b.f(mediaDescription));
        Bundle bundleD = b.d(mediaDescription);
        if (bundleD != null) {
            bundleD = MediaSessionCompat.b(bundleD);
        }
        Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else {
            dVar.g(c.a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        mediaDescriptionCompatA.f10480i = mediaDescription;
        return mediaDescriptionCompatA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object j() {
        MediaDescription mediaDescription = this.f10480i;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f10472a);
        b.p(builderB, this.f10473b);
        b.o(builderB, this.f10474c);
        b.j(builderB, this.f10475d);
        b.l(builderB, this.f10476e);
        b.m(builderB, this.f10477f);
        b.k(builderB, this.f10478g);
        c.b(builderB, this.f10479h);
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f10480i = mediaDescriptionA;
        return mediaDescriptionA;
    }

    public String toString() {
        return ((Object) this.f10473b) + ", " + ((Object) this.f10474c) + ", " + ((Object) this.f10475d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) j()).writeToParcel(parcel, i10);
    }
}
