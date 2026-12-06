package p202ob;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static String a(p163lb.f fVar, p163lb.f fVar2) {
        StringBuilder sb2 = new StringBuilder("Found duplicate metric definition: ");
        sb2.append(fVar.d());
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        if (fVar2.d().equals(fVar2.e().d())) {
            sb2.append(fVar2.e().e().c());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } else {
            sb2.append("\tVIEW defined\n");
            sb2.append(fVar2.g().c());
            sb2.append("\tFROM instrument ");
            sb2.append(fVar2.e().d());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append(fVar2.e().e().c());
        }
        sb2.append("Causes\n");
        if (!fVar.d().equals(fVar2.d())) {
            sb2.append("- Name [");
            sb2.append(fVar2.d());
            sb2.append("] does not match [");
            sb2.append(fVar.d());
            sb2.append("]\n");
        }
        if (!fVar.c().equals(fVar2.c())) {
            sb2.append("- Description [");
            sb2.append(fVar2.c());
            sb2.append("] does not match [");
            sb2.append(fVar.c());
            sb2.append("]\n");
        }
        if (!fVar.b().equals(fVar2.b())) {
            sb2.append("- Aggregation [");
            sb2.append(fVar2.b());
            sb2.append("] does not match [");
            sb2.append(fVar.b());
            sb2.append("]\n");
        }
        if (!fVar.e().d().equals(fVar2.e().d())) {
            sb2.append("- InstrumentName [");
            sb2.append(fVar2.e().d());
            sb2.append("] does not match [");
            sb2.append(fVar.e().d());
            sb2.append("]\n");
        }
        if (!fVar.e().c().equals(fVar2.e().c())) {
            sb2.append("- InstrumentDescription [");
            sb2.append(fVar2.e().c());
            sb2.append("] does not match [");
            sb2.append(fVar.e().c());
            sb2.append("]\n");
        }
        if (!fVar.e().g().equals(fVar2.e().g())) {
            sb2.append("- InstrumentUnit [");
            sb2.append(fVar2.e().g());
            sb2.append("] does not match [");
            sb2.append(fVar.e().g());
            sb2.append("]\n");
        }
        if (!fVar.e().f().equals(fVar2.e().f())) {
            sb2.append("- InstrumentType [");
            sb2.append(fVar2.e().f());
            sb2.append("] does not match [");
            sb2.append(fVar.e().f());
            sb2.append("]\n");
        }
        if (!fVar.e().h().equals(fVar2.e().h())) {
            sb2.append("- InstrumentValueType [");
            sb2.append(fVar2.e().h());
            sb2.append("] does not match [");
            sb2.append(fVar.e().h());
            sb2.append("]\n");
        }
        if (fVar.d().equals(fVar.e().d())) {
            sb2.append("Original instrument registered with same name but is incompatible.\n");
            sb2.append(fVar.e().e().c());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } else {
            sb2.append("Conflicting view registered.\n");
            sb2.append(fVar.g().c());
            sb2.append("FROM instrument ");
            sb2.append(fVar.e().d());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append(fVar.e().e().c());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return sb2.toString();
    }
}
