package com.swmansion.rnscreens.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0513a f27064c = new C0513a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f27065d = new a(new b(androidx.customview.widget.a.INVALID_ID, false), 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f27066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27067b;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.utils.a$a, reason: collision with other inner class name */
    public static final class C0513a {
        public /* synthetic */ C0513a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return a.f27065d;
        }

        private C0513a() {
        }
    }

    public a(b cacheKey, float f10) {
        q.g(cacheKey, "cacheKey");
        this.f27066a = cacheKey;
        this.f27067b = f10;
    }

    public final float b() {
        return this.f27067b;
    }

    public final boolean c(b key) {
        q.g(key, "key");
        return this.f27066a.a() != Integer.MIN_VALUE && q.b(this.f27066a, key);
    }
}
