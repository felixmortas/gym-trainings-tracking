package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.imagehelper.ImageSource;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.horcrux.svg.events.SvgLoadEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import p089g4.C2015t;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class ImageView extends RenderableView {
    private String mAlign;
    private SVGLength mH;
    private int mImageHeight;
    private int mImageWidth;
    private final AtomicBoolean mLoading;
    private int mMeetOrSlice;
    private SVGLength mW;
    private SVGLength mX;
    private SVGLength mY;
    private String uriString;

    public ImageView(ReactContext reactContext) {
        super(reactContext);
        this.mLoading = new AtomicBoolean(false);
    }

    private void doRender(Canvas canvas, Paint paint, Bitmap bitmap, float f10) {
        if (this.mImageWidth == 0 || this.mImageHeight == 0) {
            this.mImageWidth = bitmap.getWidth();
            this.mImageHeight = bitmap.getHeight();
        }
        RectF rect = getRect();
        RectF rectF = new RectF(0.0f, 0.0f, this.mImageWidth, this.mImageHeight);
        ViewBox.getTransform(rectF, rect, this.mAlign, this.mMeetOrSlice).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f10 * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    private RectF getRect() {
        double dRelativeOnWidth = relativeOnWidth(this.mX);
        double dRelativeOnHeight = relativeOnHeight(this.mY);
        double dRelativeOnWidth2 = relativeOnWidth(this.mW);
        double dRelativeOnHeight2 = relativeOnHeight(this.mH);
        if (dRelativeOnWidth2 == 0.0d) {
            dRelativeOnWidth2 = this.mImageWidth * this.mScale;
        }
        if (dRelativeOnHeight2 == 0.0d) {
            dRelativeOnHeight2 = this.mImageHeight * this.mScale;
        }
        return new RectF((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) (dRelativeOnWidth + dRelativeOnWidth2), (float) (dRelativeOnHeight + dRelativeOnHeight2));
    }

    private void loadBitmap(C2015t c2015t, com.facebook.imagepipeline.request.b bVar) {
        this.mLoading.set(true);
        c2015t.k(bVar, this.mContext).c(new p103h4.b() { // from class: com.horcrux.svg.ImageView.1
            @Override // F3.b
            public void onFailureImpl(F3.c cVar) {
                ImageView.this.mLoading.set(false);
                p298w3.a.L(ReactConstants.TAG, cVar.b(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
            }

            @Override // p103h4.b
            public void onNewResultImpl(Bitmap bitmap) {
                ImageView imageView = ImageView.this;
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(imageView.mContext, imageView.getId());
                int surfaceId = UIManagerHelper.getSurfaceId(ImageView.this);
                int id = ImageView.this.getId();
                ImageView imageView2 = ImageView.this;
                eventDispatcherForReactTag.dispatchEvent(new SvgLoadEvent(surfaceId, id, imageView2.mContext, imageView2.uriString, bitmap.getWidth(), bitmap.getHeight()));
                ImageView.this.mLoading.set(false);
                SvgView svgView = ImageView.this.getSvgView();
                if (svgView != null) {
                    svgView.invalidate();
                }
            }
        }, p259t3.f.v());
    }

    private void tryRenderFromBitmapCache(C2015t c2015t, com.facebook.imagepipeline.request.b bVar, Canvas canvas, Paint paint, float f10) {
        F3.c cVarO = c2015t.o(bVar, this.mContext);
        try {
            try {
                p337z3.a aVar = (p337z3.a) cVarO.getResult();
                try {
                    if (aVar == null) {
                        cVarO.close();
                        return;
                    }
                    try {
                        com.facebook.imagepipeline.image.d dVar = (com.facebook.imagepipeline.image.d) aVar.v();
                        if (!(dVar instanceof com.facebook.imagepipeline.image.c)) {
                            p337z3.a.o(aVar);
                            cVarO.close();
                            return;
                        }
                        Bitmap bitmapY0 = ((com.facebook.imagepipeline.image.c) dVar).Y0();
                        if (bitmapY0 == null) {
                            p337z3.a.o(aVar);
                            cVarO.close();
                        } else {
                            doRender(canvas, paint, bitmapY0, f10);
                            p337z3.a.o(aVar);
                            cVarO.close();
                        }
                    } catch (Exception e10) {
                        throw new IllegalStateException(e10);
                    }
                } catch (Throwable th) {
                    p337z3.a.o(aVar);
                    throw th;
                }
            } catch (Exception e11) {
                throw new IllegalStateException(e11);
            }
        } catch (Throwable th2) {
            cVarO.close();
            throw th2;
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f10) {
        if (this.mLoading.get()) {
            return;
        }
        C2015t c2015tA = L3.d.a();
        com.facebook.imagepipeline.request.b bVarFromUri = com.facebook.imagepipeline.request.b.fromUri(new ImageSource(this.mContext, this.uriString).getUri());
        if (c2015tA.u(bVarFromUri)) {
            tryRenderFromBitmapCache(c2015tA, bVarFromUri, canvas, paint, f10 * this.mOpacity);
        } else {
            loadBitmap(c2015tA, bVarFromUri);
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        this.mPath = path;
        path.addRect(getRect(), Path.Direction.CW);
        return this.mPath;
    }

    public void setAlign(String str) {
        this.mAlign = str;
        invalidate();
    }

    public void setHeight(Dynamic dynamic) {
        this.mH = SVGLength.from(dynamic);
        invalidate();
    }

    public void setMeetOrSlice(int i10) {
        this.mMeetOrSlice = i10;
        invalidate();
    }

    public void setSrc(ReadableMap readableMap) {
        if (readableMap != null) {
            String string = readableMap.getString("uri");
            this.uriString = string;
            if (string == null || string.isEmpty()) {
                return;
            }
            if (readableMap.hasKey("width") && readableMap.hasKey("height")) {
                this.mImageWidth = readableMap.getInt("width");
                this.mImageHeight = readableMap.getInt("height");
            } else {
                this.mImageWidth = 0;
                this.mImageHeight = 0;
            }
            if (Uri.parse(this.uriString).getScheme() == null) {
                ResourceDrawableIdHelper.getInstance().getResourceDrawableUri(this.mContext, this.uriString);
            }
        }
    }

    public void setWidth(Dynamic dynamic) {
        this.mW = SVGLength.from(dynamic);
        invalidate();
    }

    public void setX(Dynamic dynamic) {
        this.mX = SVGLength.from(dynamic);
        invalidate();
    }

    public void setY(Dynamic dynamic) {
        this.mY = SVGLength.from(dynamic);
        invalidate();
    }
}
