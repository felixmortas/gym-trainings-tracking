package com.facebook.react.views.image;

import P3.d;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class ReactImageDownloadListener<INFO> extends g implements d {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_LEVEL = 10000;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final class EmptyDrawable extends Drawable {
        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            q.g(canvas, "canvas");
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public ReactImageDownloadListener() {
        super(new EmptyDrawable());
    }

    @Override // P3.d
    public void onFailure(String id, Throwable throwable) {
        q.g(id, "id");
        q.g(throwable, "throwable");
    }

    @Override // P3.d
    public void onFinalImageSet(String id, INFO info, Animatable animatable) {
        q.g(id, "id");
    }

    @Override // P3.d
    public void onIntermediateImageFailed(String id, Throwable throwable) {
        q.g(id, "id");
        q.g(throwable, "throwable");
    }

    @Override // P3.d
    public void onIntermediateImageSet(String id, INFO info) {
        q.g(id, "id");
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        onProgressChange(i10, 10000);
        return super.onLevelChange(i10);
    }

    public void onProgressChange(int i10, int i11) {
    }

    @Override // P3.d
    public void onRelease(String id) {
        q.g(id, "id");
    }

    @Override // P3.d
    public void onSubmit(String id, Object obj) {
        q.g(id, "id");
    }
}
