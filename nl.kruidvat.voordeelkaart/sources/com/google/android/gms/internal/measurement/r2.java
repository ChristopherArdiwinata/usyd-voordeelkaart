package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Context f15621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Bundle f15622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ u3 f15623g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r2(u3 u3Var, Context context, Bundle bundle) {
        super(u3Var, true);
        this.f15621e = context;
        this.f15622f = bundle;
        Objects.requireNonNull(u3Var);
        this.f15623g = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    public final void a() {
        try {
            Context context = this.f15621e;
            kq.q.l(context);
            String strA = mr.o.a(context);
            kq.q.l(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strA)) {
                strA = mr.o.a(context);
            }
            Boolean boolC = mr.o.c("google_analytics_force_disable_updates", resources, strA);
            u3 u3Var = this.f15623g;
            u3Var.l(u3Var.r(context, boolC == null || !boolC.booleanValue()));
            if (u3Var.k() == null) {
                Log.w(u3Var.i(), "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
            ((t1) kq.q.l(u3Var.k())).initialize(sq.d.t3(context), new f2(133005L, Math.max(iA, r0), Boolean.TRUE.equals(boolC) || DynamiteModule.c(context, ModuleDescriptor.MODULE_ID) < iA, this.f15622f, mr.o.a(context)), this.f15446a);
        } catch (Exception e11) {
            this.f15623g.h(e11, true, false);
        }
    }
}
