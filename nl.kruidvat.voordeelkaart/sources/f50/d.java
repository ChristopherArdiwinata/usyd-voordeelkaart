package f50;

import kotlin.jvm.internal.s;
import p40.b;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: JavaForKotlinOverridePropertyDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {
    private final f1 X;
    private final f1 Y;
    private final y0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p40.e ownerDescriptor, f1 getterMethod, f1 f1Var, y0 overriddenProperty) {
        super(ownerDescriptor, q40.h.f62446x0.b(), getterMethod.q(), getterMethod.getVisibility(), f1Var != null, overriddenProperty.getName(), getterMethod.g(), null, b.a.DECLARATION, false, null);
        s.i(ownerDescriptor, "ownerDescriptor");
        s.i(getterMethod, "getterMethod");
        s.i(overriddenProperty, "overriddenProperty");
        this.X = getterMethod;
        this.Y = f1Var;
        this.Z = overriddenProperty;
    }
}
