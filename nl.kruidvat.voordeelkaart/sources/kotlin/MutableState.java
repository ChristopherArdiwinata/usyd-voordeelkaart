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

/* JADX INFO: renamed from: z3.e5, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: SnapshotState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001&B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lz3/e5;", "T", "Ll4/j0;", "Ll4/q;", "value", "Lz3/f5;", "policy", "<init>", "(Ljava/lang/Object;Lz3/f5;)V", "Ll4/k0;", "Ll30/j0;", "Q", "(Ll4/k0;)V", "previous", "current", "applied", "w", "(Ll4/k0;Ll4/k0;Ll4/k0;)Ll4/k0;", "", "toString", "()Ljava/lang/String;", "b", "Lz3/f5;", "f", "()Lz3/f5;", "Lz3/e5$a;", "c", "Lz3/e5$a;", "next", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "getValue$annotations", "()V", "C", "()Ll4/k0;", "firstStateRecord", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class MutableState<T> extends j0 implements q<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3830f5<T> policy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<T> next;

    /* JADX INFO: renamed from: z3.e5$a */
    /* JADX INFO: compiled from: SnapshotState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\u00028\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lz3/e5$a;", "T", "Ll4/k0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "myValue", "<init>", "(JLjava/lang/Object;)V", "value", "Ll30/j0;", "c", "(Ll4/k0;)V", "j", "()Lz3/e5$a;", "k", "(J)Lz3/e5$a;", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "m", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a<T> extends k0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private T value;

        public a(long j11, T t11) {
            super(j11);
            this.value = t11;
        }

        @Override // l4.k0
        public void c(k0 value) {
            s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.value = ((a) value).value;
        }

        @Override // l4.k0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a<T> d() {
            return new a<>(j.K().getSnapshotId(), this.value);
        }

        @Override // l4.k0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a<T> e(long snapshotId) {
            return new a<>(j.K().getSnapshotId(), this.value);
        }

        public final T l() {
            return this.value;
        }

        public final void m(T t11) {
            this.value = t11;
        }
    }

    public MutableState(T t11, InterfaceC3830f5<T> interfaceC3830f5) {
        this.policy = interfaceC3830f5;
        g gVarK = j.K();
        a<T> aVar = new a<>(gVarK.getSnapshotId(), t11);
        if (!(gVarK instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(h.c(1), t11));
        }
        this.next = aVar;
    }

    @Override // l4.i0
    /* JADX INFO: renamed from: C */
    public k0 getFirstStateRecord() {
        return this.next;
    }

    @Override // l4.i0
    public void Q(k0 value) {
        s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.next = (a) value;
    }

    @Override // l4.q
    public InterfaceC3830f5<T> f() {
        return this.policy;
    }

    @Override // kotlin.InterfaceC3848i2, kotlin.InterfaceC3928t5
    public T getValue() {
        return (T) ((a) j.c0(this.next, this)).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC3848i2
    public void setValue(T t11) {
        g gVarC;
        a aVar = (a) j.I(this.next);
        if (f().b(aVar.l(), t11)) {
            return;
        }
        a<T> aVar2 = this.next;
        synchronized (j.M()) {
            gVarC = g.INSTANCE.c();
            ((a) j.X(aVar2, this, gVarC, aVar)).m(t11);
            l30.j0 j0Var = l30.j0.f45804a;
        }
        j.V(gVarC, this);
    }

    public String toString() {
        return "MutableState(value=" + ((a) j.I(this.next)).l() + ")@" + hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l4.i0
    public k0 w(k0 previous, k0 current, k0 applied) {
        s.g(previous, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) previous;
        s.g(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) current;
        s.g(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) applied;
        if (f().b(aVar2.l(), aVar3.l())) {
            return current;
        }
        Object objA = f().a(aVar.l(), aVar2.l(), aVar3.l());
        if (objA == null) {
            return null;
        }
        a aVarE = aVar3.e(aVar3.getSnapshotId());
        aVarE.m(objA);
        return aVarE;
    }
}
