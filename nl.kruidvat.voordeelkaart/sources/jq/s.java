package jq;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class s {
    public static <ResultT> void a(@NonNull Status status, ResultT resultt, @NonNull sr.k<ResultT> kVar) {
        if (status.A()) {
            kVar.c(resultt);
        } else {
            kVar.b(kq.b.a(status));
        }
    }

    public static void b(@NonNull Status status, @NonNull sr.k<Void> kVar) {
        a(status, null, kVar);
    }

    public static <ResultT> boolean c(@NonNull Status status, ResultT resultt, @NonNull sr.k<ResultT> kVar) {
        return status.A() ? kVar.e(resultt) : kVar.d(kq.b.a(status));
    }
}
