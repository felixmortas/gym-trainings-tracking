package p304w9;

import Ob.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.reactnativekeyboardcontroller.d;
import java.util.Map;
import kotlin.jvm.internal.q;
import p213p9.a;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f37479a = L.k(w.a("com.android.inputmethod.latin", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26314a), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26314a))), w.a("com.google.android.inputmethod.latin", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26316c), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26315b))), w.a("com.touchtype.swiftkey", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26322i), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26321h))), w.a("com.google.android.googlequicksearchbox", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26318e), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26317d))), w.a("com.google.android.tts", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26318e), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26317d))), w.a("ru.yandex.androidkeyboard", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26324k), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26323j))), w.a("com.samsung.android.honeyboard", w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26320g), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26319f))));

    public static final a a(Context context, int i10) {
        q.g(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, d.f26325a);
        q.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return new a(typedArrayObtainStyledAttributes.getColor(d.f26326b, -16777216), typedArrayObtainStyledAttributes.getInt(d.f26327c, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final int b(ThemedReactContext themedReactContext) {
        q.g(themedReactContext, "<this>");
        String strA = p161l9.c.a(themedReactContext);
        boolean zC = p161l9.c.c(themedReactContext);
        a.b(a.f34551a, "Skins", "Current IME: " + strA, null, 4, null);
        p293vb.q qVarA = (p293vb.q) f37479a.get(strA);
        if (qVarA == null) {
            qVarA = w.a(Integer.valueOf(com.reactnativekeyboardcontroller.c.f26316c), Integer.valueOf(com.reactnativekeyboardcontroller.c.f26315b));
        }
        int iIntValue = ((Number) qVarA.a()).intValue();
        int iIntValue2 = ((Number) qVarA.b()).intValue();
        if (zC && Build.VERSION.SDK_INT > 29) {
            iIntValue = iIntValue2;
        }
        return a(themedReactContext, iIntValue).a();
    }

    public static final int c(int i10, int i11) {
        return Color.argb(Color.alpha(i10), k.j(Color.red(i10) + i11, 0, SetSpanOperation.SPAN_MAX_PRIORITY), k.j(Color.green(i10) + i11, 0, SetSpanOperation.SPAN_MAX_PRIORITY), k.j(Color.blue(i10) + i11, 0, SetSpanOperation.SPAN_MAX_PRIORITY));
    }
}
