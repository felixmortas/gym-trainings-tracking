package F4;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2597d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2600c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ w(Collection collection, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            str = UUID.randomUUID().toString();
            kotlin.jvm.internal.q.f(str, "randomUUID().toString()");
        }
        this(collection, str);
    }

    public final String a() {
        return this.f2600c;
    }

    public final String b() {
        return this.f2599b;
    }

    public final Set c() {
        return this.f2598a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(Collection collection, String nonce) {
        this(collection, nonce, L.c());
        kotlin.jvm.internal.q.g(nonce, "nonce");
    }

    public w(Collection collection, String nonce, String codeVerifier) {
        kotlin.jvm.internal.q.g(nonce, "nonce");
        kotlin.jvm.internal.q.g(codeVerifier, "codeVerifier");
        if (K.a(nonce) && L.d(codeVerifier)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add("openid");
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            kotlin.jvm.internal.q.f(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.f2598a = setUnmodifiableSet;
            this.f2599b = nonce;
            this.f2600c = codeVerifier;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
