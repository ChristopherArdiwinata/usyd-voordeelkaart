package kq;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    @NonNull
    public static ApiException a(@NonNull Status status) {
        return status.y() ? new ResolvableApiException(status) : new ApiException(status);
    }
}
