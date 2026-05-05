package jq;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class k {
    @NonNull
    public static <L> j<L> a(@NonNull L l11, @NonNull Looper looper, @NonNull String str) {
        kq.q.m(l11, "Listener must not be null");
        kq.q.m(looper, "Looper must not be null");
        kq.q.m(str, "Listener type must not be null");
        return new j<>(looper, l11, str);
    }

    @NonNull
    public static <L> j<L> b(@NonNull L l11, @NonNull Executor executor, @NonNull String str) {
        kq.q.m(l11, "Listener must not be null");
        kq.q.m(executor, "Executor must not be null");
        kq.q.m(str, "Listener type must not be null");
        return new j<>(executor, l11, str);
    }

    @NonNull
    public static <L> j.a<L> c(@NonNull L l11, @NonNull String str) {
        kq.q.m(l11, "Listener must not be null");
        kq.q.m(str, "Listener type must not be null");
        kq.q.g(str, "Listener type must not be empty");
        return new j.a<>(l11, str);
    }
}
