package io.sentry.android.replay.viewhierarchy;

import androidx.compose.ui.node.LayoutNode;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2 extends r implements Function0 {
    public static final ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2 INSTANCE = new ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2();

    ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Method invoke() {
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getCollapsedSemantics$ui_release", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }
}
