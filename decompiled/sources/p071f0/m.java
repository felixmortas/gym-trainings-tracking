package p071f0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f27823a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Fragment fragment, String str) {
        super(str);
        q.g(fragment, "fragment");
        this.f27823a = fragment;
    }

    public final Fragment a() {
        return this.f27823a;
    }
}
