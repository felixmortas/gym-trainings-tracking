package W;

import Jb.n;
import T.f;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.k;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f8860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f8861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f8862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f8863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f8864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f8865f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: W.a$a, reason: collision with other inner class name */
    public static final class C0179a extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8866a;

        C0179a(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Ab.d dVar) {
            return ((C0179a) create(obj, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new C0179a(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f8866a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f8867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8868b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f8867a = context;
            this.f8868b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f8867a.getSharedPreferences(this.f8868b, 0);
            q.f(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8869a = new c();

        private c() {
        }

        public static final boolean a(Context context, String name) {
            q.g(context, "context");
            q.g(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8871b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8873d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8871b = obj;
            this.f8873d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, this);
        }
    }

    private a(Function0 function0, Set set, Function2 function2, n nVar, Context context, String str) {
        this.f8860a = function2;
        this.f8861b = nVar;
        this.f8862c = context;
        this.f8863d = str;
        this.f8864e = k.a(function0);
        this.f8865f = set == W.b.a() ? null : AbstractC2399p.I0(set);
    }

    private final void d(Context context, String str) {
        c.a(context, str);
    }

    private final SharedPreferences e() {
        return (SharedPreferences) this.f8864e.getValue();
    }

    @Override // T.f
    public Object a(Object obj, Ab.d dVar) {
        return this.f8861b.invoke(new W.c(e(), this.f8865f), obj, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // T.f
    public Object b(Object obj, Ab.d dVar) {
        d dVar2;
        a aVar;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f8873d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f8873d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object objInvoke = dVar2.f8871b;
        Object objE = Bb.b.e();
        int i11 = dVar2.f8873d;
        boolean z10 = true;
        if (i11 == 0) {
            s.b(objInvoke);
            Function2 function2 = this.f8860a;
            dVar2.f8870a = this;
            dVar2.f8873d = 1;
            objInvoke = function2.invoke(obj, dVar2);
            if (objInvoke == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) dVar2.f8870a;
            s.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        Set set = aVar.f8865f;
        if (set == null) {
            Map<String, ?> all = aVar.e().getAll();
            q.f(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            SharedPreferences sharedPreferencesE = aVar.e();
            if (set == null || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesE.contains((String) it.next())) {
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
        }
        return kotlin.coroutines.jvm.internal.b.a(z10);
    }

    @Override // T.f
    public Object c(Ab.d dVar) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = e().edit();
        Set set = this.f8865f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (e().getAll().isEmpty() && (context = this.f8862c) != null && (str = this.f8863d) != null) {
            d(context, str);
        }
        Set set2 = this.f8865f;
        if (set2 != null) {
            set2.clear();
        }
        return H.f36859a;
    }

    public /* synthetic */ a(Context context, String str, Set set, Function2 function2, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? W.b.a() : set, (i10 & 8) != 0 ? new C0179a(null) : function2, nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, String sharedPreferencesName, Set keysToMigrate, Function2 shouldRunMigration, n migrate) {
        this(new b(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        q.g(context, "context");
        q.g(sharedPreferencesName, "sharedPreferencesName");
        q.g(keysToMigrate, "keysToMigrate");
        q.g(shouldRunMigration, "shouldRunMigration");
        q.g(migrate, "migrate");
    }
}
