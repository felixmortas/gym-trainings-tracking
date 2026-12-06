package com.onesignal.session.internal.session;

import com.onesignal.common.modeling.j;
import com.onesignal.common.modeling.k;
import io.sentry.cache.EnvelopeCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public class d extends k {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25872a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(W7.a prefs) {
        super(new j(a.f25872a, EnvelopeCache.PREFIX_CURRENT_SESSION_FILE, prefs));
        q.g(prefs, "prefs");
    }
}
