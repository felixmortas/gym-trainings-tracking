package io.sentry.android.replay.viewhierarchy;

import Rb.m;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.SentryMaskingOptions;
import io.sentry.android.replay.R;
import io.sentry.android.replay.util.AndroidTextLayout;
import io.sentry.android.replay.util.TextLayout;
import io.sentry.android.replay.util.ViewsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public abstract class ViewHierarchyNode {
    private static final String SENTRY_MASK_TAG = "sentry-mask";
    private static final String SENTRY_UNMASK_TAG = "sentry-unmask";
    private List<? extends ViewHierarchyNode> children;
    private final int distance;
    private final float elevation;
    private final int height;
    private boolean isImportantForContentCapture;
    private final boolean isVisible;
    private final ViewHierarchyNode parent;
    private final boolean shouldMask;
    private final Rect visibleRect;
    private final int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f30145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f30146y;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isAssignableFrom(Class<?> cls, Set<String> set) {
            while (cls != null) {
                if (set.contains(cls.getName())) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        private final boolean isMaskContainer(View view, SentryMaskingOptions sentryMaskingOptions) {
            String maskViewContainerClass = sentryMaskingOptions.getMaskViewContainerClass();
            if (maskViewContainerClass == null) {
                return false;
            }
            return q.b(view.getClass().getName(), maskViewContainerClass);
        }

        private final boolean isUnmaskContainer(ViewParent viewParent, SentryMaskingOptions sentryMaskingOptions) {
            String unmaskViewContainerClass = sentryMaskingOptions.getUnmaskViewContainerClass();
            if (unmaskViewContainerClass == null) {
                return false;
            }
            return q.b(viewParent.getClass().getName(), unmaskViewContainerClass);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        /* JADX WARN: Code duplicated, block: B:17:0x003a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:20:0x0045  */
        /* JADX WARN: Code duplicated, block: B:22:0x0048  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:31:0x006e  */
        /* JADX WARN: Code duplicated, block: B:33:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x0089 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x009d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x009e  */
        private final boolean shouldMask(View view, SentryMaskingOptions sentryMaskingOptions) {
            Object tag;
            String str;
            Class<?> cls;
            Set<String> unmaskViewClasses;
            ViewParent parent;
            String lowerCase;
            Object tag2 = view.getTag();
            String str2 = tag2 instanceof String ? (String) tag2 : null;
            if (str2 != null) {
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                q.f(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 == null || !m.N(lowerCase2, ViewHierarchyNode.SENTRY_UNMASK_TAG, false, 2, null)) {
                    if (!q.b(view.getTag(R.id.sentry_privacy), "unmask")) {
                        tag = view.getTag();
                        if (tag instanceof String) {
                            str = (String) tag;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            q.f(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null || !m.N(lowerCase, ViewHierarchyNode.SENTRY_MASK_TAG, false, 2, null)) {
                                if (!q.b(view.getTag(R.id.sentry_privacy), "mask")) {
                                    if (!isMaskContainer(view, sentryMaskingOptions) && view.getParent() != null) {
                                        parent = view.getParent();
                                        q.f(parent, "getParent(...)");
                                        if (isUnmaskContainer(parent, sentryMaskingOptions)) {
                                            return false;
                                        }
                                    }
                                    cls = view.getClass();
                                    unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                    q.f(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                    if (isAssignableFrom(cls, unmaskViewClasses)) {
                                        return false;
                                    }
                                    Class<?> cls2 = view.getClass();
                                    Set<String> maskViewClasses = sentryMaskingOptions.getMaskViewClasses();
                                    q.f(maskViewClasses, "getMaskViewClasses(...)");
                                    return isAssignableFrom(cls2, maskViewClasses);
                                }
                            }
                        } else if (!q.b(view.getTag(R.id.sentry_privacy), "mask")) {
                            if (!isMaskContainer(view, sentryMaskingOptions)) {
                                parent = view.getParent();
                                q.f(parent, "getParent(...)");
                                if (isUnmaskContainer(parent, sentryMaskingOptions)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                            q.f(unmaskViewClasses, "getUnmaskViewClasses(...)");
                            if (isAssignableFrom(cls, unmaskViewClasses)) {
                                return false;
                            }
                            Class<?> cls3 = view.getClass();
                            Set<String> maskViewClasses2 = sentryMaskingOptions.getMaskViewClasses();
                            q.f(maskViewClasses2, "getMaskViewClasses(...)");
                            return isAssignableFrom(cls3, maskViewClasses2);
                        }
                        sentryMaskingOptions.trackCustomMasking();
                        return true;
                    }
                }
            } else if (!q.b(view.getTag(R.id.sentry_privacy), "unmask")) {
                tag = view.getTag();
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    q.f(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        if (!q.b(view.getTag(R.id.sentry_privacy), "mask")) {
                            if (!isMaskContainer(view, sentryMaskingOptions)) {
                                parent = view.getParent();
                                q.f(parent, "getParent(...)");
                                if (isUnmaskContainer(parent, sentryMaskingOptions)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                            q.f(unmaskViewClasses, "getUnmaskViewClasses(...)");
                            if (isAssignableFrom(cls, unmaskViewClasses)) {
                                return false;
                            }
                            Class<?> cls4 = view.getClass();
                            Set<String> maskViewClasses3 = sentryMaskingOptions.getMaskViewClasses();
                            q.f(maskViewClasses3, "getMaskViewClasses(...)");
                            return isAssignableFrom(cls4, maskViewClasses3);
                        }
                    } else if (!q.b(view.getTag(R.id.sentry_privacy), "mask")) {
                        if (!isMaskContainer(view, sentryMaskingOptions)) {
                            parent = view.getParent();
                            q.f(parent, "getParent(...)");
                            if (isUnmaskContainer(parent, sentryMaskingOptions)) {
                                return false;
                            }
                        }
                        cls = view.getClass();
                        unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                        q.f(unmaskViewClasses, "getUnmaskViewClasses(...)");
                        if (isAssignableFrom(cls, unmaskViewClasses)) {
                            return false;
                        }
                        Class<?> cls5 = view.getClass();
                        Set<String> maskViewClasses4 = sentryMaskingOptions.getMaskViewClasses();
                        q.f(maskViewClasses4, "getMaskViewClasses(...)");
                        return isAssignableFrom(cls5, maskViewClasses4);
                    }
                } else if (!q.b(view.getTag(R.id.sentry_privacy), "mask")) {
                    if (!isMaskContainer(view, sentryMaskingOptions)) {
                        parent = view.getParent();
                        q.f(parent, "getParent(...)");
                        if (isUnmaskContainer(parent, sentryMaskingOptions)) {
                            return false;
                        }
                    }
                    cls = view.getClass();
                    unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                    q.f(unmaskViewClasses, "getUnmaskViewClasses(...)");
                    if (isAssignableFrom(cls, unmaskViewClasses)) {
                        return false;
                    }
                    Class<?> cls6 = view.getClass();
                    Set<String> maskViewClasses5 = sentryMaskingOptions.getMaskViewClasses();
                    q.f(maskViewClasses5, "getMaskViewClasses(...)");
                    return isAssignableFrom(cls6, maskViewClasses5);
                }
                sentryMaskingOptions.trackCustomMasking();
                return true;
            }
            sentryMaskingOptions.trackCustomMasking();
            return false;
        }

        public final ViewHierarchyNode fromView(View view, ViewHierarchyNode viewHierarchyNode, int i10, SentryMaskingOptions options) {
            Drawable drawable;
            q.g(view, "view");
            q.g(options, "options");
            p293vb.q qVarIsVisibleToUser = ViewsKt.isVisibleToUser(view);
            boolean zBooleanValue = ((Boolean) qVarIsVisibleToUser.a()).booleanValue();
            Rect rect = (Rect) qVarIsVisibleToUser.b();
            boolean z10 = zBooleanValue && shouldMask(view, options);
            if (!(view instanceof TextView)) {
                if (!(view instanceof ImageView)) {
                    return new GenericViewHierarchyNode(view.getX(), view.getY(), view.getWidth(), view.getHeight(), (viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f) + view.getElevation(), i10, viewHierarchyNode, z10, false, zBooleanValue, rect);
                }
                if (viewHierarchyNode != null) {
                    viewHierarchyNode.setImportantForCaptureToAncestors(true);
                }
                ImageView imageView = (ImageView) view;
                return new ImageViewHierarchyNode(imageView.getX(), imageView.getY(), imageView.getWidth(), imageView.getHeight(), (viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f) + imageView.getElevation(), i10, viewHierarchyNode, z10 && (drawable = imageView.getDrawable()) != null && ViewsKt.isMaskable(drawable), true, zBooleanValue, rect);
            }
            if (viewHierarchyNode != null) {
                viewHierarchyNode.setImportantForCaptureToAncestors(true);
            }
            TextView textView = (TextView) view;
            Layout layout = textView.getLayout();
            AndroidTextLayout androidTextLayout = layout != null ? new AndroidTextLayout(layout) : null;
            int opaque = ViewsKt.toOpaque(textView.getCurrentTextColor());
            int totalPaddingLeft = textView.getTotalPaddingLeft();
            int totalPaddingTopSafe = ViewsKt.getTotalPaddingTopSafe(textView);
            float x10 = textView.getX();
            float y10 = textView.getY();
            int width = textView.getWidth();
            float elevation = 0.0f;
            int height = textView.getHeight();
            if (viewHierarchyNode != null) {
                elevation = viewHierarchyNode.getElevation();
            }
            return new TextViewHierarchyNode(androidTextLayout, Integer.valueOf(opaque), totalPaddingLeft, totalPaddingTopSafe, x10, y10, width, height, elevation + textView.getElevation(), i10, viewHierarchyNode, z10, true, zBooleanValue, rect);
        }

        private Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class GenericViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;

        public /* synthetic */ GenericViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, i10, i11, f12, i12, (i13 & 64) != 0 ? null : viewHierarchyNode, (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? false : z10, (i13 & 256) != 0 ? false : z11, (i13 & 512) != 0 ? false : z12, (i13 & 1024) != 0 ? null : rect);
        }

        public GenericViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z10, z11, z12, rect, null);
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class ImageViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;

        public /* synthetic */ ImageViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, i10, i11, f12, i12, (i13 & 64) != 0 ? null : viewHierarchyNode, (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? false : z10, (i13 & 256) != 0 ? false : z11, (i13 & 512) != 0 ? false : z12, (i13 & 1024) != 0 ? null : rect);
        }

        public ImageViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z10, z11, z12, rect, null);
        }
    }

    private static final class LCAResult {
        private final ViewHierarchyNode lca;
        private ViewHierarchyNode nodeSubtree;
        private ViewHierarchyNode otherNodeSubtree;

        public LCAResult(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3) {
            this.lca = viewHierarchyNode;
            this.nodeSubtree = viewHierarchyNode2;
            this.otherNodeSubtree = viewHierarchyNode3;
        }

        public static /* synthetic */ LCAResult copy$default(LCAResult lCAResult, ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                viewHierarchyNode = lCAResult.lca;
            }
            if ((i10 & 2) != 0) {
                viewHierarchyNode2 = lCAResult.nodeSubtree;
            }
            if ((i10 & 4) != 0) {
                viewHierarchyNode3 = lCAResult.otherNodeSubtree;
            }
            return lCAResult.copy(viewHierarchyNode, viewHierarchyNode2, viewHierarchyNode3);
        }

        public final ViewHierarchyNode component1() {
            return this.lca;
        }

        public final ViewHierarchyNode component2() {
            return this.nodeSubtree;
        }

        public final ViewHierarchyNode component3() {
            return this.otherNodeSubtree;
        }

        public final LCAResult copy(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3) {
            return new LCAResult(viewHierarchyNode, viewHierarchyNode2, viewHierarchyNode3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LCAResult)) {
                return false;
            }
            LCAResult lCAResult = (LCAResult) obj;
            return q.b(this.lca, lCAResult.lca) && q.b(this.nodeSubtree, lCAResult.nodeSubtree) && q.b(this.otherNodeSubtree, lCAResult.otherNodeSubtree);
        }

        public final ViewHierarchyNode getLca() {
            return this.lca;
        }

        public final ViewHierarchyNode getNodeSubtree() {
            return this.nodeSubtree;
        }

        public final ViewHierarchyNode getOtherNodeSubtree() {
            return this.otherNodeSubtree;
        }

        public int hashCode() {
            ViewHierarchyNode viewHierarchyNode = this.lca;
            int iHashCode = (viewHierarchyNode == null ? 0 : viewHierarchyNode.hashCode()) * 31;
            ViewHierarchyNode viewHierarchyNode2 = this.nodeSubtree;
            int iHashCode2 = (iHashCode + (viewHierarchyNode2 == null ? 0 : viewHierarchyNode2.hashCode())) * 31;
            ViewHierarchyNode viewHierarchyNode3 = this.otherNodeSubtree;
            return iHashCode2 + (viewHierarchyNode3 != null ? viewHierarchyNode3.hashCode() : 0);
        }

        public final void setNodeSubtree(ViewHierarchyNode viewHierarchyNode) {
            this.nodeSubtree = viewHierarchyNode;
        }

        public final void setOtherNodeSubtree(ViewHierarchyNode viewHierarchyNode) {
            this.otherNodeSubtree = viewHierarchyNode;
        }

        public String toString() {
            return "LCAResult(lca=" + this.lca + ", nodeSubtree=" + this.nodeSubtree + ", otherNodeSubtree=" + this.otherNodeSubtree + ')';
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class TextViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;
        private final Integer dominantColor;
        private final TextLayout layout;
        private final int paddingLeft;
        private final int paddingTop;

        public /* synthetic */ TextViewHierarchyNode(TextLayout textLayout, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? null : textLayout, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? 0 : i10, (i15 & 8) != 0 ? 0 : i11, f10, f11, i12, i13, f12, i14, (i15 & 1024) != 0 ? null : viewHierarchyNode, (i15 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? false : z10, (i15 & 4096) != 0 ? false : z11, (i15 & 8192) != 0 ? false : z12, (i15 & 16384) != 0 ? null : rect);
        }

        public final Integer getDominantColor() {
            return this.dominantColor;
        }

        public final TextLayout getLayout() {
            return this.layout;
        }

        public final int getPaddingLeft() {
            return this.paddingLeft;
        }

        public final int getPaddingTop() {
            return this.paddingTop;
        }

        public TextViewHierarchyNode(TextLayout textLayout, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect) {
            super(f10, f11, i12, i13, f12, i14, viewHierarchyNode, z10, z11, z12, rect, null);
            this.layout = textLayout;
            this.dominantColor = num;
            this.paddingLeft = i10;
            this.paddingTop = i11;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$isObscured$2, reason: invalid class name */
    static final class AnonymousClass2 extends r implements Function1 {
        final /* synthetic */ G $isObscured;
        final /* synthetic */ ViewHierarchyNode $node;
        final /* synthetic */ ViewHierarchyNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(G g10, ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2) {
            super(1);
            this.$isObscured = g10;
            this.$node = viewHierarchyNode;
            this.this$0 = viewHierarchyNode2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ViewHierarchyNode otherNode) {
            q.g(otherNode, "otherNode");
            if (otherNode.getVisibleRect() == null || this.$isObscured.f30991a) {
                return Boolean.FALSE;
            }
            if (!otherNode.isVisible() || !otherNode.isImportantForContentCapture() || !otherNode.getVisibleRect().contains(this.$node.getVisibleRect())) {
                return Boolean.FALSE;
            }
            if (otherNode.getElevation() > this.$node.getElevation()) {
                this.$isObscured.f30991a = true;
                return Boolean.FALSE;
            }
            if (otherNode.getElevation() == this.$node.getElevation()) {
                LCAResult lCAResultFindLCA = this.this$0.findLCA(this.$node, otherNode);
                ViewHierarchyNode viewHierarchyNodeComponent1 = lCAResultFindLCA.component1();
                ViewHierarchyNode viewHierarchyNodeComponent2 = lCAResultFindLCA.component2();
                ViewHierarchyNode viewHierarchyNodeComponent3 = lCAResultFindLCA.component3();
                if (!q.b(viewHierarchyNodeComponent1, otherNode) && viewHierarchyNodeComponent3 != null && viewHierarchyNodeComponent2 != null) {
                    this.$isObscured.f30991a = viewHierarchyNodeComponent3.getDistance() > viewHierarchyNodeComponent2.getDistance();
                    return Boolean.valueOf(!this.$isObscured.f30991a);
                }
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ ViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z10, z11, z12, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LCAResult findLCA(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2) {
        ViewHierarchyNode viewHierarchyNode3 = null;
        ViewHierarchyNode viewHierarchyNode4 = q.b(this, viewHierarchyNode) ? this : null;
        ViewHierarchyNode viewHierarchyNode5 = q.b(this, viewHierarchyNode2) ? this : null;
        List<? extends ViewHierarchyNode> list = this.children;
        if (list != null) {
            q.d(list);
            for (ViewHierarchyNode viewHierarchyNode6 : list) {
                LCAResult lCAResultFindLCA = viewHierarchyNode6.findLCA(viewHierarchyNode, viewHierarchyNode2);
                if (lCAResultFindLCA.getLca() != null) {
                    return lCAResultFindLCA;
                }
                if (lCAResultFindLCA.getNodeSubtree() != null) {
                    viewHierarchyNode4 = viewHierarchyNode6;
                }
                if (lCAResultFindLCA.getOtherNodeSubtree() != null) {
                    viewHierarchyNode5 = viewHierarchyNode6;
                }
            }
        }
        if (viewHierarchyNode4 != null && viewHierarchyNode5 != null) {
            viewHierarchyNode3 = this;
        }
        return new LCAResult(viewHierarchyNode3, viewHierarchyNode4, viewHierarchyNode5);
    }

    public static final ViewHierarchyNode fromView(View view, ViewHierarchyNode viewHierarchyNode, int i10, SentryMaskingOptions sentryMaskingOptions) {
        return Companion.fromView(view, viewHierarchyNode, i10, sentryMaskingOptions);
    }

    public final List<ViewHierarchyNode> getChildren() {
        return this.children;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final float getElevation() {
        return this.elevation;
    }

    public final int getHeight() {
        return this.height;
    }

    public final ViewHierarchyNode getParent() {
        return this.parent;
    }

    public final boolean getShouldMask() {
        return this.shouldMask;
    }

    public final Rect getVisibleRect() {
        return this.visibleRect;
    }

    public final int getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.f30145x;
    }

    public final float getY() {
        return this.f30146y;
    }

    public final boolean isImportantForContentCapture() {
        return this.isImportantForContentCapture;
    }

    public final boolean isObscured(ViewHierarchyNode node) {
        q.g(node, "node");
        if (this.parent != null) {
            throw new IllegalArgumentException("This method should be called on the root node of the view hierarchy.");
        }
        if (node.visibleRect == null) {
            return false;
        }
        G g10 = new G();
        traverse(new AnonymousClass2(g10, node, this));
        return g10.f30991a;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setChildren(List<? extends ViewHierarchyNode> list) {
        this.children = list;
    }

    public final void setImportantForCaptureToAncestors(boolean z10) {
        for (ViewHierarchyNode viewHierarchyNode = this.parent; viewHierarchyNode != null; viewHierarchyNode = viewHierarchyNode.parent) {
            viewHierarchyNode.isImportantForContentCapture = z10;
        }
    }

    public final void setImportantForContentCapture(boolean z10) {
        this.isImportantForContentCapture = z10;
    }

    public final void traverse(Function1 callback) {
        List<? extends ViewHierarchyNode> list;
        q.g(callback, "callback");
        if (!((Boolean) callback.invoke(this)).booleanValue() || (list = this.children) == null) {
            return;
        }
        q.d(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ViewHierarchyNode) it.next()).traverse(callback);
        }
    }

    private ViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect) {
        this.f30145x = f10;
        this.f30146y = f11;
        this.width = i10;
        this.height = i11;
        this.elevation = f12;
        this.distance = i12;
        this.parent = viewHierarchyNode;
        this.shouldMask = z10;
        this.isImportantForContentCapture = z11;
        this.isVisible = z12;
        this.visibleRect = rect;
    }

    public /* synthetic */ ViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z10, boolean z11, boolean z12, Rect rect, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, f12, i12, (i13 & 64) != 0 ? null : viewHierarchyNode, (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? false : z10, (i13 & 256) != 0 ? false : z11, (i13 & 512) != 0 ? false : z12, (i13 & 1024) != 0 ? null : rect, null);
    }
}
