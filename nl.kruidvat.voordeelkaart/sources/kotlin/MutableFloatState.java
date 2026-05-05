package kotlin;

import androidx.compose.runtime.snapshots.g;
import androidx.compose.runtime.snapshots.j;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l4.h;
import l4.j0;
import l4.k0;
import l4.q;

/* JADX INFO: renamed from: z3.b5, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lz3/b5;", "Ll4/j0;", "Lz3/f2;", "Ll4/q;", "", "value", "<init>", "(F)V", "Ll4/k0;", "Ll30/j0;", "Q", "(Ll4/k0;)V", "previous", "current", "applied", "w", "(Ll4/k0;Ll4/k0;Ll4/k0;)Ll4/k0;", "", "toString", "()Ljava/lang/String;", "Lz3/b5$a;", "b", "Lz3/b5$a;", "next", "C", "()Ll4/k0;", "firstStateRecord", "a", "()F", "J", "floatValue", "Lz3/f5;", "f", "()Lz3/f5;", "policy", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class MutableFloatState extends j0 implements InterfaceC3827f2, q<Float> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a next;

    /* JADX INFO: renamed from: z3.b5$a */
    /* JADX INFO: compiled from: SnapshotFloatState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz3/b5$a;", "Ll4/k0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "", "value", "<init>", "(JF)V", "Ll30/j0;", "c", "(Ll4/k0;)V", "d", "()Ll4/k0;", "e", "(J)Ll4/k0;", "F", "j", "()F", "k", "(F)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends k0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float value;

        public a(long j11, float f11) {
            super(j11);
            this.value = f11;
        }

        @Override // l4.k0
        public void c(k0 value) {
            s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.value = ((a) value).value;
        }

        @Override // l4.k0
        public k0 d() {
            return e(j.K().getSnapshotId());
        }

        @Override // l4.k0
        public k0 e(long snapshotId) {
            return new a(snapshotId, this.value);
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        public final void k(float f11) {
            this.value = f11;
        }
    }

    public MutableFloatState(float f11) {
        g gVarK = j.K();
        a aVar = new a(gVarK.getSnapshotId(), f11);
        if (!(gVarK instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(h.c(1), f11));
        }
        this.next = aVar;
    }

    @Override // l4.i0
    /* JADX INFO: renamed from: C */
    public k0 getFirstStateRecord() {
        return this.next;
    }

    @Override // kotlin.InterfaceC3827f2
    public void J(float f11) {
        g gVarC;
        a aVar = (a) j.I(this.next);
        if (aVar.getValue() == f11) {
            return;
        }
        a aVar2 = this.next;
        synchronized (j.M()) {
            gVarC = g.INSTANCE.c();
            ((a) j.X(aVar2, this, gVarC, aVar)).k(f11);
            l30.j0 j0Var = l30.j0.f45804a;
        }
        j.V(gVarC, this);
    }

    @Override // l4.i0
    public void Q(k0 value) {
        s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.next = (a) value;
    }

    @Override // kotlin.InterfaceC3827f2, kotlin.InterfaceC3840h1
    public float a() {
        return ((a) j.c0(this.next, this)).getValue();
    }

    @Override // l4.q
    public InterfaceC3830f5<Float> f() {
        return C3837g5.r();
    }

    public String toString() {
        return "MutableFloatState(value=" + ((a) j.I(this.next)).getValue() + ")@" + hashCode();
    }

    @Override // l4.i0
    public k0 w(k0 previous, k0 current, k0 applied) {
        s.g(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        s.g(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }
}
