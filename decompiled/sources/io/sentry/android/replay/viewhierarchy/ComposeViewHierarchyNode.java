package io.sentry.android.replay.viewhierarchy;

import Rb.m;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnit;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryMaskingOptions;
import io.sentry.android.replay.SentryReplayModifiers;
import io.sentry.android.replay.util.ComposeTextLayout;
import io.sentry.android.replay.util.NodesKt;
import io.sentry.android.replay.util.ViewsKt;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.k;
import p293vb.n;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public final class ComposeViewHierarchyNode {
    private static WeakReference<LayoutCoordinates> _rootCoordinates;
    private static boolean semanticsRetrievalErrorLogged;
    public static final ComposeViewHierarchyNode INSTANCE = new ComposeViewHierarchyNode();
    private static final Lazy getCollapsedSemanticsMethod$delegate = k.b(n.NONE, ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2.INSTANCE);
    public static final int $stable = 8;

    private ComposeViewHierarchyNode() {
    }

    private final ViewHierarchyNode fromComposeNode(LayoutNode layoutNode, ViewHierarchyNode viewHierarchyNode, int i10, boolean z10, SentryMaskingOptions sentryMaskingOptions, ILogger iLogger) {
        TextLayoutInput layoutInput;
        TextStyle style;
        TextLayoutInput layoutInput2;
        TextStyle style2;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        if (!layoutNode.isPlaced() || !layoutNode.isAttached()) {
            return null;
        }
        if (z10) {
            _rootCoordinates = new WeakReference<>(LayoutCoordinatesKt.findRootCoordinates(layoutNode.getCoordinates()));
        }
        LayoutCoordinates coordinates = layoutNode.getCoordinates();
        WeakReference<LayoutCoordinates> weakReference = _rootCoordinates;
        Rect rectBoundsInWindow = NodesKt.boundsInWindow(coordinates, weakReference != null ? weakReference.get() : null);
        try {
            SemanticsConfiguration semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release = retrieveSemanticsConfiguration$sentry_android_replay_release(layoutNode);
            boolean z11 = !SentryLayoutNodeHelper.INSTANCE.isTransparent(layoutNode) && (semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release == null || !semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && rectBoundsInWindow.height() > 0 && rectBoundsInWindow.width() > 0;
            boolean z12 = (semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release != null && semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release.contains(SemanticsActions.INSTANCE.getSetText())) || (semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release != null && semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release.contains(SemanticsProperties.INSTANCE.getEditableText()));
            if ((semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release != null && semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release.contains(SemanticsProperties.INSTANCE.getText())) || z12) {
                boolean z13 = z11 && shouldMask(semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release, false, sentryMaskingOptions);
                if (viewHierarchyNode != null) {
                    viewHierarchyNode.setImportantForCaptureToAncestors(true);
                }
                ArrayList arrayList = new ArrayList();
                if (semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
                TextLayoutResult textLayoutResult = (TextLayoutResult) AbstractC2399p.e0(arrayList);
                Color colorFindTextColor = (textLayoutResult == null || (layoutInput2 = textLayoutResult.getLayoutInput()) == null || (style2 = layoutInput2.getStyle()) == null) ? null : Color.box-impl(style2.getColor-0d7_KjU());
                if (colorFindTextColor != null && colorFindTextColor.unbox-impl() == 16) {
                    colorFindTextColor = NodesKt.findTextColor(layoutNode);
                }
                TextUnit textUnit = (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) ? null : TextUnit.box-impl(style.getFontSize-XSAIIZE());
                return new ViewHierarchyNode.TextViewHierarchyNode((textLayoutResult == null || z12 || (textUnit != null ? TextUnit.equals-impl0(textUnit.unbox-impl(), TextUnit.Companion.getUnspecified-XSAIIZE()) : false)) ? null : new ComposeTextLayout(textLayoutResult), colorFindTextColor != null ? Integer.valueOf(ViewsKt.toOpaque(ColorKt.toArgb-8_81llA(colorFindTextColor.unbox-impl()))) : null, 0, 0, rectBoundsInWindow.left, rectBoundsInWindow.top, layoutNode.getWidth(), layoutNode.getHeight(), viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f, i10, viewHierarchyNode, z13, true, z11, rectBoundsInWindow, 12, null);
            }
            Painter painterFindPainter = NodesKt.findPainter(layoutNode);
            if (painterFindPainter == null) {
                boolean z14 = false;
                if (z11 && shouldMask(semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release, false, sentryMaskingOptions)) {
                    z14 = true;
                }
                return new ViewHierarchyNode.GenericViewHierarchyNode(rectBoundsInWindow.left, rectBoundsInWindow.top, layoutNode.getWidth(), layoutNode.getHeight(), viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f, i10, viewHierarchyNode, z14, false, z11, rectBoundsInWindow);
            }
            boolean z15 = z11 && shouldMask(semanticsConfigurationRetrieveSemanticsConfiguration$sentry_android_replay_release, true, sentryMaskingOptions);
            if (viewHierarchyNode != null) {
                viewHierarchyNode.setImportantForCaptureToAncestors(true);
            }
            float f10 = rectBoundsInWindow.left;
            float f11 = rectBoundsInWindow.top;
            boolean z16 = false;
            int width = layoutNode.getWidth();
            int height = layoutNode.getHeight();
            float elevation = viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f;
            if (z15 && NodesKt.isMaskable(painterFindPainter)) {
                z16 = true;
            }
            return new ViewHierarchyNode.ImageViewHierarchyNode(f10, f11, width, height, elevation, i10, viewHierarchyNode, z16, true, z11, rectBoundsInWindow);
        } catch (Throwable th) {
            if (!semanticsRetrievalErrorLogged) {
                semanticsRetrievalErrorLogged = true;
                iLogger.log(SentryLevel.ERROR, th, "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.10.2.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it.", new Object[0]);
            }
            return new ViewHierarchyNode.GenericViewHierarchyNode(rectBoundsInWindow.left, rectBoundsInWindow.top, layoutNode.getWidth(), layoutNode.getHeight(), viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f, i10, viewHierarchyNode, true, false, !SentryLayoutNodeHelper.INSTANCE.isTransparent(layoutNode) && rectBoundsInWindow.height() > 0 && rectBoundsInWindow.width() > 0, rectBoundsInWindow);
        }
    }

    private final Method getGetCollapsedSemanticsMethod() {
        return (Method) getCollapsedSemanticsMethod$delegate.getValue();
    }

    private final String getProxyClassName(boolean z10, SemanticsConfiguration semanticsConfiguration) {
        if (z10) {
            return SentryMaskingOptions.IMAGE_VIEW_CLASS_NAME;
        }
        if (semanticsConfiguration != null) {
            return (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getText()) || semanticsConfiguration.contains(SemanticsActions.INSTANCE.getSetText()) || semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getEditableText())) ? SentryMaskingOptions.TEXT_VIEW_CLASS_NAME : "android.view.View";
        }
        return "android.view.View";
    }

    private static /* synthetic */ void get_rootCoordinates$annotations() {
    }

    public static final SemanticsConfiguration retrieveSemanticsConfiguration$sentry_android_replay_release(LayoutNode node) {
        q.g(node, "node");
        try {
            return node.getSemanticsConfiguration();
        } catch (Throwable th) {
            if (INSTANCE.getGetCollapsedSemanticsMethod() == null) {
                throw th;
            }
            Method getCollapsedSemanticsMethod = INSTANCE.getGetCollapsedSemanticsMethod();
            q.d(getCollapsedSemanticsMethod);
            return (SemanticsConfiguration) getCollapsedSemanticsMethod.invoke(node, new Object[0]);
        }
    }

    private final boolean shouldMask(SemanticsConfiguration semanticsConfiguration, boolean z10, SentryMaskingOptions sentryMaskingOptions) {
        String str = semanticsConfiguration != null ? (String) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SentryReplayModifiers.INSTANCE.getSentryPrivacy()) : null;
        if (q.b(str, "unmask")) {
            sentryMaskingOptions.trackCustomMasking();
            return false;
        }
        if (q.b(str, "mask")) {
            sentryMaskingOptions.trackCustomMasking();
            return true;
        }
        String proxyClassName = getProxyClassName(z10, semanticsConfiguration);
        if (sentryMaskingOptions.getUnmaskViewClasses().contains(proxyClassName)) {
            return false;
        }
        return sentryMaskingOptions.getMaskViewClasses().contains(proxyClassName);
    }

    private final void traverse(LayoutNode layoutNode, ViewHierarchyNode viewHierarchyNode, boolean z10, SentryMaskingOptions sentryMaskingOptions, ILogger iLogger) throws IllegalAccessException, InvocationTargetException {
        List<LayoutNode> children = SentryLayoutNodeHelper.INSTANCE.getChildren(layoutNode);
        if (children.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(children.size());
        int size = children.size();
        for (int i10 = 0; i10 < size; i10++) {
            LayoutNode layoutNode2 = children.get(i10);
            ViewHierarchyNode viewHierarchyNodeFromComposeNode = fromComposeNode(layoutNode2, viewHierarchyNode, i10, z10, sentryMaskingOptions, iLogger);
            if (viewHierarchyNodeFromComposeNode != null) {
                arrayList.add(viewHierarchyNodeFromComposeNode);
                traverse(layoutNode2, viewHierarchyNodeFromComposeNode, false, sentryMaskingOptions, iLogger);
            }
        }
        viewHierarchyNode.setChildren(arrayList);
    }

    public final boolean fromView(View view, ViewHierarchyNode viewHierarchyNode, SentryMaskingOptions options, ILogger logger) {
        q.g(view, "view");
        q.g(options, "options");
        q.g(logger, "logger");
        String name = view.getClass().getName();
        q.f(name, "getName(...)");
        m.N(name, "AndroidComposeView", false, 2, null);
        return false;
    }
}
