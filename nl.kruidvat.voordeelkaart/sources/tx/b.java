package tx;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import kq.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f74224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f74225c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f74226a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f74227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f74228c;

        @NonNull
        public b a() {
            return new b(this.f74226a, this.f74227b, this.f74228c, null, null);
        }
    }

    /* synthetic */ b(int i11, boolean z11, Executor executor, d dVar, e eVar) {
        this.f74223a = i11;
        this.f74224b = z11;
        this.f74225c = executor;
    }

    public final int a() {
        return this.f74223a;
    }

    public final d b() {
        return null;
    }

    public final Executor c() {
        return this.f74225c;
    }

    public final boolean d() {
        return this.f74224b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f74223a == bVar.f74223a && this.f74224b == bVar.f74224b && p.a(this.f74225c, bVar.f74225c) && p.a(null, null);
    }

    public int hashCode() {
        return p.b(Integer.valueOf(this.f74223a), Boolean.valueOf(this.f74224b), this.f74225c, null);
    }
}
