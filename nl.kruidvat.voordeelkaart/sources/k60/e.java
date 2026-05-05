package k60;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends e1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f43165e = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l60.r f43166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d60.k f43168d;

    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // k60.t0
    public List<d2> K0() {
        return kotlin.collections.u.n();
    }

    @Override // k60.t0
    public t1 L0() {
        return t1.f43260b.k();
    }

    @Override // k60.t0
    public boolean N0() {
        return this.f43167c;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public e1 Q0(boolean z11) {
        return z11 == N0() ? this : W0(z11);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return this;
    }

    public final l60.r V0() {
        return this.f43166b;
    }

    public abstract e W0(boolean z11);

    @Override // k60.o2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e R0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // k60.t0
    public d60.k m() {
        return this.f43168d;
    }
}
