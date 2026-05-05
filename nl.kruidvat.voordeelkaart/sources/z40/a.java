package z40;

import g40.j;
import g40.l;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FlagDelegatesImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a<Node> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<Node, Integer> f91920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f91921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f91922c;

    public a(j<Node, Integer> flags, d flag) {
        s.i(flags, "flags");
        s.i(flag, "flag");
        this.f91920a = flags;
        this.f91921b = flag;
        if (flag.a() == 1 && flag.c() == 1) {
            this.f91922c = 1 << flag.b();
            return;
        }
        throw new IllegalArgumentException(("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but " + flag + " was passed").toString());
    }

    public final boolean a(Node node, l<?> property) {
        s.i(property, "property");
        return this.f91921b.d(this.f91920a.get(node).intValue());
    }

    public final void b(Node node, l<?> property, boolean z11) {
        s.i(property, "property");
        int iIntValue = this.f91920a.get(node).intValue();
        this.f91920a.i(node, Integer.valueOf(z11 ? iIntValue | this.f91922c : iIntValue & (~this.f91922c)));
    }
}
