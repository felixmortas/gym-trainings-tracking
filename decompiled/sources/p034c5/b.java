package p034c5;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.github.penfeizhou.animation.io.b {
    @Override // com.github.penfeizhou.animation.io.b
    public void d(int i10) {
        super.d(i10);
        this.f20752a.order(ByteOrder.BIG_ENDIAN);
    }

    public void g(int i10) {
        b((byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY));
    }

    public void h(int i10) {
        b((byte) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY));
        b((byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
    }
}
