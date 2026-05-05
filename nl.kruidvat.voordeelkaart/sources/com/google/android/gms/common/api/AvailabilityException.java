package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class AvailabilityException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.a f15045a;

    public AvailabilityException(@NonNull f2.a aVar) {
        this.f15045a = aVar;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        f2.a aVar = this.f15045a;
        boolean z11 = true;
        for (jq.b bVar : aVar.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) q.l((ConnectionResult) aVar.get(bVar));
            z11 &= !connectionResult.A();
            String strB = bVar.b();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strB).length() + 2 + strValueOf.length());
            sb2.append(strB);
            sb2.append(": ");
            sb2.append(strValueOf);
            arrayList.add(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        if (z11) {
            sb3.append("None of the queried APIs are available. ");
        } else {
            sb3.append("Some of the queried APIs are unavailable. ");
        }
        sb3.append(TextUtils.join("; ", arrayList));
        return sb3.toString();
    }
}
