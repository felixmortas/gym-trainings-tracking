package p084g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p070f.g;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p084g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28245a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, g input) {
        q.g(context, "context");
        q.g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        q.f(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return intentPutExtra;
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p070f.a c(int i10, Intent intent) {
        return new p070f.a(i10, intent);
    }
}
