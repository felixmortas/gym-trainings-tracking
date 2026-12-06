package p071f0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class o extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Fragment f27825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27826c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Fragment fragment, Fragment expectedParentFragment, int i10) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + expectedParentFragment + " via container with ID " + i10 + " without using parent's childFragmentManager");
        q.g(fragment, "fragment");
        q.g(expectedParentFragment, "expectedParentFragment");
        this.f27825b = expectedParentFragment;
        this.f27826c = i10;
    }
}
