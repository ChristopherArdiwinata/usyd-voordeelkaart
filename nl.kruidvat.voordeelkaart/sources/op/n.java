package op;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: BatchedLogRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    @NonNull
    public static n a(@NonNull List<u> list) {
        return new d(list);
    }

    @NonNull
    public static gv.a b() {
        return new iv.d().j(b.f58351a).k(true).i();
    }

    @NonNull
    public abstract List<u> c();
}
