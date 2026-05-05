package kotlin;

import com.adyen.threeds2.R;
import kotlin.C2201e1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import u4.e;
import u4.g;
import u4.h;

/* JADX INFO: renamed from: h2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u001cR\u0014\u0010,\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010+¨\u0006-"}, d2 = {"Lh2/a;", "Lh2/m0;", "Lh2/q1;", "targetData", "Lh2/r;", "targetBoundsProvider", "Lu4/g;", "currentBounds", "<init>", "(Lh2/q1;Lh2/r;Lu4/g;)V", "previousTargetBoundsProvider", "Lh2/e1$a;", "g", "(Lh2/r;)Lh2/e1$a;", "Lh2/u0;", "sharedElement", "Lu4/k;", "lookaheadSize", "Lu4/e;", "topLeft", "structuralOffset", "a", "(Lh2/u0;Lh2/r;JJJ)Lh2/e1$a;", "h", "()Lh2/e1$a;", "bounds", "Ll30/j0;", "i", "(Lu4/g;)V", "Lh2/q1;", "e", "()Lh2/q1;", "<set-?>", "b", "Lz3/i2;", "j", "()Lh2/r;", "l", "(Lh2/r;)V", "c", "()Lu4/g;", "k", "", "()Z", "activeMatchFound", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2187a extends AbstractC2224m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2237q1 targetData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 targetBoundsProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentBounds;

    public C2187a(C2237q1 c2237q1, InterfaceC2238r interfaceC2238r, g gVar) {
        this.targetData = c2237q1;
        this.targetBoundsProvider = C3886n5.e(interfaceC2238r, null, 2, null);
        this.currentBounds = C3886n5.e(gVar, null, 2, null);
    }

    private void k(g gVar) {
        this.currentBounds.setValue(gVar);
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a a(C2247u0 sharedElement, InterfaceC2238r targetBoundsProvider, long lookaheadSize, long topLeft, long structuralOffset) {
        C2204f1.f(getTargetData(), lookaheadSize, topLeft, structuralOffset, !s.e(j(), targetBoundsProvider));
        l(targetBoundsProvider);
        return this;
    }

    @Override // kotlin.C2201e1.a
    public boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.C2201e1.a
    public g c() {
        return (g) this.currentBounds.getValue();
    }

    @Override // kotlin.C2201e1.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public C2237q1 getTargetData() {
        return this.targetData;
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a h() {
        g gVarP2 = j().p2(h.c(e.q(getTargetData().a(), getTargetData().d()), getTargetData().c()));
        if (gVarP2 == null) {
            return C2227n0.f33925a;
        }
        C2237q1 c2237q1 = new C2237q1(gVarP2.j(), getTargetData().b(), e.p(gVarP2.l(), getTargetData().a()), null);
        c2237q1.e(getTargetData().a());
        return new C2193c(c2237q1, c());
    }

    @Override // kotlin.C2201e1.a
    public void i(g bounds) {
        k(bounds);
    }

    public final InterfaceC2238r j() {
        return (InterfaceC2238r) this.targetBoundsProvider.getValue();
    }

    public final void l(InterfaceC2238r interfaceC2238r) {
        this.targetBoundsProvider.setValue(interfaceC2238r);
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a g(InterfaceC2238r previousTargetBoundsProvider) {
        return this;
    }
}
