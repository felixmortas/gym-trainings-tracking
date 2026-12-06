package com.facebook.react.views.imagehelper;

import com.facebook.react.modules.fresco.ImageCacheControl;
import java.util.List;
import kotlin.jvm.internal.q;
import p089g4.C2015t;
import p089g4.x;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiSourceHelper {
    public static final MultiSourceHelper INSTANCE = new MultiSourceHelper();

    public static final class MultiSourceResult {
        public final ImageSource bestResult;
        public final ImageSource bestResultInCache;

        public MultiSourceResult(ImageSource imageSource, ImageSource imageSource2) {
            this.bestResult = imageSource;
            this.bestResultInCache = imageSource2;
        }
    }

    private MultiSourceHelper() {
    }

    public static final MultiSourceResult getBestSourceForSize(int i10, int i11, List<? extends ImageSource> sources) {
        q.g(sources, "sources");
        return getBestSourceForSize(i10, i11, sources, 1.0d);
    }

    public static final MultiSourceResult getBestSourceForSize(int i10, int i11, List<? extends ImageSource> sources, double d10) {
        q.g(sources, "sources");
        if (sources.isEmpty()) {
            return new MultiSourceResult(null, null);
        }
        if (sources.size() == 1) {
            return new MultiSourceResult(sources.get(0), null);
        }
        if (i10 <= 0 || i11 <= 0) {
            return new MultiSourceResult(null, null);
        }
        C2015t c2015tJ = x.l().j();
        q.f(c2015tJ, "getImagePipeline(...)");
        double d11 = ((double) (i10 * i11)) * d10;
        double d12 = Double.MAX_VALUE;
        double d13 = Double.MAX_VALUE;
        ImageSource imageSource = null;
        ImageSource imageSource2 = null;
        for (ImageSource imageSource3 : sources) {
            double dAbs = Math.abs(1.0d - (imageSource3.getSize() / d11));
            if (dAbs < d12) {
                imageSource2 = imageSource3;
                d12 = dAbs;
            }
            if (dAbs < d13 && imageSource3.getCacheControl() != ImageCacheControl.RELOAD && (c2015tJ.t(imageSource3.getUri()) || c2015tJ.v(imageSource3.getUri()))) {
                imageSource = imageSource3;
                d13 = dAbs;
            }
        }
        return new MultiSourceResult(imageSource2, (imageSource == null || imageSource2 == null || !q.b(imageSource.getSource(), imageSource2.getSource())) ? imageSource : null);
    }
}
