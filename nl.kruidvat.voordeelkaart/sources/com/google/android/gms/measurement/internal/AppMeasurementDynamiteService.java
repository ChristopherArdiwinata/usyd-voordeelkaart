package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    w6 f15863a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f15864f = new f2.a();

    private final void A(com.google.android.gms.internal.measurement.w1 w1Var, String str) {
        zzb();
        this.f15863a.C().a0(w1Var, str);
    }

    @EnsuresNonNull({"scion"})
    private final void zzb() {
        if (this.f15863a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void beginAdUnitExposure(@NonNull String str, long j11) throws RemoteException {
        zzb();
        this.f15863a.M().i(str, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        zzb();
        this.f15863a.B().O(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void clearMeasurementEnabled(long j11) throws RemoteException {
        zzb();
        this.f15863a.B().n0(null);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void endAdUnitExposure(@NonNull String str, long j11) throws RemoteException {
        zzb();
        this.f15863a.M().j(str, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void generateEventId(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        long jP0 = this.f15863a.C().p0();
        zzb();
        this.f15863a.C().b0(w1Var, jP0);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getAppInstanceId(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        this.f15863a.b().t(new t6(this, w1Var));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        A(w1Var, this.f15863a.B().D());
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        this.f15863a.b().t(new ja(this, w1Var, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        A(w1Var, this.f15863a.B().R());
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        A(w1Var, this.f15863a.B().Q());
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getGmpAppId(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        A(w1Var, this.f15863a.B().S());
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        this.f15863a.B().L(str);
        zzb();
        this.f15863a.C().c0(w1Var, 25);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getSessionId(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        w9 w9VarB = this.f15863a.B();
        w9VarB.f16952a.b().t(new z8(w9VarB, w1Var));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getTestFlag(com.google.android.gms.internal.measurement.w1 w1Var, int i11) throws RemoteException {
        zzb();
        if (i11 == 0) {
            this.f15863a.C().a0(w1Var, this.f15863a.B().j0());
            return;
        }
        if (i11 == 1) {
            this.f15863a.C().b0(w1Var, this.f15863a.B().k0().longValue());
            return;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                this.f15863a.C().c0(w1Var, this.f15863a.B().l0().intValue());
                return;
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f15863a.C().e0(w1Var, this.f15863a.B().i0().booleanValue());
                return;
            }
        }
        yd ydVarC = this.f15863a.C();
        double dDoubleValue = this.f15863a.B().m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            ydVarC.f16952a.a().r().b("Error returning double value to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void getUserProperties(String str, String str2, boolean z11, com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        this.f15863a.b().t(new n8(this, w1Var, str, str2, z11));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void initForTests(@NonNull Map map) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void initialize(sq.b bVar, com.google.android.gms.internal.measurement.f2 f2Var, long j11) throws RemoteException {
        w6 w6Var = this.f15863a;
        if (w6Var == null) {
            this.f15863a = w6.O((Context) kq.q.l((Context) sq.d.C(bVar)), f2Var, Long.valueOf(j11));
        } else {
            w6Var.a().r().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.w1 w1Var) throws RemoteException {
        zzb();
        this.f15863a.b().t(new jb(this, w1Var));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z11, boolean z12, long j11) throws RemoteException {
        zzb();
        this.f15863a.B().q(str, str2, bundle, z11, z12, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.w1 w1Var, long j11) throws RemoteException {
        zzb();
        kq.q.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f15863a.b().t(new u7(this, w1Var, new g0(str2, new e0(bundle), "app", j11), str));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void logHealthData(int i11, @NonNull String str, @NonNull sq.b bVar, @NonNull sq.b bVar2, @NonNull sq.b bVar3) throws RemoteException {
        zzb();
        this.f15863a.a().y(i11, true, false, str, bVar == null ? null : sq.d.C(bVar), bVar2 == null ? null : sq.d.C(bVar2), bVar3 != null ? sq.d.C(bVar3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityCreated(@NonNull sq.b bVar, @NonNull Bundle bundle, long j11) throws RemoteException {
        zzb();
        onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), bundle, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, Bundle bundle, long j11) {
        zzb();
        k9 k9Var = this.f15863a.B().f16821c;
        if (k9Var != null) {
            this.f15863a.B().h0();
            k9Var.e(h2Var, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityDestroyed(@NonNull sq.b bVar, long j11) throws RemoteException {
        zzb();
        onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, long j11) throws RemoteException {
        zzb();
        k9 k9Var = this.f15863a.B().f16821c;
        if (k9Var != null) {
            this.f15863a.B().h0();
            k9Var.b(h2Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityPaused(@NonNull sq.b bVar, long j11) throws RemoteException {
        zzb();
        onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, long j11) throws RemoteException {
        zzb();
        k9 k9Var = this.f15863a.B().f16821c;
        if (k9Var != null) {
            this.f15863a.B().h0();
            k9Var.a(h2Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityResumed(@NonNull sq.b bVar, long j11) throws RemoteException {
        zzb();
        onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, long j11) throws RemoteException {
        zzb();
        k9 k9Var = this.f15863a.B().f16821c;
        if (k9Var != null) {
            this.f15863a.B().h0();
            k9Var.d(h2Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivitySaveInstanceState(sq.b bVar, com.google.android.gms.internal.measurement.w1 w1Var, long j11) throws RemoteException {
        zzb();
        onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), w1Var, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, com.google.android.gms.internal.measurement.w1 w1Var, long j11) throws RemoteException {
        zzb();
        k9 k9Var = this.f15863a.B().f16821c;
        Bundle bundle = new Bundle();
        if (k9Var != null) {
            this.f15863a.B().h0();
            k9Var.c(h2Var, bundle);
        }
        try {
            w1Var.B(bundle);
        } catch (RemoteException e11) {
            this.f15863a.a().r().b("Error returning bundle value to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityStarted(@NonNull sq.b bVar, long j11) throws RemoteException {
        zzb();
        onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, long j11) throws RemoteException {
        zzb();
        if (this.f15863a.B().f16821c != null) {
            this.f15863a.B().h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityStopped(@NonNull sq.b bVar, long j11) throws RemoteException {
        zzb();
        onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, long j11) throws RemoteException {
        zzb();
        if (this.f15863a.B().f16821c != null) {
            this.f15863a.B().h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.w1 w1Var, long j11) throws RemoteException {
        zzb();
        w1Var.B(null);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.c2 c2Var) throws RemoteException {
        mr.w zdVar;
        zzb();
        Map map = this.f15864f;
        synchronized (map) {
            try {
                zdVar = (mr.w) map.get(Integer.valueOf(c2Var.h()));
                if (zdVar == null) {
                    zdVar = new zd(this, c2Var);
                    map.put(Integer.valueOf(c2Var.h()), zdVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15863a.B().J(zdVar);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void resetAnalyticsData(long j11) throws RemoteException {
        zzb();
        this.f15863a.B().G(j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void retrieveAndUploadBatches(final com.google.android.gms.internal.measurement.z1 z1Var) {
        zzb();
        this.f15863a.B().r0(new Runnable() { // from class: com.google.android.gms.measurement.internal.jc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    z1Var.f();
                } catch (RemoteException e11) {
                    ((w6) kq.q.l(this.f16320a.f15863a)).a().r().b("Failed to call IDynamiteUploadBatchesCallback", e11);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j11) throws RemoteException {
        zzb();
        if (bundle == null) {
            this.f15863a.a().o().a("Conditional user property must not be null");
        } else {
            this.f15863a.B().N(bundle, j11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setConsentThirdParty(@NonNull Bundle bundle, long j11) throws RemoteException {
        zzb();
        this.f15863a.B().o0(bundle, -20, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setCurrentScreen(@NonNull sq.b bVar, @NonNull String str, @NonNull String str2, long j11) throws RemoteException {
        zzb();
        setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.h2.f((Activity) kq.q.l((Activity) sq.d.C(bVar))), str, str2, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.h2 h2Var, String str, String str2, long j11) throws RemoteException {
        zzb();
        this.f15863a.I().t(h2Var, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setDataCollectionEnabled(boolean z11) throws RemoteException {
        zzb();
        w9 w9VarB = this.f15863a.B();
        w9VarB.j();
        w9VarB.f16952a.b().t(new l8(w9VarB, z11));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        zzb();
        final w9 w9VarB = this.f15863a.B();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        w9VarB.f16952a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.s9
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                w9VarB.U(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setEventInterceptor(com.google.android.gms.internal.measurement.c2 c2Var) throws RemoteException {
        zzb();
        id idVar = new id(this, c2Var);
        if (this.f15863a.b().p()) {
            this.f15863a.B().I(idVar);
        } else {
            this.f15863a.b().t(new m9(this, idVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.e2 e2Var) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setMeasurementEnabled(boolean z11, long j11) throws RemoteException {
        zzb();
        this.f15863a.B().n0(Boolean.valueOf(z11));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setMinimumSessionDuration(long j11) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setSessionTimeoutDuration(long j11) throws RemoteException {
        zzb();
        w9 w9VarB = this.f15863a.B();
        w9VarB.f16952a.b().t(new o8(w9VarB, j11));
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        zzb();
        w9 w9VarB = this.f15863a.B();
        Uri data = intent.getData();
        if (data == null) {
            w9VarB.f16952a.a().u().a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            w6 w6Var = w9VarB.f16952a;
            w6Var.a().u().a("[sgtm] Preview Mode was not enabled.");
            w6Var.w().Q(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            w6 w6Var2 = w9VarB.f16952a;
            w6Var2.a().u().b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            w6Var2.w().Q(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setUserId(@NonNull final String str, long j11) throws RemoteException {
        zzb();
        final w9 w9VarB = this.f15863a.B();
        if (str != null && TextUtils.isEmpty(str)) {
            w9VarB.f16952a.a().r().a("User ID must be non-empty or null");
        } else {
            w9VarB.f16952a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t9
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    w6 w6Var = w9VarB.f16952a;
                    if (w6Var.L().x(str)) {
                        w6Var.L().p();
                    }
                }
            });
            w9VarB.z(null, "_id", str, true, j11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull sq.b bVar, boolean z11, long j11) throws RemoteException {
        zzb();
        this.f15863a.B().z(str, str2, sq.d.C(bVar), z11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.c2 c2Var) throws RemoteException {
        mr.w zdVar;
        zzb();
        Map map = this.f15864f;
        synchronized (map) {
            zdVar = (mr.w) map.remove(Integer.valueOf(c2Var.h()));
        }
        if (zdVar == null) {
            zdVar = new zd(this, c2Var);
        }
        this.f15863a.B().K(zdVar);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public void setConsent(@NonNull Bundle bundle, long j11) throws RemoteException {
    }
}
