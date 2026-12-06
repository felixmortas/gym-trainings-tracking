package io.sentry.android.replay.viewhierarchy;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class SentryLayoutNodeHelper {
    private static Fallback fallback;
    private static Boolean useFallback;
    public static final SentryLayoutNodeHelper INSTANCE = new SentryLayoutNodeHelper();
    public static final int $stable = 8;

    private static final class Fallback {
        private final Method getChildren;
        private final Method getOuterCoordinator;

        public Fallback(Method method, Method method2) {
            this.getChildren = method;
            this.getOuterCoordinator = method2;
        }

        public final Method getGetChildren() {
            return this.getChildren;
        }

        public final Method getGetOuterCoordinator() {
            return this.getOuterCoordinator;
        }
    }

    private SentryLayoutNodeHelper() {
    }

    private final Fallback getFallback() {
        Fallback fallback2 = fallback;
        if (fallback2 != null) {
            return fallback2;
        }
        Fallback fallback3 = new Fallback(tryResolve(LayoutNode.class, "getChildren$ui_release"), tryResolve(LayoutNode.class, "getOuterCoordinator$ui_release"));
        fallback = fallback3;
        return fallback3;
    }

    private final Method tryResolve(Class<?> cls, String str) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final List<LayoutNode> getChildren(LayoutNode node) throws IllegalAccessException, InvocationTargetException {
        q.g(node, "node");
        Boolean bool = useFallback;
        Boolean bool2 = Boolean.FALSE;
        if (q.b(bool, bool2)) {
            return node.getChildren$ui();
        }
        if (q.b(bool, Boolean.TRUE)) {
            Method getChildren = getFallback().getGetChildren();
            q.d(getChildren);
            Object objInvoke = getChildren.invoke(node, new Object[0]);
            q.e(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) objInvoke;
        }
        if (bool != null) {
            throw new o();
        }
        try {
            List<LayoutNode> children$ui = node.getChildren$ui();
            useFallback = bool2;
            return children$ui;
        } catch (NoSuchMethodError unused) {
            useFallback = Boolean.TRUE;
            Method getChildren2 = getFallback().getGetChildren();
            q.d(getChildren2);
            Object objInvoke2 = getChildren2.invoke(node, new Object[0]);
            q.e(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) objInvoke2;
        }
    }

    public final boolean isTransparent(LayoutNode node) throws IllegalAccessException, InvocationTargetException {
        q.g(node, "node");
        Boolean bool = useFallback;
        Boolean bool2 = Boolean.FALSE;
        if (q.b(bool, bool2)) {
            return node.getOuterCoordinator$ui().isTransparent();
        }
        if (q.b(bool, Boolean.TRUE)) {
            Method getOuterCoordinator = getFallback().getGetOuterCoordinator();
            q.d(getOuterCoordinator);
            Object objInvoke = getOuterCoordinator.invoke(node, new Object[0]);
            q.e(objInvoke, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) objInvoke).isTransparent();
        }
        if (bool != null) {
            throw new o();
        }
        try {
            boolean zIsTransparent = node.getOuterCoordinator$ui().isTransparent();
            useFallback = bool2;
            return zIsTransparent;
        } catch (NoSuchMethodError unused) {
            useFallback = Boolean.TRUE;
            Method getOuterCoordinator2 = getFallback().getGetOuterCoordinator();
            q.d(getOuterCoordinator2);
            Object objInvoke2 = getOuterCoordinator2.invoke(node, new Object[0]);
            q.e(objInvoke2, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) objInvoke2).isTransparent();
        }
    }
}
