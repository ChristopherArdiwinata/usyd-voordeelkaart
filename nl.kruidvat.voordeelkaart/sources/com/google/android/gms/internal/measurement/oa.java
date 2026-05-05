package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class oa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile oa f15578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final oa f15579c = new oa(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15580a;

    oa() {
        this.f15580a = new HashMap();
    }

    public static oa a() {
        oa oaVar = f15578b;
        if (oaVar != null) {
            return oaVar;
        }
        synchronized (oa.class) {
            try {
                oa oaVar2 = f15578b;
                if (oaVar2 != null) {
                    return oaVar2;
                }
                int i11 = rc.f15629d;
                oa oaVarB = wa.b(oa.class);
                f15578b = oaVarB;
                return oaVarB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final cb b(jc jcVar, int i11) {
        return (cb) this.f15580a.get(new na(jcVar, i11));
    }

    oa(boolean z11) {
        this.f15580a = Collections.EMPTY_MAP;
    }
}
