package androidx.compose.runtime.snapshots;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l4.i0;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B3\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u00012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0010¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010#R\"\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001d¨\u0006'"}, d2 = {"Landroidx/compose/runtime/snapshots/f;", "Landroidx/compose/runtime/snapshots/g;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lz30/l;)V", "x", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "o", "()V", "d", "snapshot", "m", "(Landroidx/compose/runtime/snapshots/g;)V", "n", "Ll4/i0;", "state", "p", "(Ll4/i0;)V", "g", "Lz30/l;", "A", "()Lz30/l;", "", "h", "I", "snapshots", "", "()Z", "readOnly", "k", "writeObserver", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, j0> readObserver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int snapshots;

    public f(long j11, i iVar, z30.l<Object, j0> lVar) {
        super(j11, iVar, null);
        this.readObserver = lVar;
        this.snapshots = 1;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public z30.l<Object, j0> g() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        n(this);
        super.d();
        m4.d.e(this);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public boolean h() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public z30.l<Object, j0> k() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void m(g snapshot) {
        this.snapshots++;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void n(g snapshot) {
        int i11 = this.snapshots - 1;
        this.snapshots = i11;
        if (i11 == 0) {
            b();
        }
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void p(i0 state) {
        j.e0();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public g x(z30.l<Object, j0> readObserver) {
        Map<m4.b, m4.a> mapD;
        j.m0(this);
        c4.e eVar = m4.d.f49192a;
        if (eVar != null) {
            s<m4.a, Map<m4.b, m4.a>> sVarF = m4.d.f(eVar, this, true, readObserver, null);
            m4.a aVarC = sVarF.c();
            z30.l<Object, j0> lVarA = aVarC.a();
            aVarC.b();
            mapD = sVarF.d();
            readObserver = lVarA;
        } else {
            mapD = null;
        }
        d dVar = new d(getSnapshotId(), getInvalid(), j.O(readObserver, g(), false, 4, null), this);
        if (eVar != null) {
            m4.d.c(eVar, this, dVar, mapD);
        }
        return dVar;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void o() {
    }
}
