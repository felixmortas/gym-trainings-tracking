package com.swmansion.reanimated.layoutReanimation;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class TabNavigatorObserver {
    private final Set<Integer> mFragmentsWithListenerRegistry = new HashSet();
    private final ReaLayoutAnimator mReaLayoutAnimator;

    class FragmentLifecycleCallbacks extends I.k {
        private View firstScreen;
        private Method getActivityState;
        private Method getScreen;
        private final Set<Integer> screenTagsWithListener = new HashSet();
        private final List<View> nextTransition = new ArrayList();

        public FragmentLifecycleCallbacks(Fragment fragment) {
            if (ScreensHelper.isScreenFragment(fragment)) {
                try {
                    Method method = fragment.getClass().getMethod("getScreen", new Class[0]);
                    this.getScreen = method;
                    View view = (View) method.invoke(fragment, new Object[0]);
                    this.getActivityState = view.getClass().getMethod("getActivityState", new Class[0]);
                    addScreenListener(view);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                    Log.e("[Reanimated]", e10.getMessage() != null ? e10.getMessage() : "Unable to get screen activity state");
                }
            }
        }

        private void addScreenListener(View view) {
            if (this.screenTagsWithListener.contains(Integer.valueOf(view.getId()))) {
                return;
            }
            this.screenTagsWithListener.add(Integer.valueOf(view.getId()));
            view.addOnAttachStateChangeListener(TabNavigatorObserver.this.new OnAttachStateChangeListener());
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.swmansion.reanimated.layoutReanimation.f
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    this.f26760a.lambda$addScreenListener$0(view2, i10, i11, i12, i13, i14, i15, i16, i17);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addScreenListener$0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (this.nextTransition.isEmpty()) {
                return;
            }
            TabNavigatorObserver.this.mReaLayoutAnimator.getAnimationsManager().navigationTabChanged(this.nextTransition.get(0), this.nextTransition.get(1));
            this.nextTransition.clear();
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0050  */
        /* JADX WARN: Code duplicated, block: B:26:0x0055  */
        private void onFragmentUpdate(Fragment fragment, boolean z10) {
            String message;
            if (ScreensHelper.isScreenFragment(fragment)) {
                try {
                    View view = (View) this.getScreen.invoke(fragment, new Object[0]);
                    if (this.getActivityState.invoke(view, new Object[0]) == null) {
                        return;
                    }
                    addScreenListener(view);
                    View view2 = this.firstScreen;
                    if (view2 == null) {
                        this.firstScreen = view;
                        return;
                    }
                    if (z10) {
                        this.nextTransition.add(view2);
                        this.nextTransition.add(view);
                    } else {
                        this.nextTransition.add(view);
                        this.nextTransition.add(this.firstScreen);
                    }
                    this.firstScreen = null;
                } catch (IllegalAccessException e10) {
                    e = e10;
                    if (e.getMessage() != null) {
                        message = e.getMessage();
                    } else {
                        message = "Unable to get screen view";
                    }
                    Log.e("[Reanimated]", message);
                } catch (NullPointerException e11) {
                    e = e11;
                    if (e.getMessage() != null) {
                        message = e.getMessage();
                    } else {
                        message = "Unable to get screen view";
                    }
                    Log.e("[Reanimated]", message);
                } catch (InvocationTargetException e12) {
                    e = e12;
                    if (e.getMessage() != null) {
                        message = e.getMessage();
                    } else {
                        message = "Unable to get screen view";
                    }
                    Log.e("[Reanimated]", message);
                }
            }
        }

        @Override // androidx.fragment.app.I.k
        public void onFragmentAttached(I i10, Fragment fragment, Context context) {
            onFragmentUpdate(fragment, true);
        }

        @Override // androidx.fragment.app.I.k
        public void onFragmentDetached(I i10, Fragment fragment) {
            onFragmentUpdate(fragment, false);
        }
    }

    class OnAttachStateChangeListener implements View.OnAttachStateChangeListener {
        OnAttachStateChangeListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            TabNavigatorObserver.this.mReaLayoutAnimator.getAnimationsManager().visitNativeTreeAndMakeSnapshot(view);
        }
    }

    public TabNavigatorObserver(ReaLayoutAnimator reaLayoutAnimator) {
        this.mReaLayoutAnimator = reaLayoutAnimator;
    }

    public void handleScreenContainerUpdate(View view) {
        try {
            Fragment fragment = (Fragment) view.getClass().getMethod("getFragment", new Class[0]).invoke(view, new Object[0]);
            int id = fragment.getId();
            if (this.mFragmentsWithListenerRegistry.contains(Integer.valueOf(id))) {
                return;
            }
            this.mFragmentsWithListenerRegistry.add(Integer.valueOf(id));
            fragment.getParentFragmentManager().j1(new FragmentLifecycleCallbacks(fragment), true);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            Log.e("[Reanimated]", e10.getMessage() != null ? e10.getMessage() : "Unable to get screen fragment");
        }
    }
}
