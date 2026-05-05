package androidx.compose.runtime.snapshots;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l4.i0;
import l4.x;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B9\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001b\u0010\u001aR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010%R\"\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001f¨\u0006)"}, d2 = {"Landroidx/compose/runtime/snapshots/d;", "Landroidx/compose/runtime/snapshots/g;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "parent", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lz30/l;Landroidx/compose/runtime/snapshots/g;)V", "F", "(Lz30/l;)Landroidx/compose/runtime/snapshots/d;", "o", "()V", "d", "Ll4/i0;", "state", "", "E", "(Ll4/i0;)Ljava/lang/Void;", "snapshot", m20.a.f49006c, "(Landroidx/compose/runtime/snapshots/g;)Ljava/lang/Void;", "C", "g", "Lz30/l;", "B", "()Lz30/l;", "h", "Landroidx/compose/runtime/snapshots/g;", "A", "()Landroidx/compose/runtime/snapshots/g;", "", "()Z", "readOnly", "k", "writeObserver", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, j0> readObserver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g parent;

    public d(long j11, i iVar, z30.l<Object, j0> lVar, g gVar) {
        super(j11, iVar, null);
        this.readObserver = lVar;
        this.parent = gVar;
        gVar.m(this);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final g getParent() {
        return this.parent;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public z30.l<Object, j0> g() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void m(g snapshot) {
        x.b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void n(g snapshot) {
        x.b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void p(i0 state) {
        j.e0();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public d x(z30.l<Object, j0> readObserver) {
        Map<m4.b, m4.a> mapD;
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
        d dVar = new d(getSnapshotId(), getInvalid(), j.O(readObserver, g(), false, 4, null), getParent());
        if (eVar != null) {
            m4.d.c(eVar, this, dVar, mapD);
        }
        return dVar;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        if (getSnapshotId() != this.parent.getSnapshotId()) {
            b();
        }
        this.parent.n(this);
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
    public void o() {
    }
}
