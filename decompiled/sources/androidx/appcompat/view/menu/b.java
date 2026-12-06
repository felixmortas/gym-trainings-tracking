package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f11061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f11062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g f11063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f11064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f11065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m.a f11066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected n f11069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11070j;

    public b(Context context, int i10, int i11) {
        this.f11061a = context;
        this.f11064d = LayoutInflater.from(context);
        this.f11067g = i10;
        this.f11068h = i11;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z10) {
        m.a aVar = this.f11066f;
        if (aVar != null) {
            aVar.a(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(m.a aVar) {
        this.f11066f = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.m
    public boolean d(r rVar) {
        m.a aVar = this.f11066f;
        g gVar = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            gVar = this.f11063c;
        }
        return aVar.b(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void e(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f11069i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f11063c;
        int i10 = 0;
        if (gVar != null) {
            gVar.r();
            ArrayList arrayListE = this.f11063c.E();
            int size = arrayListE.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = (i) arrayListE.get(i12);
                if (q(i11, iVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View viewN = n(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        i(viewN, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(Context context, g gVar) {
        this.f11062b = context;
        this.f11065e = LayoutInflater.from(context);
        this.f11063c = gVar;
    }

    protected void i(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f11069i).addView(view, i10);
    }

    public abstract void j(i iVar, n.a aVar);

    public n.a k(ViewGroup viewGroup) {
        return (n.a) this.f11064d.inflate(this.f11068h, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a m() {
        return this.f11066f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(i iVar, View view, ViewGroup viewGroup) {
        n.a aVarK = view instanceof n.a ? (n.a) view : k(viewGroup);
        j(iVar, aVarK);
        return (View) aVarK;
    }

    public n o(ViewGroup viewGroup) {
        if (this.f11069i == null) {
            n nVar = (n) this.f11064d.inflate(this.f11067g, viewGroup, false);
            this.f11069i = nVar;
            nVar.a(this.f11063c);
            e(true);
        }
        return this.f11069i;
    }

    public void p(int i10) {
        this.f11070j = i10;
    }

    public abstract boolean q(int i10, i iVar);
}
