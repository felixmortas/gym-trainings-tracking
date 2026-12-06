package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import io.sentry.protocol.Request;

/* JADX INFO: loaded from: classes.dex */
class A implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final I f13625a;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f13626a;

        a(O o10) {
            this.f13626a = o10;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f13626a.k();
            this.f13626a.m();
            Z.u((ViewGroup) fragmentK.mView.getParent(), A.this.f13625a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    A(I i10) {
        this.f13625a = i10;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        O oZ;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f13625a);
        }
        if (!Request.JsonKeys.FRAGMENT.equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p057e0.c.f27545a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(p057e0.c.f27546b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p057e0.c.f27547c, -1);
        String string = typedArrayObtainStyledAttributes.getString(p057e0.c.f27548d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !AbstractC1195y.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM0 = resourceId != -1 ? this.f13625a.m0(resourceId) : null;
        if (fragmentM0 == null && string != null) {
            fragmentM0 = this.f13625a.n0(string);
        }
        if (fragmentM0 == null && id != -1) {
            fragmentM0 = this.f13625a.m0(id);
        }
        if (fragmentM0 == null) {
            fragmentM0 = this.f13625a.y0().a(context.getClassLoader(), attributeValue);
            fragmentM0.mFromLayout = true;
            fragmentM0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentM0.mContainerId = id;
            fragmentM0.mTag = string;
            fragmentM0.mInLayout = true;
            I i10 = this.f13625a;
            fragmentM0.mFragmentManager = i10;
            fragmentM0.mHost = i10.A0();
            fragmentM0.onInflate(this.f13625a.A0().f(), attributeSet, fragmentM0.mSavedFragmentState);
            oZ = this.f13625a.l(fragmentM0);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM0.mInLayout = true;
            I i11 = this.f13625a;
            fragmentM0.mFragmentManager = i11;
            fragmentM0.mHost = i11.A0();
            fragmentM0.onInflate(this.f13625a.A0().f(), attributeSet, fragmentM0.mSavedFragmentState);
            oZ = this.f13625a.z(fragmentM0);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        p071f0.c.g(fragmentM0, viewGroup);
        fragmentM0.mContainer = viewGroup;
        oZ.m();
        oZ.j();
        View view2 = fragmentM0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM0.mView.getTag() == null) {
            fragmentM0.mView.setTag(string);
        }
        fragmentM0.mView.addOnAttachStateChangeListener(new a(oZ));
        return fragmentM0.mView;
    }
}
