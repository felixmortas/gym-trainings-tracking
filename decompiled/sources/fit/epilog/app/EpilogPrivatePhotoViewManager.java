package fit.epilog.app;

import android.widget.ImageView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogPrivatePhotoViewManager extends SimpleViewManager<ImageView> {
    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogPrivatePhotoView";
    }

    @ReactProp(name = ViewProps.RESIZE_MODE)
    public final void mode(ImageView view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setScaleType(kotlin.jvm.internal.q.b(str, "contain") ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP);
    }

    @ReactProp(name = "photoSource")
    public final void source(ImageView view, ReadableMap readableMap) {
        kotlin.jvm.internal.q.g(view, "view");
        ((q) view).setPhoto(readableMap);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ImageView createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return new q(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ImageView view) {
        kotlin.jvm.internal.q.g(view, "view");
        ((q) view).a();
        super.onDropViewInstance(view);
    }
}
