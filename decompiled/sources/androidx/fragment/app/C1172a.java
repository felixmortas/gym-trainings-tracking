package androidx.fragment.app;

import android.util.Log;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1172a extends Q implements I.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final I f13893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f13894u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f13895v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f13896w;

    C1172a(I i10) {
        super(i10.y0(), i10.A0() != null ? i10.A0().f().getClassLoader() : null);
        this.f13895v = -1;
        this.f13896w = false;
        this.f13893t = i10;
    }

    void A() {
        for (int size = this.f13795c.size() - 1; size >= 0; size--) {
            Q.a aVar = (Q.a) this.f13795c.get(size);
            Fragment fragment = aVar.f13813b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f13896w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(I.p1(this.f13800h));
                fragment.setSharedElementNames(this.f13809q, this.f13808p);
            }
            switch (aVar.f13812a) {
                case 1:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, true);
                    this.f13893t.k1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f13812a);
                case 3:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.l(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.w1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, true);
                    this.f13893t.K0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.q(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, true);
                    this.f13893t.A(fragment);
                    break;
                case 8:
                    this.f13893t.u1(null);
                    break;
                case Spacing.BLOCK /* 9 */:
                    this.f13893t.u1(fragment);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    this.f13893t.t1(fragment, aVar.f13819h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment B(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f13795c.size()) {
            Q.a aVar = (Q.a) this.f13795c.get(i10);
            int i11 = aVar.f13812a;
            if (i11 == 1) {
                arrayList.add(aVar.f13813b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f13813b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f13795c.add(i10, new Q.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            Q.a aVar2 = new Q.a(3, fragment4, true);
                            aVar2.f13815d = aVar.f13815d;
                            aVar2.f13817f = aVar.f13817f;
                            aVar2.f13816e = aVar.f13816e;
                            aVar2.f13818g = aVar.f13818g;
                            this.f13795c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f13795c.remove(i10);
                    i10--;
                } else {
                    aVar.f13812a = 1;
                    aVar.f13814c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f13813b);
                Fragment fragment5 = aVar.f13813b;
                if (fragment5 == fragment2) {
                    this.f13795c.add(i10, new Q.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f13813b);
            } else if (i11 == 8) {
                this.f13795c.add(i10, new Q.a(9, fragment2, true));
                aVar.f13814c = true;
                i10++;
                fragment2 = aVar.f13813b;
            }
            i10++;
        }
        return fragment2;
    }

    public String C() {
        return this.f13803k;
    }

    public void D() {
        if (this.f13811s != null) {
            for (int i10 = 0; i10 < this.f13811s.size(); i10++) {
                ((Runnable) this.f13811s.get(i10)).run();
            }
            this.f13811s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment E(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f13795c.size() - 1; size >= 0; size--) {
            Q.a aVar = (Q.a) this.f13795c.get(size);
            int i10 = aVar.f13812a;
            if (i10 == 1) {
                arrayList.remove(aVar.f13813b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f13813b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f13813b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        fragment = aVar.f13813b;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        aVar.f13820i = aVar.f13819h;
                        break;
                }
            } else {
                arrayList.add(aVar.f13813b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.I.m
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (I.N0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f13801i) {
            return true;
        }
        this.f13893t.k(this);
        return true;
    }

    @Override // androidx.fragment.app.Q
    public int g() {
        return w(false, true);
    }

    @Override // androidx.fragment.app.Q
    public int h() {
        return w(true, true);
    }

    @Override // androidx.fragment.app.Q
    public void i() {
        k();
        this.f13893t.f0(this, false);
    }

    @Override // androidx.fragment.app.Q
    public void j() {
        k();
        this.f13893t.f0(this, true);
    }

    @Override // androidx.fragment.app.Q
    void l(int i10, Fragment fragment, String str, int i11) {
        super.l(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f13893t;
    }

    @Override // androidx.fragment.app.Q
    public Q m(Fragment fragment) {
        I i10 = fragment.mFragmentManager;
        if (i10 == null || i10 == this.f13893t) {
            return super.m(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f13895v >= 0) {
            sb2.append(" #");
            sb2.append(this.f13895v);
        }
        if (this.f13803k != null) {
            sb2.append(" ");
            sb2.append(this.f13803k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    void u(int i10) {
        if (this.f13801i) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f13795c.size();
            for (int i11 = 0; i11 < size; i11++) {
                Q.a aVar = (Q.a) this.f13795c.get(i11);
                Fragment fragment = aVar.f13813b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f13813b + " to " + aVar.f13813b.mBackStackNesting);
                    }
                }
            }
        }
    }

    void v() {
        int size = this.f13795c.size() - 1;
        while (size >= 0) {
            Q.a aVar = (Q.a) this.f13795c.get(size);
            if (aVar.f13814c) {
                if (aVar.f13812a == 8) {
                    aVar.f13814c = false;
                    this.f13795c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f13813b.mContainerId;
                    aVar.f13812a = 2;
                    aVar.f13814c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        Q.a aVar2 = (Q.a) this.f13795c.get(i11);
                        if (aVar2.f13814c && aVar2.f13813b.mContainerId == i10) {
                            this.f13795c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int w(boolean z10, boolean z11) {
        if (this.f13894u) {
            throw new IllegalStateException("commit already called");
        }
        if (I.N0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new W("FragmentManager"));
            x("  ", printWriter);
            printWriter.close();
        }
        this.f13894u = true;
        if (this.f13801i) {
            this.f13895v = this.f13893t.o();
        } else {
            this.f13895v = -1;
        }
        if (z11) {
            this.f13893t.c0(this, z10);
        }
        return this.f13895v;
    }

    public void x(String str, PrintWriter printWriter) {
        y(str, printWriter, true);
    }

    public void y(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f13803k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f13895v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f13894u);
            if (this.f13800h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f13800h));
            }
            if (this.f13796d != 0 || this.f13797e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13796d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13797e));
            }
            if (this.f13798f != 0 || this.f13799g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13798f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13799g));
            }
            if (this.f13804l != 0 || this.f13805m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13804l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f13805m);
            }
            if (this.f13806n != 0 || this.f13807o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13806n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f13807o);
            }
        }
        if (this.f13795c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f13795c.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q.a aVar = (Q.a) this.f13795c.get(i10);
            switch (aVar.f13812a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case Spacing.BLOCK /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f13812a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f13813b);
            if (z10) {
                if (aVar.f13815d != 0 || aVar.f13816e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f13815d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f13816e));
                }
                if (aVar.f13817f != 0 || aVar.f13818g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f13817f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f13818g));
                }
            }
        }
    }

    void z() {
        int size = this.f13795c.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q.a aVar = (Q.a) this.f13795c.get(i10);
            Fragment fragment = aVar.f13813b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f13896w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f13800h);
                fragment.setSharedElementNames(this.f13808p, this.f13809q);
            }
            switch (aVar.f13812a) {
                case 1:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, false);
                    this.f13893t.l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f13812a);
                case 3:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.k1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.K0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, false);
                    this.f13893t.w1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.A(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f13815d, aVar.f13816e, aVar.f13817f, aVar.f13818g);
                    this.f13893t.s1(fragment, false);
                    this.f13893t.q(fragment);
                    break;
                case 8:
                    this.f13893t.u1(fragment);
                    break;
                case Spacing.BLOCK /* 9 */:
                    this.f13893t.u1(null);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    this.f13893t.t1(fragment, aVar.f13820i);
                    break;
            }
        }
    }
}
