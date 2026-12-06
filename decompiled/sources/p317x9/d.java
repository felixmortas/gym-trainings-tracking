package p317x9;

import android.graphics.Point;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.q;
import p161l9.c;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends LayoutShadowNode {
    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void addChildAt(ReactShadowNodeImpl child, int i10) {
        q.g(child, "child");
        super.addChildAt(child, i10);
        ThemedReactContext themedContext = getThemedContext();
        q.f(themedContext, "getThemedContext(...)");
        Point pointB = c.b(themedContext);
        child.setStyleWidth(pointB.x);
        child.setStyleHeight(pointB.y);
    }
}
