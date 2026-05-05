package androidx.compose.runtime.snapshots;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l4.x;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0011\u001a\u00020\u00012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/snapshots/a;", "Landroidx/compose/runtime/snapshots/b;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/i;)V", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "Landroidx/compose/runtime/snapshots/g;", "x", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "writeObserver", "R", "(Lz30/l;Lz30/l;)Landroidx/compose/runtime/snapshots/b;", "o", "()V", "snapshot", "", "X", "(Landroidx/compose/runtime/snapshots/g;)Ljava/lang/Void;", "W", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "d", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends androidx.compose.runtime.snapshots.b {

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0036a implements z30.l<i, androidx.compose.runtime.snapshots.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Object, j0> f4307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Object, j0> f4308b;

        C0036a(z30.l<Object, j0> lVar, z30.l<Object, j0> lVar2) {
            this.f4307a = lVar;
            this.f4308b = lVar2;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.runtime.snapshots.b invoke(i iVar) {
            long j11;
            synchronized (j.M()) {
                j11 = j.f4354f;
                j.f4354f += (long) 1;
            }
            return new androidx.compose.runtime.snapshots.b(j11, iVar, this.f4307a, this.f4308b);
        }
    }

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<i, f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Object, j0> f4309a;

        b(z30.l<Object, j0> lVar) {
            this.f4309a = lVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke(i iVar) {
            long j11;
            synchronized (j.M()) {
                j11 = j.f4354f;
                j.f4354f += (long) 1;
            }
            return new f(j11, iVar, this.f4309a);
        }
    }

    public a(long j11, i iVar) {
        super(j11, iVar, null, new z30.l() { // from class: l4.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.a.V(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(Object obj) {
        synchronized (j.M()) {
            List list = j.f4358j;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((z30.l) list.get(i11)).invoke(obj);
            }
        }
        return j0.f45804a;
    }

    @Override // androidx.compose.runtime.snapshots.b
    public h C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.b
    public androidx.compose.runtime.snapshots.b R(z30.l<Object, j0> readObserver, z30.l<Object, j0> writeObserver) {
        z30.l<Object, j0> lVar;
        Map<m4.b, m4.a> mapD;
        c4.e eVar = m4.d.f49192a;
        if (eVar != null) {
            s<m4.a, Map<m4.b, m4.a>> sVarF = m4.d.f(eVar, null, false, readObserver, writeObserver);
            m4.a aVarC = sVarF.c();
            z30.l<Object, j0> lVarA = aVarC.a();
            z30.l<Object, j0> lVarB = aVarC.b();
            mapD = sVarF.d();
            readObserver = lVarA;
            lVar = lVarB;
        } else {
            lVar = writeObserver;
            mapD = null;
        }
        androidx.compose.runtime.snapshots.b bVar = (androidx.compose.runtime.snapshots.b) j.g0(new C0036a(readObserver, lVar));
        if (eVar != null) {
            m4.d.c(eVar, null, bVar, mapD);
        }
        return bVar;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(g snapshot) {
        x.b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(g snapshot) {
        x.b();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void d() {
        synchronized (j.M()) {
            q();
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void o() {
        j.E();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public g x(z30.l<Object, j0> readObserver) {
        Map<m4.b, m4.a> mapD;
        c4.e eVar = m4.d.f49192a;
        if (eVar != null) {
            s<m4.a, Map<m4.b, m4.a>> sVarF = m4.d.f(eVar, null, true, readObserver, null);
            m4.a aVarC = sVarF.c();
            z30.l<Object, j0> lVarA = aVarC.a();
            aVarC.b();
            mapD = sVarF.d();
            readObserver = lVarA;
        } else {
            mapD = null;
        }
        f fVar = (f) j.g0(new b(readObserver));
        if (eVar != null) {
            m4.d.c(eVar, null, fVar, mapD);
        }
        return fVar;
    }
}
