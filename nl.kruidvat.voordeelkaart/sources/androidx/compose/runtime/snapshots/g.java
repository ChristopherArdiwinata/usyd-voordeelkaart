package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import h4.z;
import java.util.Set;
import kotlin.C3828f3;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l4.i0;
import z30.p;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 22\u00020\u0001:\u0001$B\u001d\b\u0004\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0000H ¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0000H ¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H ¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH ¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\tH\u0010¢\u0006\u0004\b\u001d\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\tH\u0010¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R2\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\n\u0010*\u001a\u00060\u0002j\u0002`\u00038\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00106\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00109\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\n\u00107\u0012\u0004\b8\u0010\u000bR$\u0010=\u001a\u00020!2\u0006\u0010*\u001a\u00020!8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b:\u0010#\"\u0004\b;\u0010<R\u0014\u0010?\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u00103R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\f8 X¡\u0004¢\u0006\f\u0012\u0004\bB\u0010\u000b\u001a\u0004\b@\u0010AR\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\f8 X \u0004¢\u0006\u0006\u001a\u0004\bC\u0010A\u0082\u0001\u0004EFGH¨\u0006I"}, d2 = {"Landroidx/compose/runtime/snapshots/g;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/i;)V", "Ll30/j0;", "d", "()V", "Lkotlin/Function1;", "readObserver", "x", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "l", "()Landroidx/compose/runtime/snapshots/g;", "snapshot", "s", "(Landroidx/compose/runtime/snapshots/g;)V", "m", "n", "Ll4/i0;", "state", "p", "(Ll4/i0;)V", "o", "b", "c", "r", "z", "q", "", "y", "()I", "a", "Landroidx/compose/runtime/snapshots/i;", "f", "()Landroidx/compose/runtime/snapshots/i;", "u", "(Landroidx/compose/runtime/snapshots/i;)V", "value", "J", "i", "()J", "v", "(J)V", "", "Z", "e", "()Z", "t", "(Z)V", "disposed", "I", "getPinningTrackingHandle$annotations", "pinningTrackingHandle", "j", "w", "(I)V", "writeCount", "h", "readOnly", "g", "()Lz30/l;", "getReadObserver$annotations", "k", "writeObserver", "Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/d;", "Landroidx/compose/runtime/snapshots/f;", "Landroidx/compose/runtime/snapshots/m;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4330f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private i invalid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long snapshotId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int pinningTrackingHandle;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u001c2\u001e\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0003R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010$¨\u0006)"}, d2 = {"Landroidx/compose/runtime/snapshots/g$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Ll30/j0;", "readObserver", "Landroidx/compose/runtime/snapshots/g;", "p", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "writeObserver", "Landroidx/compose/runtime/snapshots/b;", "n", "(Lz30/l;Lz30/l;)Landroidx/compose/runtime/snapshots/b;", "T", "Lkotlin/Function0;", "block", "g", "(Lz30/l;Lz30/l;Lz30/a;)Ljava/lang/Object;", "previous", "e", "(Landroidx/compose/runtime/snapshots/g;)Landroidx/compose/runtime/snapshots/g;", "nonObservable", "observer", "l", "(Landroidx/compose/runtime/snapshots/g;Landroidx/compose/runtime/snapshots/g;Lz30/l;)V", "Lkotlin/Function2;", "", "Ll4/c;", "h", "(Lz30/p;)Ll4/c;", "j", "(Lz30/l;)Ll4/c;", "f", "m", "c", "()Landroidx/compose/runtime/snapshots/g;", "current", "d", "getCurrentThreadSnapshot$annotations", "currentThreadSnapshot", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(p pVar) {
            synchronized (j.M()) {
                j.f4357i = u.M0(j.f4357i, pVar);
                j0 j0Var = j0.f45804a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(z30.l lVar) {
            synchronized (j.M()) {
                j.f4358j = u.M0(j.f4358j, lVar);
                j0 j0Var = j0.f45804a;
            }
            j.E();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b o(Companion companion, z30.l lVar, z30.l lVar2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                lVar = null;
            }
            if ((i11 & 2) != 0) {
                lVar2 = null;
            }
            return companion.n(lVar, lVar2);
        }

        public final g c() {
            return j.K();
        }

        public final g d() {
            return (g) j.f4351c.a();
        }

        public final g e(g previous) {
            if (previous instanceof l) {
                l lVar = (l) previous;
                if (lVar.getThreadId() == z.a()) {
                    lVar.Y(null);
                    return previous;
                }
            }
            if (previous instanceof m) {
                m mVar = (m) previous;
                if (mVar.C() == z.a()) {
                    mVar.F(null);
                    return previous;
                }
            }
            g gVarH = j.H(previous, null, false, 6, null);
            gVarH.l();
            return gVarH;
        }

        public final void f() {
            j.K().o();
        }

        public final <T> T g(z30.l<Object, j0> readObserver, z30.l<Object, j0> writeObserver, z30.a<? extends T> block) {
            g lVar;
            if (readObserver == null && writeObserver == null) {
                return block.invoke();
            }
            g gVar = (g) j.f4351c.a();
            if (gVar instanceof l) {
                l lVar2 = (l) gVar;
                if (lVar2.getThreadId() == z.a()) {
                    z30.l<Object, j0> lVarH = lVar2.g();
                    z30.l<Object, j0> lVarK = lVar2.k();
                    try {
                        ((l) gVar).Y(j.O(readObserver, lVarH, false, 4, null));
                        ((l) gVar).Z(j.Q(writeObserver, lVarK));
                        return block.invoke();
                    } finally {
                        lVar2.Y(lVarH);
                        lVar2.Z(lVarK);
                    }
                }
            }
            if (gVar == null || (gVar instanceof b)) {
                lVar = new l(gVar instanceof b ? (b) gVar : null, readObserver, writeObserver, true, false);
            } else {
                if (readObserver == null) {
                    return block.invoke();
                }
                lVar = gVar.x(readObserver);
            }
            try {
                g gVarL = lVar.l();
                try {
                    T tInvoke = block.invoke();
                    lVar.s(gVarL);
                    lVar.d();
                    return tInvoke;
                } catch (Throwable th2) {
                    lVar.s(gVarL);
                    throw th2;
                }
            } catch (Throwable th3) {
                lVar.d();
                throw th3;
            }
        }

        public final l4.c h(final p<? super Set<? extends Object>, ? super g, j0> observer) {
            j.D(j.f4349a);
            synchronized (j.M()) {
                j.f4357i = u.Q0(j.f4357i, observer);
                j0 j0Var = j0.f45804a;
            }
            return new l4.c() { // from class: l4.e
                @Override // l4.c
                public final void d() {
                    g.Companion.i(observer);
                }
            };
        }

        public final l4.c j(final z30.l<Object, j0> observer) {
            synchronized (j.M()) {
                j.f4358j = u.Q0(j.f4358j, observer);
                j0 j0Var = j0.f45804a;
            }
            j.E();
            return new l4.c() { // from class: l4.d
                @Override // l4.c
                public final void d() {
                    g.Companion.k(observer);
                }
            };
        }

        public final void l(g previous, g nonObservable, z30.l<Object, j0> observer) {
            if (previous != nonObservable) {
                nonObservable.s(previous);
                nonObservable.d();
            } else if (previous instanceof l) {
                ((l) previous).Y(observer);
            } else {
                if (previous instanceof m) {
                    ((m) previous).F(observer);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + previous).toString());
            }
        }

        public final void m() {
            boolean zI;
            synchronized (j.M()) {
                zI = j.f4359k.I();
            }
            if (zI) {
                j.E();
            }
        }

        public final b n(z30.l<Object, j0> readObserver, z30.l<Object, j0> writeObserver) {
            b bVarR;
            g gVarK = j.K();
            b bVar = gVarK instanceof b ? (b) gVarK : null;
            if (bVar == null || (bVarR = bVar.R(readObserver, writeObserver)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return bVarR;
        }

        public final g p(z30.l<Object, j0> readObserver) {
            return j.K().x(readObserver);
        }

        private Companion() {
        }
    }

    public /* synthetic */ g(long j11, i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, iVar);
    }

    public final void b() {
        synchronized (j.M()) {
            c();
            r();
            j0 j0Var = j0.f45804a;
        }
    }

    public void c() {
        j.f4353e = j.f4353e.j(getSnapshotId());
    }

    public void d() {
        this.disposed = true;
        synchronized (j.M()) {
            q();
            j0 j0Var = j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDisposed() {
        return this.disposed;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public i getInvalid() {
        return this.invalid;
    }

    public abstract z30.l<Object, j0> g();

    public abstract boolean h();

    /* JADX INFO: renamed from: i, reason: from getter */
    public long getSnapshotId() {
        return this.snapshotId;
    }

    public int j() {
        return 0;
    }

    public abstract z30.l<Object, j0> k();

    public g l() {
        g gVar = (g) j.f4351c.a();
        j.f4351c.b(this);
        return gVar;
    }

    public abstract void m(g snapshot);

    public abstract void n(g snapshot);

    public abstract void o();

    public abstract void p(i0 state);

    public final void q() {
        int i11 = this.pinningTrackingHandle;
        if (i11 >= 0) {
            j.d0(i11);
            this.pinningTrackingHandle = -1;
        }
    }

    public void r() {
        q();
    }

    public void s(g snapshot) {
        j.f4351c.b(snapshot);
    }

    public final void t(boolean z11) {
        this.disposed = z11;
    }

    public void u(i iVar) {
        this.invalid = iVar;
    }

    public void v(long j11) {
        this.snapshotId = j11;
    }

    public void w(int i11) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract g x(z30.l<Object, j0> readObserver);

    public final int y() {
        int i11 = this.pinningTrackingHandle;
        this.pinningTrackingHandle = -1;
        return i11;
    }

    public final void z() {
        if (this.disposed) {
            C3828f3.a("Cannot use a disposed snapshot");
        }
    }

    private g(long j11, i iVar) {
        this.invalid = iVar;
        this.snapshotId = j11;
        this.pinningTrackingHandle = j11 != j.f4350b ? j.i0(j11, getInvalid()) : -1;
    }
}
