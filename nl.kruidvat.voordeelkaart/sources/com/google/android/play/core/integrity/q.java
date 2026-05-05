package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements r {
    q() {
    }

    @Override // com.google.android.play.core.integrity.r
    public final ApiException a(Bundle bundle) {
        int i11 = bundle.getInt("error");
        if (i11 == 0) {
            return null;
        }
        return new IntegrityServiceException(i11, null);
    }
}
