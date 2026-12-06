package io.sentry.android.replay.util;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.r;
import p293vb.k;
import p293vb.n;
import p293vb.q;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseKtx"})
public final class MaskRenderer implements Closeable {
    private static final float MASK_CORNER_RADIUS = 10.0f;
    private final Lazy lazySinglePixelBitmap;
    private final Lazy maskingPaint$delegate;
    private final Lazy singlePixelBitmapCanvas$delegate;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.util.MaskRenderer$renderMasks$2, reason: invalid class name */
    static final class AnonymousClass2 extends r implements Function1 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ List<Rect> $maskedRects;
        final /* synthetic */ Matrix $scaleMatrix;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Bitmap bitmap, Matrix matrix, List<Rect> list, Canvas canvas) {
            super(1);
            this.$bitmap = bitmap;
            this.$scaleMatrix = matrix;
            this.$maskedRects = list;
            this.$canvas = canvas;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ViewHierarchyNode node) {
            q qVarA;
            Integer dominantColor;
            kotlin.jvm.internal.q.g(node, "node");
            if (node.getShouldMask() && node.getWidth() > 0 && node.getHeight() > 0) {
                if (node.getVisibleRect() == null) {
                    return Boolean.FALSE;
                }
                if (node instanceof ViewHierarchyNode.ImageViewHierarchyNode) {
                    qVarA = w.a(AbstractC2399p.e(node.getVisibleRect()), Integer.valueOf(MaskRenderer.this.dominantColorForRect(this.$bitmap, node.getVisibleRect(), this.$scaleMatrix)));
                } else {
                    if (node instanceof ViewHierarchyNode.TextViewHierarchyNode) {
                        ViewHierarchyNode.TextViewHierarchyNode textViewHierarchyNode = (ViewHierarchyNode.TextViewHierarchyNode) node;
                        TextLayout layout = textViewHierarchyNode.getLayout();
                        qVarA = w.a(ViewsKt.getVisibleRects(textViewHierarchyNode.getLayout(), node.getVisibleRect(), textViewHierarchyNode.getPaddingLeft(), textViewHierarchyNode.getPaddingTop()), Integer.valueOf(((layout == null || (dominantColor = layout.getDominantTextColor()) == null) && (dominantColor = textViewHierarchyNode.getDominantColor()) == null) ? -16777216 : dominantColor.intValue()));
                    } else {
                        qVarA = w.a(AbstractC2399p.e(node.getVisibleRect()), -16777216);
                    }
                }
                List list = (List) qVarA.a();
                MaskRenderer.this.getMaskingPaint().setColor(((Number) qVarA.b()).intValue());
                Canvas canvas = this.$canvas;
                MaskRenderer maskRenderer = MaskRenderer.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    canvas.drawRoundRect(new RectF((Rect) it.next()), MaskRenderer.MASK_CORNER_RADIUS, MaskRenderer.MASK_CORNER_RADIUS, maskRenderer.getMaskingPaint());
                }
                this.$maskedRects.addAll(list);
            }
            return Boolean.TRUE;
        }
    }

    public MaskRenderer() {
        n nVar = n.NONE;
        this.lazySinglePixelBitmap = k.b(nVar, MaskRenderer$lazySinglePixelBitmap$1.INSTANCE);
        this.singlePixelBitmapCanvas$delegate = k.b(nVar, new MaskRenderer$singlePixelBitmapCanvas$2(this));
        this.maskingPaint$delegate = k.b(nVar, MaskRenderer$maskingPaint$2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dominantColorForRect(Bitmap bitmap, Rect rect, Matrix matrix) {
        if (bitmap.isRecycled() || getSinglePixelBitmap$sentry_android_replay_release().isRecycled()) {
            return -16777216;
        }
        Rect rect2 = new Rect(rect);
        RectF rectF = new RectF(rect2);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        rectF.round(rect2);
        getSinglePixelBitmapCanvas().drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
        return getSinglePixelBitmap$sentry_android_replay_release().getPixel(0, 0);
    }

    static /* synthetic */ int dominantColorForRect$default(MaskRenderer maskRenderer, Bitmap bitmap, Rect rect, Matrix matrix, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            matrix = null;
        }
        return maskRenderer.dominantColorForRect(bitmap, rect, matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Paint getMaskingPaint() {
        return (Paint) this.maskingPaint$delegate.getValue();
    }

    private final Canvas getSinglePixelBitmapCanvas() {
        return (Canvas) this.singlePixelBitmapCanvas$delegate.getValue();
    }

    public static /* synthetic */ List renderMasks$default(MaskRenderer maskRenderer, Bitmap bitmap, ViewHierarchyNode viewHierarchyNode, Matrix matrix, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            matrix = null;
        }
        return maskRenderer.renderMasks(bitmap, viewHierarchyNode, matrix);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.lazySinglePixelBitmap.i() || getSinglePixelBitmap$sentry_android_replay_release().isRecycled()) {
            return;
        }
        getSinglePixelBitmap$sentry_android_replay_release().recycle();
    }

    public final Bitmap getSinglePixelBitmap$sentry_android_replay_release() {
        return (Bitmap) this.lazySinglePixelBitmap.getValue();
    }

    public final List<Rect> renderMasks(Bitmap bitmap, ViewHierarchyNode viewHierarchy, Matrix matrix) {
        kotlin.jvm.internal.q.g(bitmap, "bitmap");
        kotlin.jvm.internal.q.g(viewHierarchy, "viewHierarchy");
        if (bitmap.isRecycled()) {
            return AbstractC2399p.k();
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        viewHierarchy.traverse(new AnonymousClass2(bitmap, matrix, arrayList, canvas));
        return arrayList;
    }
}
