package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class FabricNameComponentMapping {
    public static final FabricNameComponentMapping INSTANCE = new FabricNameComponentMapping();
    private static final Map<String, String> componentNames = L.k(w.a("View", "RCTView"), w.a("Image", ReactImageManager.REACT_CLASS), w.a("ScrollView", ReactScrollViewManager.REACT_CLASS), w.a("Slider", "RCTSlider"), w.a("ModalHostView", ReactModalHostManager.REACT_CLASS), w.a("Paragraph", ReactTextViewManager.REACT_CLASS), w.a("Text", ReactTextViewManager.REACT_CLASS), w.a("RawText", ReactRawTextManager.REACT_CLASS), w.a("ActivityIndicatorView", ReactProgressBarViewManager.REACT_CLASS), w.a("ShimmeringView", "RKShimmeringView"), w.a("TemplateView", "RCTTemplateView"), w.a("AxialGradientView", "RCTAxialGradientView"), w.a("Video", "RCTVideo"), w.a("Map", "RCTMap"), w.a("WebView", "RCTWebView"), w.a("Keyframes", "RCTKeyframes"), w.a("ImpressionTrackingView", "RCTImpressionTrackingView"));

    private FabricNameComponentMapping() {
    }

    public static final String getFabricComponentName(String componentName) {
        q.g(componentName, "componentName");
        String str = componentNames.get(componentName);
        return str == null ? componentName : str;
    }
}
