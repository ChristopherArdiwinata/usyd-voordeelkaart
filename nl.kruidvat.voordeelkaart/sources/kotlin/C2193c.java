package kotlin;

import com.adyen.threeds2.R;
import kotlin.C2201e1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import u4.g;

/* JADX INFO: renamed from: h2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, d2 = {"Lh2/c;", "Lh2/m0;", "Lh2/q1;", "targetData", "Lu4/g;", "currentBounds", "<init>", "(Lh2/q1;Lu4/g;)V", "Lh2/r;", "previousTargetBoundsProvider", "Lh2/e1$a;", "g", "(Lh2/r;)Lh2/e1$a;", "bounds", "Ll30/j0;", "i", "(Lu4/g;)V", "h", "()Lh2/e1$a;", "a", "Lh2/q1;", "e", "()Lh2/q1;", "<set-?>", "b", "Lz3/i2;", "c", "()Lu4/g;", "j", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2193c extends AbstractC2224m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2237q1 targetData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentBounds;

    public C2193c(C2237q1 c2237q1, g gVar) {
        this.targetData = c2237q1;
        this.currentBounds = C3886n5.e(gVar, null, 2, null);
    }

    private void j(g gVar) {
        this.currentBounds.setValue(gVar);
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
    public C2201e1.a g(InterfaceC2238r previousTargetBoundsProvider) {
        return new C2190b(previousTargetBoundsProvider, getTargetData(), c());
    }

    @Override // kotlin.C2201e1.a
    public void i(g bounds) {
        j(bounds);
    }

    @Override // kotlin.C2201e1.a
    public C2201e1.a h() {
        return this;
    }
}
