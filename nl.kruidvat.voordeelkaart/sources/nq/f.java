package nq;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f55005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nq.a f55006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f55007c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f55008a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private nq.a f55009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f55010c;

        @NonNull
        public a a(@NonNull iq.b bVar) {
            this.f55008a.add(bVar);
            return this;
        }

        @NonNull
        public f b() {
            return new f(this.f55008a, this.f55009b, this.f55010c, true, null);
        }
    }

    /* synthetic */ f(List list, nq.a aVar, Executor executor, boolean z11, byte[] bArr) {
        q.m(list, "APIs must not be null.");
        q.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            q.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f55005a = list;
        this.f55006b = aVar;
        this.f55007c = executor;
    }

    @NonNull
    public static a d() {
        return new a();
    }

    @NonNull
    public List<iq.b> a() {
        return this.f55005a;
    }

    public nq.a b() {
        return this.f55006b;
    }

    public Executor c() {
        return this.f55007c;
    }
}
