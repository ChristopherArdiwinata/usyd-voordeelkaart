package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.h;
import com.adyen.threeds2.R;
import f2.i1;
import f2.u0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C3828f3;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import l4.i0;
import l4.k0;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0019\b\u0017\u0018\u0000 >2\u00020\u0001:\u0001hBI\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ%\u0010\u001c\u001a\u00020\u00012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\tH\u0010¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\tH\u0010¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\tH\u0010¢\u0006\u0004\b$\u0010\u000fJG\u0010-\u001a\u00020\u00182\n\u0010%\u001a\u00060\u0002j\u0002`\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010,\u001a\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0000¢\u0006\u0004\b/\u0010\u000fJ\u001b\u00101\u001a\u00020\t2\n\u00100\u001a\u00060\u0002j\u0002`\u0003H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\t2\u0006\u00100\u001a\u000203H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0005H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020'H\u0010¢\u0006\u0004\b>\u0010?R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\bE\u0010CR\"\u0010J\u001a\u0002038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0014\u001a\u0004\bG\u0010H\"\u0004\bI\u00105R*\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bG\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010V\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010\\\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010<R\"\u0010a\u001a\u0002068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u00109R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0014R\"\u0010f\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010b\u001a\u0004\bc\u0010\u0015\"\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0015¨\u0006i"}, d2 = {"Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/g;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "writeObserver", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lz30/l;Lz30/l;)V", m20.a.f49005b, "()V", "T", "A", "O", "", "I", "()Z", "R", "(Lz30/l;Lz30/l;)Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "d", "x", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "snapshot", "m", "(Landroidx/compose/runtime/snapshots/g;)V", "n", "o", "c", "r", "nextId", "Lf2/u0;", "Ll4/i0;", "modified", "", "Ll4/k0;", "optimisticMerges", "invalidSnapshots", "J", "(JLf2/u0;Ljava/util/Map;Landroidx/compose/runtime/snapshots/i;)Landroidx/compose/runtime/snapshots/h;", "B", "id", "K", "(J)V", "", "M", "(I)V", "", "handles", "N", "([I)V", "snapshots", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Landroidx/compose/runtime/snapshots/i;)V", "state", "p", "(Ll4/i0;)V", "g", "Lz30/l;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lz30/l;", "h", "k", "i", "j", "()I", "w", "writeCount", "Lf2/u0;", "E", "()Lf2/u0;", "Q", "(Lf2/u0;)V", "", "Ljava/util/List;", "getMerged$runtime", "()Ljava/util/List;", "setMerged$runtime", "(Ljava/util/List;)V", "merged", "l", "Landroidx/compose/runtime/snapshots/i;", "F", "()Landroidx/compose/runtime/snapshots/i;", "setPreviousIds$runtime", "previousIds", "[I", "G", "()[I", "setPreviousPinnedSnapshots$runtime", "previousPinnedSnapshots", "Z", m20.a.f49006c, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Z)V", "applied", "readOnly", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class b extends g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f4310p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f4311q = 8;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f4312r = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, j0> readObserver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, j0> writeObserver;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int writeCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private u0<i0> modified;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<? extends i0> merged;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private i previousIds;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int[] previousPinnedSnapshots;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int snapshots;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean applied;

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/b$a;", "", "<init>", "()V", "", "EmptyIntArray", "[I", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(long j11, i iVar, z30.l<Object, j0> lVar, z30.l<Object, j0> lVar2) {
        super(j11, iVar, null);
        this.readObserver = lVar;
        this.writeObserver = lVar2;
        this.previousIds = i.INSTANCE.a();
        this.previousPinnedSnapshots = f4312r;
        this.snapshots = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A() {
        /*
            r17 = this;
            r0 = r17
            f2.u0 r1 = r0.E()
            if (r1 == 0) goto L7f
            r0.S()
            r2 = 0
            r0.Q(r2)
            long r2 = r0.getSnapshotId()
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L7f
            r6 = 0
            r7 = r6
        L1e:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L7a
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L38:
            if (r12 >= r10) goto L78
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L74
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            l4.i0 r13 = (l4.i0) r13
            l4.k0 r13 = r13.getFirstStateRecord()
        L4e:
            if (r13 == 0) goto L74
            long r14 = r13.getSnapshotId()
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 == 0) goto L68
            androidx.compose.runtime.snapshots.i r14 = r0.previousIds
            long r15 = r13.getSnapshotId()
            java.lang.Long r15 = java.lang.Long.valueOf(r15)
            boolean r14 = kotlin.collections.u.h0(r14, r15)
            if (r14 == 0) goto L6f
        L68:
            long r14 = androidx.compose.runtime.snapshots.j.m()
            r13.i(r14)
        L6f:
            l4.k0 r13 = r13.getNext()
            goto L4e
        L74:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L38
        L78:
            if (r10 != r11) goto L7f
        L7a:
            if (r7 == r5) goto L7f
            int r7 = r7 + 1
            goto L1e
        L7f:
            r0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.b.A():void");
    }

    private final void O() {
        int length = this.previousPinnedSnapshots.length;
        for (int i11 = 0; i11 < length; i11++) {
            j.d0(this.previousPinnedSnapshots[i11]);
        }
    }

    private final void S() {
        if (this.applied) {
            C3828f3.b("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void T() {
        if (!this.applied || ((g) this).pinningTrackingHandle >= 0) {
            return;
        }
        C3828f3.b("Unsupported operation on a disposed or applied snapshot");
    }

    public final void B() {
        long j11;
        K(getSnapshotId());
        j0 j0Var = j0.f45804a;
        if (getApplied() || getDisposed()) {
            return;
        }
        long snapshotId = getSnapshotId();
        synchronized (j.M()) {
            long j12 = j.f4354f;
            j11 = 1;
            j.f4354f += j11;
            v(j12);
            j.f4353e = j.f4353e.o(getSnapshotId());
        }
        u(j.C(getInvalid(), snapshotId + j11, getSnapshotId()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.runtime.snapshots.h C() {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.b.C():androidx.compose.runtime.snapshots.h");
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getApplied() {
        return this.applied;
    }

    public u0<i0> E() {
        return this.modified;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final i getPreviousIds() {
        return this.previousIds;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final int[] getPreviousPinnedSnapshots() {
        return this.previousPinnedSnapshots;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: H */
    public z30.l<Object, j0> g() {
        return this.readObserver;
    }

    public boolean I() {
        u0<i0> u0VarE = E();
        return u0VarE != null && u0VarE.e();
    }

    public final h J(long nextId, u0<i0> modified, Map<k0, ? extends k0> optimisticMerges, i invalidSnapshots) {
        i iVar;
        Object[] objArr;
        long[] jArr;
        i iVar2;
        Object[] objArr2;
        long[] jArr2;
        int i11;
        long j11;
        int i12;
        k0 k0VarW;
        i iVarN = getInvalid().o(getSnapshotId()).n(this.previousIds);
        Object[] objArr3 = modified.elements;
        long[] jArr3 = modified.metadata;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List<? extends i0> listP0 = null;
        if (length >= 0) {
            int i13 = 0;
            while (true) {
                long j12 = jArr3[i13];
                List<? extends i0> arrayList2 = listP0;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i13 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j12 & 255) < 128) {
                            i11 = i14;
                            i0 i0Var = (i0) objArr3[(i13 << 3) + i16];
                            objArr2 = objArr3;
                            k0 firstStateRecord = i0Var.getFirstStateRecord();
                            jArr2 = jArr3;
                            ArrayList arrayList3 = arrayList;
                            k0 k0VarB0 = j.b0(firstStateRecord, nextId, invalidSnapshots);
                            if (k0VarB0 == null) {
                                j11 = j12;
                            } else {
                                j11 = j12;
                                k0 k0VarB02 = j.b0(firstStateRecord, getSnapshotId(), iVarN);
                                if (k0VarB02 != null && k0VarB02.getSnapshotId() != l4.h.c(1) && !s.e(k0VarB0, k0VarB02)) {
                                    i12 = i16;
                                    iVar2 = iVarN;
                                    k0 k0VarB03 = j.b0(firstStateRecord, getSnapshotId(), getInvalid());
                                    if (k0VarB03 == null) {
                                        j.a0();
                                        throw new KotlinNothingValueException();
                                    }
                                    if (optimisticMerges == null || (k0VarW = optimisticMerges.get(k0VarB0)) == null) {
                                        k0VarW = i0Var.w(k0VarB02, k0VarB0, k0VarB03);
                                    }
                                    if (k0VarW == null) {
                                        return new h.a(this);
                                    }
                                    if (!s.e(k0VarW, k0VarB03)) {
                                        if (s.e(k0VarW, k0VarB0)) {
                                            ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList4.add(z.a(i0Var, k0VarB0.e(getSnapshotId())));
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList<>();
                                            }
                                            List<? extends i0> list = arrayList2;
                                            list.add(i0Var);
                                            arrayList = arrayList4;
                                            arrayList2 = list;
                                        } else {
                                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList.add(!s.e(k0VarW, k0VarB02) ? z.a(i0Var, k0VarW) : z.a(i0Var, k0VarB02.e(getSnapshotId())));
                                        }
                                    }
                                }
                                arrayList = arrayList3;
                            }
                            iVar2 = iVarN;
                            i12 = i16;
                            arrayList = arrayList3;
                        } else {
                            iVar2 = iVarN;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i11 = i14;
                            j11 = j12;
                            i12 = i16;
                        }
                        j12 = j11 >> i11;
                        i16 = i12 + 1;
                        objArr3 = objArr2;
                        i14 = i11;
                        jArr3 = jArr2;
                        iVarN = iVar2;
                    }
                    iVar = iVarN;
                    objArr = objArr3;
                    jArr = jArr3;
                    ArrayList arrayList5 = arrayList;
                    if (i15 != i14) {
                        listP0 = arrayList2;
                        arrayList = arrayList5;
                        break;
                    }
                    arrayList = arrayList5;
                } else {
                    iVar = iVarN;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                listP0 = arrayList2;
                if (i13 == length) {
                    break;
                }
                i13++;
                objArr3 = objArr;
                jArr3 = jArr;
                iVarN = iVar;
            }
        }
        if (arrayList != null) {
            B();
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                l30.s sVar = (l30.s) arrayList.get(i17);
                i0 i0Var2 = (i0) sVar.a();
                k0 k0Var = (k0) sVar.b();
                k0Var.i(nextId);
                synchronized (j.M()) {
                    k0Var.h(i0Var2.getFirstStateRecord());
                    i0Var2.Q(k0Var);
                    j0 j0Var = j0.f45804a;
                }
            }
        }
        if (listP0 != null) {
            int size2 = listP0.size();
            for (int i18 = 0; i18 < size2; i18++) {
                modified.y(listP0.get(i18));
            }
            List<? extends i0> list2 = this.merged;
            if (list2 != null) {
                listP0 = u.P0(list2, listP0);
            }
            this.merged = listP0;
        }
        return h.b.f4336a;
    }

    public final void K(long id2) {
        synchronized (j.M()) {
            this.previousIds = this.previousIds.o(id2);
            j0 j0Var = j0.f45804a;
        }
    }

    public final void L(i snapshots) {
        synchronized (j.M()) {
            this.previousIds = this.previousIds.n(snapshots);
            j0 j0Var = j0.f45804a;
        }
    }

    public final void M(int id2) {
        if (id2 >= 0) {
            this.previousPinnedSnapshots = n.G(this.previousPinnedSnapshots, id2);
        }
    }

    public final void N(int[] handles) {
        if (handles.length == 0) {
            return;
        }
        int[] iArr = this.previousPinnedSnapshots;
        if (iArr.length != 0) {
            handles = n.H(iArr, handles);
        }
        this.previousPinnedSnapshots = handles;
    }

    public final void P(boolean z11) {
        this.applied = z11;
    }

    public void Q(u0<i0> u0Var) {
        this.modified = u0Var;
    }

    public b R(z30.l<Object, j0> readObserver, z30.l<Object, j0> writeObserver) {
        Map<m4.b, m4.a> mapD;
        long j11;
        c cVar;
        z();
        T();
        c4.e eVar = m4.d.f49192a;
        z30.l<Object, j0> lVar = readObserver;
        z30.l<Object, j0> lVarB = writeObserver;
        if (eVar != null) {
            l30.s<m4.a, Map<m4.b, m4.a>> sVarF = m4.d.f(eVar, this, false, lVar, lVarB);
            m4.a aVarC = sVarF.c();
            z30.l<Object, j0> lVarA = aVarC.a();
            lVarB = aVarC.b();
            mapD = sVarF.d();
            lVar = lVarA;
        } else {
            mapD = null;
        }
        K(getSnapshotId());
        synchronized (j.M()) {
            long j12 = j.f4354f;
            j11 = 1;
            j.f4354f += j11;
            j.f4353e = j.f4353e.o(j12);
            i invalid = getInvalid();
            u(invalid.o(j12));
            cVar = new c(j12, j.C(invalid, getSnapshotId() + j11, j12), j.O(lVar, g(), false, 4, null), j.Q(lVarB, k()), this);
        }
        if (!getApplied() && !getDisposed()) {
            long snapshotId = getSnapshotId();
            synchronized (j.M()) {
                long j13 = j.f4354f;
                j.f4354f += j11;
                v(j13);
                j.f4353e = j.f4353e.o(getSnapshotId());
                j0 j0Var = j0.f45804a;
            }
            u(j.C(getInvalid(), snapshotId + j11, getSnapshotId()));
        }
        if (eVar != null) {
            m4.d.c(eVar, this, cVar, mapD);
        }
        return cVar;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void c() {
        j.f4353e = j.f4353e.j(getSnapshotId()).h(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        super.d();
        n(this);
        m4.d.e(this);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public boolean h() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getWriteCount() {
        return this.writeCount;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public z30.l<Object, j0> k() {
        return this.writeObserver;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void m(g snapshot) {
        this.snapshots++;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void n(g snapshot) {
        if (!(this.snapshots > 0)) {
            C3828f3.a("no pending nested snapshots");
        }
        int i11 = this.snapshots - 1;
        this.snapshots = i11;
        if (i11 != 0 || this.applied) {
            return;
        }
        A();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void o() {
        if (this.applied || getDisposed()) {
            return;
        }
        B();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void p(i0 state) {
        u0<i0> u0VarE = E();
        if (u0VarE == null) {
            u0VarE = i1.b();
            Q(u0VarE);
        }
        u0VarE.h(state);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void r() {
        O();
        super.r();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void w(int i11) {
        this.writeCount = i11;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public g x(z30.l<Object, j0> readObserver) {
        Map<m4.b, m4.a> mapD;
        long j11;
        d dVar;
        z();
        T();
        long snapshotId = getSnapshotId();
        b bVar = this instanceof androidx.compose.runtime.snapshots.a ? null : this;
        c4.e eVar = m4.d.f49192a;
        z30.l<Object, j0> lVar = readObserver;
        if (eVar != null) {
            l30.s<m4.a, Map<m4.b, m4.a>> sVarF = m4.d.f(eVar, bVar, true, lVar, null);
            m4.a aVarC = sVarF.c();
            z30.l<Object, j0> lVarA = aVarC.a();
            aVarC.b();
            mapD = sVarF.d();
            lVar = lVarA;
        } else {
            mapD = null;
        }
        K(getSnapshotId());
        synchronized (j.M()) {
            long j12 = j.f4354f;
            j11 = 1;
            j.f4354f += j11;
            j.f4353e = j.f4353e.o(j12);
            dVar = new d(j12, j.C(getInvalid(), snapshotId + j11, j12), j.O(lVar, g(), false, 4, null), this);
        }
        if (!getApplied() && !getDisposed()) {
            long snapshotId2 = getSnapshotId();
            synchronized (j.M()) {
                long j13 = j.f4354f;
                j.f4354f += j11;
                v(j13);
                j.f4353e = j.f4353e.o(getSnapshotId());
                j0 j0Var = j0.f45804a;
            }
            u(j.C(getInvalid(), snapshotId2 + j11, getSnapshotId()));
        }
        if (eVar != null) {
            m4.d.c(eVar, bVar, dVar, mapD);
        }
        return dVar;
    }
}
