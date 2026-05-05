package com.google.android.gms.measurement.internal;

import com.adyen.checkout.components.core.Address;
import com.google.android.gms.internal.measurement.se;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.g4 f16054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ e f16055h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(e eVar, String str, int i11, com.google.android.gms.internal.measurement.g4 g4Var) {
        super(str, i11);
        Objects.requireNonNull(eVar);
        this.f16055h = eVar;
        this.f16054g = g4Var;
    }

    @Override // com.google.android.gms.measurement.internal.c
    final int a() {
        return this.f16054g.F();
    }

    @Override // com.google.android.gms.measurement.internal.c
    final boolean b() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.c
    final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean k(Long l11, Long l12, com.google.android.gms.internal.measurement.q7 q7Var, boolean z11) {
        se.a();
        w6 w6Var = this.f16055h.f16952a;
        boolean zH = w6Var.w().H(this.f15954a, c5.E0);
        com.google.android.gms.internal.measurement.g4 g4Var = this.f16054g;
        boolean zI = g4Var.I();
        boolean zJ = g4Var.J();
        boolean zL = g4Var.L();
        Object[] objArr = zI || zJ || zL;
        Boolean boolE = null;
        boolE = null;
        boolE = null;
        boolE = null;
        boolE = null;
        if (z11 && objArr != true) {
            w6Var.a().w().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f15955b), g4Var.E() ? Integer.valueOf(g4Var.F()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.a4 a4VarH = g4Var.H();
        boolean zJ2 = a4VarH.J();
        if (q7Var.J()) {
            if (a4VarH.G()) {
                boolE = c.e(c.g(q7Var.K(), a4VarH.H()), zJ2);
            } else {
                w6Var.a().r().b("No number filter for long property. property", w6Var.D().c(q7Var.G()));
            }
        } else if (q7Var.N()) {
            if (a4VarH.G()) {
                boolE = c.e(c.h(q7Var.O(), a4VarH.H()), zJ2);
            } else {
                w6Var.a().r().b("No number filter for double property. property", w6Var.D().c(q7Var.G()));
            }
        } else if (!q7Var.H()) {
            w6Var.a().r().b("User property has no value, property", w6Var.D().c(q7Var.G()));
        } else if (a4VarH.E()) {
            boolE = c.e(c.f(q7Var.I(), a4VarH.F(), w6Var.a()), zJ2);
        } else if (!a4VarH.G()) {
            w6Var.a().r().b("No string or number filter defined. property", w6Var.D().c(q7Var.G()));
        } else if (td.O(q7Var.I())) {
            boolE = c.e(c.i(q7Var.I(), a4VarH.H()), zJ2);
        } else {
            w6Var.a().r().c("Invalid user property value for Numeric number filter. property, value", w6Var.D().c(q7Var.G()), q7Var.I());
        }
        w6Var.a().w().b("Property filter result", boolE == null ? Address.ADDRESS_NULL_PLACEHOLDER : boolE);
        if (boolE == null) {
            return false;
        }
        this.f15956c = Boolean.TRUE;
        if (zL && !boolE.booleanValue()) {
            return true;
        }
        if (!z11 || g4Var.I()) {
            this.f15957d = boolE;
        }
        if (boolE.booleanValue() && objArr != false && q7Var.E()) {
            long jF = q7Var.F();
            if (l11 != null) {
                jF = l11.longValue();
            }
            if (zH && g4Var.I() && !g4Var.J() && l12 != null) {
                jF = l12.longValue();
            }
            if (g4Var.J()) {
                this.f15959f = Long.valueOf(jF);
            } else {
                this.f15958e = Long.valueOf(jF);
            }
        }
        return true;
    }
}
