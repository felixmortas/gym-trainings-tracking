package p101h2;

import Rb.m;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import com.facebook.hermes.intl.Constants;
import io.sentry.protocol.SentryThread;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p115i2.c;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f29303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.RNAppleAuthentication.a f29305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f29306d;

    public h(I fragmentManager, String fragmentTag, com.RNAppleAuthentication.a configuration, Function1 callback) {
        q.g(fragmentManager, "fragmentManager");
        q.g(fragmentTag, "fragmentTag");
        q.g(configuration, "configuration");
        q.g(callback, "callback");
        this.f29303a = fragmentManager;
        this.f29304b = fragmentTag;
        this.f29305c = configuration;
        this.f29306d = callback;
        Fragment fragmentN0 = fragmentManager.n0(fragmentTag);
        c cVar = fragmentN0 instanceof c ? (c) fragmentN0 : null;
        if (cVar != null) {
            cVar.y(callback);
        }
    }

    public final void a() {
        c cVarA = c.f29487c.a(a.CREATOR.a(this.f29305c));
        cVarA.y(this.f29306d);
        cVarA.show(this.f29303a, this.f29304b);
    }

    public static final class a implements Parcelable {
        public static final C0551a CREATOR = new C0551a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f29309c;

        /* JADX INFO: renamed from: h2.h$a$a, reason: collision with other inner class name */
        public static final class C0551a implements Parcelable.Creator {
            public /* synthetic */ C0551a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(com.RNAppleAuthentication.a configuration) {
                q.g(configuration, "configuration");
                Uri.Builder builderBuildUpon = Uri.parse("https://appleid.apple.com/auth/authorize").buildUpon();
                builderBuildUpon.appendQueryParameter("client_id", configuration.a());
                builderBuildUpon.appendQueryParameter("redirect_uri", configuration.d());
                builderBuildUpon.appendQueryParameter("response_type", configuration.e());
                builderBuildUpon.appendQueryParameter("scope", configuration.f());
                builderBuildUpon.appendQueryParameter("response_mode", "form_post");
                builderBuildUpon.appendQueryParameter(SentryThread.JsonKeys.STATE, configuration.g());
                if (!m.b0(configuration.b())) {
                    builderBuildUpon.appendQueryParameter("nonce", configuration.b());
                }
                String string = builderBuildUpon.build().toString();
                q.f(string, "toString(...)");
                return new a(string, configuration.d(), configuration.g());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                q.g(parcel, "parcel");
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }

            private C0551a() {
            }
        }

        public a(String authenticationUri, String redirectUri, String state) {
            q.g(authenticationUri, "authenticationUri");
            q.g(redirectUri, "redirectUri");
            q.g(state, "state");
            this.f29307a = authenticationUri;
            this.f29308b = redirectUri;
            this.f29309c = state;
        }

        public final String d() {
            return this.f29307a;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return q.b(this.f29307a, aVar.f29307a) && q.b(this.f29308b, aVar.f29308b) && q.b(this.f29309c, aVar.f29309c);
        }

        public int hashCode() {
            return (((this.f29307a.hashCode() * 31) + this.f29308b.hashCode()) * 31) + this.f29309c.hashCode();
        }

        public final String j() {
            return this.f29308b;
        }

        public final String o() {
            return this.f29309c;
        }

        public String toString() {
            return "AuthenticationAttempt(authenticationUri=" + this.f29307a + ", redirectUri=" + this.f29308b + ", state=" + this.f29309c + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            q.g(parcel, "parcel");
            parcel.writeString(this.f29307a);
            parcel.writeString(this.f29308b);
            parcel.writeString(this.f29309c);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Parcel parcel) {
            q.g(parcel, "parcel");
            String string = parcel.readString();
            String str = Constants.COLLATION_INVALID;
            string = string == null ? Constants.COLLATION_INVALID : string;
            String string2 = parcel.readString();
            string2 = string2 == null ? Constants.COLLATION_INVALID : string2;
            String string3 = parcel.readString();
            this(string, string2, string3 != null ? string3 : str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(I fragmentManager, String fragmentTag, com.RNAppleAuthentication.a configuration, d callback) {
        this(fragmentManager, fragmentTag, configuration, f.b(callback));
        q.g(fragmentManager, "fragmentManager");
        q.g(fragmentTag, "fragmentTag");
        q.g(configuration, "configuration");
        q.g(callback, "callback");
    }
}
