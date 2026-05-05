package y50;

import k60.e1;
import k60.t0;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends g<l30.s<? extends t50.b, ? extends t50.f>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t50.b f90024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t50.f f90025c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t50.b enumClassId, t50.f enumEntryName) {
        super(l30.z.a(enumClassId, enumEntryName));
        kotlin.jvm.internal.s.i(enumClassId, "enumClassId");
        kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
        this.f90024b = enumClassId;
        this.f90025c = enumEntryName;
    }

    @Override // y50.g
    public t0 a(h0 module) {
        e1 e1VarO;
        kotlin.jvm.internal.s.i(module, "module");
        p40.e eVarB = p40.y.b(module, this.f90024b);
        if (eVarB != null) {
            if (!w50.i.A(eVarB)) {
                eVarB = null;
            }
            if (eVarB != null && (e1VarO = eVarB.o()) != null) {
                return e1VarO;
            }
        }
        m60.k kVar = m60.k.ERROR_ENUM_TYPE;
        String string = this.f90024b.toString();
        String string2 = this.f90025c.toString();
        kotlin.jvm.internal.s.h(string2, "toString(...)");
        return m60.l.d(kVar, string, string2);
    }

    public final t50.f c() {
        return this.f90025c;
    }

    @Override // y50.g
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f90024b.h());
        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
        sb2.append(this.f90025c);
        return sb2.toString();
    }
}
