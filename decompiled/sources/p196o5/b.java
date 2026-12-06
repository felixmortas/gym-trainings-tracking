package p196o5;

import android.text.TextUtils;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.github.penfeizhou.animation.io.b {
    public void g(int i10) {
        i(i10 - 1);
    }

    public void h(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            e(4);
            return;
        }
        b((byte) (str.charAt(0) & 255));
        b((byte) (str.charAt(1) & 255));
        b((byte) (str.charAt(2) & 255));
        b((byte) (str.charAt(3) & 255));
    }

    public void i(int i10) {
        b((byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY));
    }

    public void j(int i10) {
        b((byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY));
    }
}
