package p071f0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27800b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment, String previousFragmentId) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId);
        q.g(fragment, "fragment");
        q.g(previousFragmentId, "previousFragmentId");
        this.f27800b = previousFragmentId;
    }
}
