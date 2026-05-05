package y40;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f89891b;

    public t(int i11) {
        this.f89890a = i11;
        this.f89891b = new ArrayList(0);
    }

    public final List<d> a() {
        return this.f89891b;
    }

    public final int b() {
        return this.f89890a;
    }

    public final void c(int i11) {
        this.f89890a = i11;
    }

    public t() {
        this(0);
    }
}
