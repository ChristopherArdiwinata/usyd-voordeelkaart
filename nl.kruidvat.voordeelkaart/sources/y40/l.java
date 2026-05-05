package y40;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Contracts.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f89842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f89843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<m> f89844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f89845d;

    public l(o type, n nVar) {
        kotlin.jvm.internal.s.i(type, "type");
        this.f89842a = type;
        this.f89843b = nVar;
        this.f89844c = new ArrayList(1);
    }

    public final List<m> a() {
        return this.f89844c;
    }

    public final void b(m mVar) {
        this.f89845d = mVar;
    }
}
