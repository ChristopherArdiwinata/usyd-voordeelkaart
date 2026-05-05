package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.g;
import androidx.compose.runtime.snapshots.i;
import com.adyen.threeds2.R;
import f2.u0;
import h4.c0;
import h4.u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l4.b0;
import l4.i0;
import l4.k0;
import z30.p;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0015\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aI\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'\u001a-\u0010(\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u00020\f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010/\u001a\u00020\u00132\n\u0010-\u001a\u00060\u0000j\u0002`\u00012\n\u0010.\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b/\u00100\u001a+\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u0002012\n\u0010*\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104\u001a7\u00107\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001e*\u0002012\u0006\u00105\u001a\u00028\u00002\n\u00106\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010;\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001a\u000f\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0019\u0010@\u001a\u0004\u0018\u0001012\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010B\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bB\u0010C\u001a\u000f\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010'\u001a\u0017\u0010E\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020\fH\u0001¢\u0006\u0004\bG\u0010H\u001a5\u0010J\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020\f2\u0006\u0010I\u001a\u00028\u0000H\u0000¢\u0006\u0004\bJ\u0010K\u001a-\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001e\u0010H\u001a-\u0010L\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010H\u001a%\u0010M\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000201*\u00028\u00002\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\bM\u0010<\u001a\u001f\u0010N\u001a\u00020\t2\u0006\u0010*\u001a\u00020\f2\u0006\u0010:\u001a\u000209H\u0001¢\u0006\u0004\bN\u0010O\u001a9\u0010U\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201\u0018\u00010T2\n\u0010P\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\u0003H\u0002¢\u0006\u0004\bU\u0010V\u001a\u000f\u0010W\u001a\u00020=H\u0002¢\u0006\u0004\bW\u0010?\u001a)\u0010X\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002012\u0006\u00105\u001a\u00028\u00002\u0006\u0010*\u001a\u00020\fH\u0001¢\u0006\u0004\bX\u0010Y\u001a!\u0010Z\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002012\u0006\u00105\u001a\u00028\u0000H\u0001¢\u0006\u0004\bZ\u0010[\u001a+\u0010^\u001a\u00020\u0003*\u00020\u00032\n\u0010\\\u001a\u00060\u0000j\u0002`\u00012\n\u0010]\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b^\u0010_\" \u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a\"\u0018\u0010d\u001a\u00060\u0000j\u0002`\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010X\"\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g\"$\u0010o\u001a\u00060\u0011j\u0002`i8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bj\u0010k\u0012\u0004\bn\u0010'\u001a\u0004\bl\u0010m\"\u0016\u0010r\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010q\"\u001a\u0010t\u001a\u00060\u0000j\u0002`\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010X\"\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010w\"\u001a\u0010|\u001a\b\u0012\u0004\u0012\u0002090y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{\"7\u0010\u0082\u0001\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u007f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0~0}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001\"+\u0010\u0084\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00100}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0081\u0001\"\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001\"%\u0010\u008b\u0001\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u0012\u0005\b\u008a\u0001\u0010'\u001a\u0005\b\u0089\u0001\u0010\u000e\"\u001a\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "", "i0", "(JLandroidx/compose/runtime/snapshots/i;)I", "handle", "Ll30/j0;", "d0", "(I)V", "Landroidx/compose/runtime/snapshots/g;", "K", "()Landroidx/compose/runtime/snapshots/g;", "previousSnapshot", "Lkotlin/Function1;", "", "readObserver", "", "ownsPreviousSnapshot", "G", "(Landroidx/compose/runtime/snapshots/g;Lz30/l;Z)Landroidx/compose/runtime/snapshots/g;", "parentObserver", "mergeReadObserver", "N", "(Lz30/l;Lz30/l;Z)Lz30/l;", "writeObserver", "Q", "(Lz30/l;Lz30/l;)Lz30/l;", "T", "Landroidx/compose/runtime/snapshots/a;", "globalSnapshot", "block", "f0", "(Landroidx/compose/runtime/snapshots/a;Lz30/l;)Ljava/lang/Object;", m20.a.f49006c, "(Lz30/l;)Ljava/lang/Object;", "E", "()V", "g0", "(Lz30/l;)Landroidx/compose/runtime/snapshots/g;", "snapshot", "m0", "(Landroidx/compose/runtime/snapshots/g;)V", "currentSnapshot", "candidateSnapshot", "k0", "(JJLandroidx/compose/runtime/snapshots/i;)Z", "Ll4/k0;", "data", "l0", "(Ll4/k0;JLandroidx/compose/runtime/snapshots/i;)Z", "r", "id", "b0", "(Ll4/k0;JLandroidx/compose/runtime/snapshots/i;)Ll4/k0;", "Ll4/i0;", "state", "c0", "(Ll4/k0;Ll4/i0;)Ll4/k0;", "", "a0", "()Ljava/lang/Void;", "j0", "(Ll4/i0;)Ll4/k0;", "Y", "(Ll4/i0;)Z", "F", "Z", "(Ll4/i0;)V", "n0", "(Ll4/k0;Ll4/i0;Landroidx/compose/runtime/snapshots/g;)Ll4/k0;", "candidate", "X", "(Ll4/k0;Ll4/i0;Landroidx/compose/runtime/snapshots/g;Ll4/k0;)Ll4/k0;", "U", m20.a.f49005b, "V", "(Landroidx/compose/runtime/snapshots/g;Ll4/i0;)V", "currentSnapshotId", "Landroidx/compose/runtime/snapshots/b;", "applyingSnapshot", "invalidSnapshots", "", "W", "(JLandroidx/compose/runtime/snapshots/b;Landroidx/compose/runtime/snapshots/i;)Ljava/util/Map;", "e0", "J", "(Ll4/k0;Landroidx/compose/runtime/snapshots/g;)Ll4/k0;", "I", "(Ll4/k0;)Ll4/k0;", "from", "until", "C", "(Landroidx/compose/runtime/snapshots/i;JJ)Landroidx/compose/runtime/snapshots/i;", "a", "Lz30/l;", "emptyLambda", "b", "INVALID_SNAPSHOT", "Lh4/u;", "c", "Lh4/u;", "threadSnapshot", "Landroidx/compose/runtime/platform/SynchronizedObject;", "d", "Ljava/lang/Object;", "M", "()Ljava/lang/Object;", "getLock$annotations", "lock", "e", "Landroidx/compose/runtime/snapshots/i;", "openSnapshots", "f", "nextSnapshotId", "Ll4/f;", "g", "Ll4/f;", "pinningTable", "Ll4/b0;", "h", "Ll4/b0;", "extraStateObjects", "", "Lkotlin/Function2;", "", "i", "Ljava/util/List;", "applyObservers", "j", "globalWriteObservers", "k", "Landroidx/compose/runtime/snapshots/a;", "l", "Landroidx/compose/runtime/snapshots/g;", "getSnapshotInitializer", "getSnapshotInitializer$annotations", "snapshotInitializer", "Lh4/c;", "m", "Lh4/c;", "pendingApplyObserverCount", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f4350b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static i f4353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f4354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l4.f f4355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b0<i0> f4356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List<? extends p<? super Set<? extends Object>, ? super g, j0>> f4357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static List<? extends z30.l<Object, j0>> f4358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f4359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final g f4360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static h4.c f4361m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<i, j0> f4349a = new z30.l() { // from class: l4.j
        @Override // z30.l
        public final Object invoke(Object obj) {
            return androidx.compose.runtime.snapshots.j.L((androidx.compose.runtime.snapshots.i) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u<g> f4351c = new u<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f4352d = new Object();

    static {
        i.Companion aVar = i.INSTANCE;
        f4353e = aVar.a();
        long j11 = 1;
        f4354f = l4.h.c(1) + j11;
        f4355g = new l4.f();
        f4356h = new b0<>();
        f4357i = kotlin.collections.u.n();
        f4358j = kotlin.collections.u.n();
        long j12 = f4354f;
        f4354f = j11 + j12;
        a aVar2 = new a(j12, aVar.a());
        f4353e = f4353e.o(aVar2.getSnapshotId());
        f4359k = aVar2;
        f4360l = aVar2;
        f4361m = new h4.c(0);
    }

    public static final i C(i iVar, long j11, long j12) {
        while (s.l(j11, j12) < 0) {
            iVar = iVar.o(j11);
            j11 += (long) 1;
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T D(z30.l<? super androidx.compose.runtime.snapshots.i, ? extends T> r15) {
        /*
            androidx.compose.runtime.snapshots.a r0 = androidx.compose.runtime.snapshots.j.f4359k
            java.lang.Object r1 = M()
            monitor-enter(r1)
            f2.u0 r2 = r0.E()     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L17
            h4.c r3 = androidx.compose.runtime.snapshots.j.f4361m     // Catch: java.lang.Throwable -> L14
            r4 = 1
            r3.a(r4)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r15 = move-exception
            goto L9e
        L17:
            java.lang.Object r15 = f0(r0, r15)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L47
            r3 = -1
            java.util.List<? extends z30.p<? super java.util.Set<? extends java.lang.Object>, ? super androidx.compose.runtime.snapshots.g, l30.j0>> r4 = androidx.compose.runtime.snapshots.j.f4357i     // Catch: java.lang.Throwable -> L39
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L39
            r6 = r1
        L27:
            if (r6 >= r5) goto L3b
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L39
            z30.p r7 = (z30.p) r7     // Catch: java.lang.Throwable -> L39
            java.util.Set r8 = b4.f.a(r2)     // Catch: java.lang.Throwable -> L39
            r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L39
            int r6 = r6 + 1
            goto L27
        L39:
            r15 = move-exception
            goto L41
        L3b:
            h4.c r0 = androidx.compose.runtime.snapshots.j.f4361m
            r0.a(r3)
            goto L47
        L41:
            h4.c r0 = androidx.compose.runtime.snapshots.j.f4361m
            r0.a(r3)
            throw r15
        L47:
            java.lang.Object r0 = M()
            monitor-enter(r0)
            F()     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L9a
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L8b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L8b
            int r4 = r2.length     // Catch: java.lang.Throwable -> L8b
            int r4 = r4 + (-2)
            if (r4 < 0) goto L98
            r5 = r1
        L5b:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L8b
            long r8 = ~r6     // Catch: java.lang.Throwable -> L8b
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L93
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L8b
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L75:
            if (r10 >= r8) goto L91
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L8d
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L8b
            l4.i0 r11 = (l4.i0) r11     // Catch: java.lang.Throwable -> L8b
            Z(r11)     // Catch: java.lang.Throwable -> L8b
            goto L8d
        L8b:
            r15 = move-exception
            goto L9c
        L8d:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L75
        L91:
            if (r8 != r9) goto L98
        L93:
            if (r5 == r4) goto L98
            int r5 = r5 + 1
            goto L5b
        L98:
            l30.j0 r1 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L8b
        L9a:
            monitor-exit(r0)
            return r15
        L9c:
            monitor-exit(r0)
            throw r15
        L9e:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.j.D(z30.l):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E() {
        D(f4349a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F() {
        b0<i0> b0Var = f4356h;
        int iE = b0Var.getSize();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= iE) {
                break;
            }
            c0<i0> c0Var = b0Var.f()[i11];
            i0 i0Var = c0Var != null ? c0Var.get() : null;
            if (i0Var != null && Y(i0Var)) {
                if (i12 != i11) {
                    b0Var.f()[i12] = c0Var;
                    b0Var.getHashes()[i12] = b0Var.getHashes()[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < iE; i13++) {
            b0Var.f()[i13] = null;
            b0Var.getHashes()[i13] = 0;
        }
        if (i12 != iE) {
            b0Var.g(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g G(g gVar, z30.l<Object, j0> lVar, boolean z11) {
        boolean z12 = gVar instanceof b;
        if (z12 || gVar == null) {
            return new l(z12 ? (b) gVar : null, lVar, null, false, z11);
        }
        return new m(gVar, lVar, false, z11);
    }

    static /* synthetic */ g H(g gVar, z30.l lVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return G(gVar, lVar, z11);
    }

    public static final <T extends k0> T I(T t11) {
        T t12;
        g.Companion companion = g.INSTANCE;
        g gVarC = companion.c();
        T t13 = (T) b0(t11, gVarC.getSnapshotId(), gVarC.getInvalid());
        if (t13 != null) {
            return t13;
        }
        synchronized (M()) {
            g gVarC2 = companion.c();
            t12 = (T) b0(t11, gVarC2.getSnapshotId(), gVarC2.getInvalid());
        }
        if (t12 != null) {
            return t12;
        }
        a0();
        throw new KotlinNothingValueException();
    }

    public static final <T extends k0> T J(T t11, g gVar) {
        T t12;
        T t13 = (T) b0(t11, gVar.getSnapshotId(), gVar.getInvalid());
        if (t13 != null) {
            return t13;
        }
        synchronized (M()) {
            t12 = (T) b0(t11, gVar.getSnapshotId(), gVar.getInvalid());
        }
        if (t12 != null) {
            return t12;
        }
        a0();
        throw new KotlinNothingValueException();
    }

    public static final g K() {
        g gVarA = f4351c.a();
        return gVarA == null ? f4359k : gVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(i iVar) {
        return j0.f45804a;
    }

    public static final Object M() {
        return f4352d;
    }

    public static final z30.l<Object, j0> N(final z30.l<Object, j0> lVar, final z30.l<Object, j0> lVar2, boolean z11) {
        if (!z11) {
            lVar2 = null;
        }
        return (lVar == null || lVar2 == null || lVar == lVar2) ? lVar == null ? lVar2 : lVar : new z30.l() { // from class: l4.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.P(lVar, lVar2, obj);
            }
        };
    }

    public static /* synthetic */ z30.l O(z30.l lVar, z30.l lVar2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return N(lVar, lVar2, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(z30.l lVar, z30.l lVar2, Object obj) {
        lVar.invoke(obj);
        lVar2.invoke(obj);
        return j0.f45804a;
    }

    public static final z30.l<Object, j0> Q(final z30.l<Object, j0> lVar, final z30.l<Object, j0> lVar2) {
        return (lVar == null || lVar2 == null || lVar == lVar2) ? lVar == null ? lVar2 : lVar : new z30.l() { // from class: l4.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.R(lVar, lVar2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(z30.l lVar, z30.l lVar2, Object obj) {
        lVar.invoke(obj);
        lVar2.invoke(obj);
        return j0.f45804a;
    }

    public static final <T extends k0> T S(T t11, i0 i0Var) {
        T t12 = (T) j0(i0Var);
        if (t12 != null) {
            t12.i(Long.MAX_VALUE);
            return t12;
        }
        T t13 = (T) t11.e(Long.MAX_VALUE);
        t13.h(i0Var.getFirstStateRecord());
        s.g(t13, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        i0Var.Q(t13);
        s.g(t13, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return t13;
    }

    public static final <T extends k0> T T(T t11, i0 i0Var, g gVar) {
        T t12;
        synchronized (M()) {
            t12 = (T) U(t11, i0Var, gVar);
        }
        return t12;
    }

    private static final <T extends k0> T U(T t11, i0 i0Var, g gVar) {
        T t12 = (T) S(t11, i0Var);
        t12.c(t11);
        t12.i(gVar.getSnapshotId());
        return t12;
    }

    public static final void V(g gVar, i0 i0Var) {
        gVar.w(gVar.getWriteCount() + 1);
        z30.l<Object, j0> lVarK = gVar.k();
        if (lVarK != null) {
            lVarK.invoke(i0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<k0, k0> W(long j11, b bVar, i iVar) {
        long[] jArr;
        Map<k0, k0> map;
        i iVar2;
        Object[] objArr;
        int i11;
        long[] jArr2;
        Map<k0, k0> map2;
        i iVar3;
        Object[] objArr2;
        int i12;
        int i13;
        u0<i0> u0VarE = bVar.E();
        Map<k0, k0> map3 = null;
        if (u0VarE == null) {
            return null;
        }
        long snapshotId = bVar.getSnapshotId();
        i iVarN = bVar.getInvalid().o(snapshotId).n(bVar.getPreviousIds());
        Object[] objArr3 = u0VarE.elements;
        long[] jArr3 = u0VarE.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i14 = 0;
        while (true) {
            long j12 = jArr3[i14];
            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8;
                int i16 = 8 - ((~(i14 - length)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((255 & j12) < 128) {
                        i0 i0Var = (i0) objArr3[(i14 << 3) + i17];
                        map2 = map3;
                        k0 k0VarC = i0Var.getFirstStateRecord();
                        jArr2 = jArr3;
                        i12 = i14;
                        i13 = i15;
                        k0 k0VarB0 = b0(k0VarC, j11, iVar);
                        if (k0VarB0 == null) {
                            objArr2 = objArr3;
                        } else {
                            objArr2 = objArr3;
                            k0 k0VarB02 = b0(k0VarC, snapshotId, iVarN);
                            if (k0VarB02 != null && !s.e(k0VarB0, k0VarB02)) {
                                iVar3 = iVarN;
                                k0 k0VarB03 = b0(k0VarC, snapshotId, bVar.getInvalid());
                                if (k0VarB03 == null) {
                                    a0();
                                    throw new KotlinNothingValueException();
                                }
                                k0 k0VarW = i0Var.w(k0VarB02, k0VarB0, k0VarB03);
                                if (k0VarW == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(k0VarB0, k0VarW);
                                map4 = map4;
                            }
                        }
                        iVar3 = iVarN;
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        iVar3 = iVarN;
                        objArr2 = objArr3;
                        i12 = i14;
                        i13 = i15;
                    }
                    j12 >>= i13;
                    i17++;
                    map3 = map2;
                    i14 = i12;
                    i15 = i13;
                    jArr3 = jArr2;
                    objArr3 = objArr2;
                    iVarN = iVar3;
                }
                jArr = jArr3;
                map = map3;
                iVar2 = iVarN;
                objArr = objArr3;
                i11 = i14;
                if (i16 != i15) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                iVar2 = iVarN;
                objArr = objArr3;
                i11 = i14;
            }
            int i18 = i11;
            if (i18 == length) {
                return map4;
            }
            i14 = i18 + 1;
            map3 = map;
            jArr3 = jArr;
            objArr3 = objArr;
            iVarN = iVar2;
        }
    }

    public static final <T extends k0> T X(T t11, i0 i0Var, g gVar, T t12) {
        T t13;
        if (gVar.h()) {
            gVar.p(i0Var);
        }
        long snapshotId = gVar.getSnapshotId();
        if (t12.getSnapshotId() == snapshotId) {
            return t12;
        }
        synchronized (M()) {
            t13 = (T) S(t11, i0Var);
        }
        t13.i(snapshotId);
        if (t12.getSnapshotId() != l4.h.c(1)) {
            gVar.p(i0Var);
        }
        return t13;
    }

    private static final boolean Y(i0 i0Var) {
        k0 k0Var;
        long jE = f4355g.e(f4354f);
        k0 k0Var2 = null;
        k0 k0VarC = null;
        int i11 = 0;
        for (k0 k0VarC2 = i0Var.getFirstStateRecord(); k0VarC2 != null; k0VarC2 = k0VarC2.getNext()) {
            long jG = k0VarC2.getSnapshotId();
            if (jG != f4350b) {
                if (s.l(jG, jE) >= 0) {
                    i11++;
                } else if (k0Var2 == null) {
                    i11++;
                    k0Var2 = k0VarC2;
                } else {
                    if (s.l(k0VarC2.getSnapshotId(), k0Var2.getSnapshotId()) < 0) {
                        k0Var = k0Var2;
                        k0Var2 = k0VarC2;
                    } else {
                        k0Var = k0VarC2;
                    }
                    if (k0VarC == null) {
                        k0VarC = i0Var.getFirstStateRecord();
                        k0 k0Var3 = k0VarC;
                        while (true) {
                            if (k0VarC == null) {
                                k0VarC = k0Var3;
                                break;
                            }
                            if (s.l(k0VarC.getSnapshotId(), jE) >= 0) {
                                break;
                            }
                            if (s.l(k0Var3.getSnapshotId(), k0VarC.getSnapshotId()) < 0) {
                                k0Var3 = k0VarC;
                            }
                            k0VarC = k0VarC.getNext();
                        }
                    }
                    k0Var2.i(f4350b);
                    k0Var2.c(k0VarC);
                    k0Var2 = k0Var;
                }
            }
        }
        return i11 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(i0 i0Var) {
        if (Y(i0Var)) {
            f4356h.a(i0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void a0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends k0> T b0(T t11, long j11, i iVar) {
        T t12 = null;
        while (t11 != null) {
            if (l0(t11, j11, iVar) && (t12 == null || s.l(t12.getSnapshotId(), t11.getSnapshotId()) < 0)) {
                t12 = t11;
            }
            t11 = (T) t11.getNext();
        }
        if (t12 != null) {
            return t12;
        }
        return null;
    }

    public static final <T extends k0> T c0(T t11, i0 i0Var) {
        T t12;
        g.Companion companion = g.INSTANCE;
        g gVarC = companion.c();
        z30.l<Object, j0> lVarG = gVarC.g();
        if (lVarG != null) {
            lVarG.invoke(i0Var);
        }
        T t13 = (T) b0(t11, gVarC.getSnapshotId(), gVarC.getInvalid());
        if (t13 != null) {
            return t13;
        }
        synchronized (M()) {
            g gVarC2 = companion.c();
            k0 k0VarC = i0Var.getFirstStateRecord();
            s.g(k0VarC, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t12 = (T) b0(k0VarC, gVarC2.getSnapshotId(), gVarC2.getInvalid());
            if (t12 == null) {
                a0();
                throw new KotlinNothingValueException();
            }
        }
        return t12;
    }

    public static final void d0(int i11) {
        f4355g.f(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void e0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T f0(a aVar, z30.l<? super i, ? extends T> lVar) {
        long snapshotId = aVar.getSnapshotId();
        T tInvoke = lVar.invoke(f4353e.j(snapshotId));
        long j11 = f4354f;
        f4354f = ((long) 1) + j11;
        f4353e = f4353e.j(snapshotId);
        aVar.v(j11);
        aVar.u(f4353e);
        aVar.w(0);
        aVar.Q(null);
        aVar.q();
        f4353e = f4353e.o(j11);
        return tInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends g> T g0(final z30.l<? super i, ? extends T> lVar) {
        return (T) D(new z30.l() { // from class: l4.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.h0(lVar, (androidx.compose.runtime.snapshots.i) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g h0(z30.l lVar, i iVar) {
        g gVar = (g) lVar.invoke(iVar);
        synchronized (M()) {
            f4353e = f4353e.o(gVar.getSnapshotId());
            j0 j0Var = j0.f45804a;
        }
        return gVar;
    }

    public static final int i0(long j11, i iVar) {
        int iA;
        long jM = iVar.m(j11);
        synchronized (M()) {
            iA = f4355g.a(jM);
        }
        return iA;
    }

    private static final k0 j0(i0 i0Var) {
        long jE = f4355g.e(f4354f) - ((long) 1);
        i iVarA = i.INSTANCE.a();
        k0 k0Var = null;
        for (k0 k0VarC = i0Var.getFirstStateRecord(); k0VarC != null; k0VarC = k0VarC.getNext()) {
            if (k0VarC.getSnapshotId() != f4350b) {
                if (l0(k0VarC, jE, iVarA)) {
                    if (k0Var == null) {
                        k0Var = k0VarC;
                    } else if (s.l(k0VarC.getSnapshotId(), k0Var.getSnapshotId()) >= 0) {
                        return k0Var;
                    }
                }
            }
            return k0VarC;
        }
        return null;
    }

    private static final boolean k0(long j11, long j12, i iVar) {
        return (j12 == f4350b || s.l(j12, j11) > 0 || iVar.l(j12)) ? false : true;
    }

    private static final boolean l0(k0 k0Var, long j11, i iVar) {
        return k0(j11, k0Var.getSnapshotId(), iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(g gVar) {
        long jE;
        if (f4353e.l(gVar.getSnapshotId())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Snapshot is not open: snapshotId=");
        sb2.append(gVar.getSnapshotId());
        sb2.append(", disposed=");
        sb2.append(gVar.getDisposed());
        sb2.append(", applied=");
        b bVar = gVar instanceof b ? (b) gVar : null;
        sb2.append(bVar != null ? Boolean.valueOf(bVar.getApplied()) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (M()) {
            jE = f4355g.e(-1L);
        }
        sb2.append(jE);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final <T extends k0> T n0(T t11, i0 i0Var, g gVar) {
        T t12;
        if (gVar.h()) {
            gVar.p(i0Var);
        }
        long snapshotId = gVar.getSnapshotId();
        T t13 = (T) b0(t11, snapshotId, gVar.getInvalid());
        if (t13 == null) {
            a0();
            throw new KotlinNothingValueException();
        }
        if (t13.getSnapshotId() == gVar.getSnapshotId()) {
            return t13;
        }
        synchronized (M()) {
            t12 = (T) b0(i0Var.getFirstStateRecord(), snapshotId, gVar.getInvalid());
            if (t12 == null) {
                a0();
                throw new KotlinNothingValueException();
            }
            if (t12.getSnapshotId() != snapshotId) {
                t12 = (T) U(t12, i0Var, gVar);
            }
        }
        s.g(t12, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (t13.getSnapshotId() != l4.h.c(1)) {
            gVar.p(i0Var);
        }
        return t12;
    }
}
