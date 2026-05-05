package z40;

import kotlin.jvm.internal.s;
import q50.b;

/* JADX INFO: compiled from: FlagImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f91937c;

    public d(int i11, int i12, int i13) {
        this.f91935a = i11;
        this.f91936b = i12;
        this.f91937c = i13;
    }

    public final int a() {
        return this.f91936b;
    }

    public final int b() {
        return this.f91935a;
    }

    public final int c() {
        return this.f91937c;
    }

    public final boolean d(int i11) {
        return ((i11 >>> this.f91935a) & ((1 << this.f91936b) - 1)) == this.f91937c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(b.d<?> field, int i11) {
        this(field.f62499a, field.f62500b, i11);
        s.i(field, "field");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(b.C0970b field) {
        this(field, 1);
        s.i(field, "field");
    }
}
