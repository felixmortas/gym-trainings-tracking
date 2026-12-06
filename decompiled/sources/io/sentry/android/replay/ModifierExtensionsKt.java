package io.sentry.android.replay;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class ModifierExtensionsKt {

    /* JADX INFO: renamed from: io.sentry.android.replay.ModifierExtensionsKt$sentryReplayMask$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SemanticsPropertyReceiver) obj);
            return H.f36859a;
        }

        public final void invoke(SemanticsPropertyReceiver semantics) {
            q.g(semantics, "$this$semantics");
            semantics.set(SentryReplayModifiers.INSTANCE.getSentryPrivacy(), "mask");
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ModifierExtensionsKt$sentryReplayUnmask$1, reason: invalid class name and case insensitive filesystem */
    static final class C21061 extends r implements Function1 {
        public static final C21061 INSTANCE = new C21061();

        C21061() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SemanticsPropertyReceiver) obj);
            return H.f36859a;
        }

        public final void invoke(SemanticsPropertyReceiver semantics) {
            q.g(semantics, "$this$semantics");
            semantics.set(SentryReplayModifiers.INSTANCE.getSentryPrivacy(), "unmask");
        }
    }

    public static final Modifier sentryReplayMask(Modifier modifier) {
        q.g(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, AnonymousClass1.INSTANCE, 1, (Object) null);
    }

    public static final Modifier sentryReplayUnmask(Modifier modifier) {
        q.g(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, C21061.INSTANCE, 1, (Object) null);
    }
}
