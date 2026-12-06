package com.onesignal.user.internal.identity;

import com.facebook.react.animated.InterpolationAnimatedNode;
import com.onesignal.common.modeling.j;
import com.onesignal.common.modeling.k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public class b extends k {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25980a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.identity.a invoke() {
            return new com.onesignal.user.internal.identity.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(W7.a prefs) {
        super(new j(a.f25980a, InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, prefs));
        q.g(prefs, "prefs");
    }
}
