package com.facebook.react.views.unimplementedview;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.C;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactUnimplementedView extends LinearLayout {
    private final C textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactUnimplementedView(Context context) {
        super(context);
        q.g(context, "context");
        C c10 = new C(context);
        this.textView = c10;
        c10.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        c10.setGravity(17);
        c10.setTextColor(-1);
        setBackgroundColor(1442775040);
        setGravity(1);
        setOrientation(1);
        addView(c10);
    }

    public final void setName$ReactAndroid_release(String name) {
        q.g(name, "name");
        this.textView.setText("'" + name + "' is not Fabric compatible yet.");
    }
}
