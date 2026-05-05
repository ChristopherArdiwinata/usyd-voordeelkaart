package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.h;
import com.adyen.threeds2.R;
import f2.u0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l4.i0;
import l4.k0;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/snapshots/c;", "Landroidx/compose/runtime/snapshots/b;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "writeObserver", "parent", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lz30/l;Lz30/l;Landroidx/compose/runtime/snapshots/b;)V", "U", "()V", "d", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "s", "Landroidx/compose/runtime/snapshots/b;", "getParent", "()Landroidx/compose/runtime/snapshots/b;", "", "t", "Z", "deactivated", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends b {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final b parent;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean deactivated;

    public c(long j11, i iVar, z30.l<Object, j0> lVar, z30.l<Object, j0> lVar2, b bVar) {
        super(j11, iVar, lVar, lVar2);
        this.parent = bVar;
        bVar.m(this);
    }

    private final void U() {
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.n(this);
    }

    @Override // androidx.compose.runtime.snapshots.b
    public h C() throws Throwable {
        c cVar;
        if (this.parent.getApplied() || this.parent.getDisposed()) {
            return new h.a(this);
        }
        u0<i0> u0VarE = E();
        long snapshotId = getSnapshotId();
        Map<k0, ? extends k0> mapW = u0VarE != null ? j.W(this.parent.getSnapshotId(), this, this.parent.getInvalid()) : null;
        synchronized (j.M()) {
            try {
                j.m0(this);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (u0VarE == null || u0VarE.get_size() == 0) {
                    cVar = this;
                    b();
                    j0 j0Var = j0.f45804a;
                } else {
                    cVar = this;
                    h hVarJ = cVar.J(this.parent.getSnapshotId(), u0VarE, mapW, this.parent.getInvalid());
                    if (!s.e(hVarJ, h.b.f4336a)) {
                        return hVarJ;
                    }
                    u0<i0> u0VarE2 = cVar.parent.E();
                    if (u0VarE2 != null) {
                        u0VarE2.i(u0VarE);
                    } else {
                        cVar.parent.Q(u0VarE);
                        Q(null);
                    }
                }
                if (s.l(cVar.parent.getSnapshotId(), snapshotId) < 0) {
                    cVar.parent.B();
                }
                b bVar = cVar.parent;
                bVar.u(bVar.getInvalid().j(snapshotId).h(getPreviousIds()));
                cVar.parent.K(snapshotId);
                cVar.parent.M(y());
                cVar.parent.L(getPreviousIds());
                cVar.parent.N(getPreviousPinnedSnapshots());
                j0 j0Var2 = j0.f45804a;
                P(true);
                U();
                m4.d.d(this, u0VarE);
                return h.b.f4336a;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        super.d();
        U();
    }
}
