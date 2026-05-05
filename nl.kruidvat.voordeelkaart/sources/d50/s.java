package d50;

import p40.y0;
import w50.j;

/* JADX INFO: compiled from: FieldOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements w50.j {
    @Override // w50.j
    public j.a a() {
        return j.a.BOTH;
    }

    @Override // w50.j
    public j.b b(p40.a superDescriptor, p40.a subDescriptor, p40.e eVar) {
        kotlin.jvm.internal.s.i(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.s.i(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof y0) || !(superDescriptor instanceof y0)) {
            return j.b.UNKNOWN;
        }
        y0 y0Var = (y0) subDescriptor;
        y0 y0Var2 = (y0) superDescriptor;
        return !kotlin.jvm.internal.s.e(y0Var.getName(), y0Var2.getName()) ? j.b.UNKNOWN : (h50.d.a(y0Var) && h50.d.a(y0Var2)) ? j.b.OVERRIDABLE : (h50.d.a(y0Var) || h50.d.a(y0Var2)) ? j.b.INCOMPATIBLE : j.b.UNKNOWN;
    }
}
