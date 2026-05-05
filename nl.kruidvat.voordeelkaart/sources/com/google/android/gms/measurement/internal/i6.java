package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ag;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i6 implements ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o6 f16278a;

    i6(o6 o6Var) {
        Objects.requireNonNull(o6Var);
        this.f16278a = o6Var;
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final void a(int i11, String str, List list, boolean z11, boolean z12) {
        int i12 = i11 - 1;
        n5 n5VarU = i12 != 0 ? i12 != 1 ? i12 != 3 ? i12 != 4 ? this.f16278a.f16952a.a().u() : z11 ? this.f16278a.f16952a.a().s() : !z12 ? this.f16278a.f16952a.a().t() : this.f16278a.f16952a.a().r() : this.f16278a.f16952a.a().w() : z11 ? this.f16278a.f16952a.a().p() : !z12 ? this.f16278a.f16952a.a().q() : this.f16278a.f16952a.a().o() : this.f16278a.f16952a.a().v();
        int size = list.size();
        if (size == 1) {
            n5VarU.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            n5VarU.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            n5VarU.a(str);
        } else {
            n5VarU.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
