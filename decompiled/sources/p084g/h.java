package p084g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p084g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28244a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Intent input) {
        q.g(context, "context");
        q.g(input, "input");
        return input;
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p070f.a c(int i10, Intent intent) {
        return new p070f.a(i10, intent);
    }
}
