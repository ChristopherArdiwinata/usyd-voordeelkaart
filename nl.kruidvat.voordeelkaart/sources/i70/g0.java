package i70;

import com.adyen.threeds2.R;
import f70.g1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC2344a;
import kotlin.AbstractC2347c;
import kotlin.C2346b;
import kotlin.InterfaceC2359o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010 \n\u0002\b\u0013\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001\u0015B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J-\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u0010\u0016J\u0017\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0016J\u000f\u00100\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u0010(J\u0017\u00102\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u00020\u00172\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J9\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e2\u0010\u00107\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001e2\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b<\u0010\u0019J\u0017\u0010?\u001a\u00020\u00172\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J/\u0010E\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001aH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0017H\u0002¢\u0006\u0004\bG\u0010(J\u0019\u0010I\u001a\u0004\u0018\u00010\u00052\u0006\u0010H\u001a\u00020\u0003H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u0003H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u0004\u0018\u00010\u00052\u0006\u0010M\u001a\u00020\u001aH\u0002¢\u0006\u0004\bN\u0010OJ\u0018\u0010P\u001a\u00020\u00172\u0006\u0010H\u001a\u00020\u0003H\u0082@¢\u0006\u0004\bP\u0010QJ3\u0010S\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001e2\u0014\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\bS\u0010TR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00105R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010Y\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010XR\u0016\u0010[\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010SR\u0016\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010SR\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00105R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00105R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u001a\u0010i\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bh\u0010(\u001a\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u001cR\u0014\u0010n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010mR\u0014\u0010r\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u001cR\u0014\u0010t\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u001c¨\u0006u"}, d2 = {"Li70/g0;", "T", "Lj70/a;", "Li70/i0;", "Li70/a0;", "", "Lj70/o;", "", "replay", "bufferCapacity", "Lh70/a;", "onBufferOverflow", "<init>", "(IILh70/a;)V", "Li70/h;", "collector", "", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "a", "(Ljava/lang/Object;)Z", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Y", "()J", "oldIndex", "", "Lkotlin/coroutines/Continuation;", "X", "(J)[Lkotlin/coroutines/Continuation;", m20.a.f49006c, "()Li70/i0;", "size", "E", "(I)[Li70/i0;", "h", "()V", "Lp30/h;", "context", "capacity", "Li70/g;", "e", "(Lp30/h;ILh70/a;)Li70/g;", m20.a.f49005b, "F", "newHead", "C", "(J)V", "item", "I", "(Ljava/lang/Object;)V", "curBuffer", "curSize", "newSize", "R", "([Ljava/lang/Object;II)[Ljava/lang/Object;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Li70/g0$a;", "emitter", "z", "(Li70/g0$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "W", "(JJJJ)V", "A", "slot", "V", "(Li70/i0;)Ljava/lang/Object;", "U", "(Li70/i0;)J", "index", "N", "(J)Ljava/lang/Object;", "y", "(Li70/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumesIn", "J", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "f", "g", "Lh70/a;", "[Ljava/lang/Object;", "buffer", "i", "replayIndex", "j", "minCollectorIndex", "k", "bufferSize", "l", "queueSize", "", "c", "()Ljava/util/List;", "replayCache", "M", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "head", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()I", "replaySize", "Q", "totalSize", "K", "bufferEndIndex", "O", "queueEndIndex", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class g0<T> extends AbstractC2344a<i0> implements a0<T>, g, InterfaceC2359o<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int replay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int bufferCapacity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final h70.a onBufferOverflow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long replayIndex;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long minCollectorIndex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int bufferSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int queueSize;

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0016"}, d2 = {"Li70/g0$a;", "Lf70/g1;", "Li70/g0;", "flow", "", "index", "", "value", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "cont", "<init>", "(Li70/g0;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "d", "()V", "a", "Li70/g0;", "b", "J", "c", "Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final g0<?> flow;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public long index;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Object value;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final Continuation<l30.j0> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(g0<?> g0Var, long j11, Object obj, Continuation<? super l30.j0> continuation) {
            this.flow = g0Var;
            this.index = j11;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // f70.g1
        public void d() {
            this.flow.z(this);
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36871a;

        static {
            int[] iArr = new int[h70.a.values().length];
            try {
                iArr[h70.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h70.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h70.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36871a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, 397}, m = "collect$suspendImpl")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f36874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f36875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f36876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g0<T> f36877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f36878g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g0<T> g0Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f36877f = g0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36876e = obj;
            this.f36878g |= Integer.MIN_VALUE;
            return g0.B(this.f36877f, null, this);
        }
    }

    public g0(int i11, int i12, h70.a aVar) {
        this.replay = i11;
        this.bufferCapacity = i12;
        this.onBufferOverflow = aVar;
    }

    private final void A() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            kotlin.jvm.internal.s.f(objArr);
            while (this.queueSize > 0 && h0.f(objArr, (L() + ((long) Q())) - 1) == h0.f36879a) {
                this.queueSize--;
                h0.g(objArr, L() + ((long) Q()), null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((i70.t0) r9).c(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ <T> java.lang.Object B(i70.g0<T> r8, i70.h<? super T> r9, kotlin.coroutines.Continuation<?> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.g0.B(i70.g0, i70.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void C(long newHead) {
        AbstractC2347c[] abstractC2347cArr;
        if (((AbstractC2344a) this).nCollectors != 0 && (abstractC2347cArr = ((AbstractC2344a) this).slots) != null) {
            for (AbstractC2347c abstractC2347c : abstractC2347cArr) {
                if (abstractC2347c != null) {
                    i0 i0Var = (i0) abstractC2347c;
                    long j11 = i0Var.index;
                    if (j11 >= 0 && j11 < newHead) {
                        i0Var.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    private final void F() {
        Object[] objArr = this.buffer;
        kotlin.jvm.internal.s.f(objArr);
        h0.g(objArr, L(), null);
        this.bufferSize--;
        long jL = L() + 1;
        if (this.replayIndex < jL) {
            this.replayIndex = jL;
        }
        if (this.minCollectorIndex < jL) {
            C(jL);
        }
    }

    static /* synthetic */ <T> Object G(g0<T> g0Var, T t11, Continuation<? super l30.j0> continuation) throws Throwable {
        if (g0Var.a(t11)) {
            return l30.j0.f45804a;
        }
        Object objH = g0Var.H(t11, continuation);
        return objH == q30.b.f() ? objH : l30.j0.f45804a;
    }

    private final Object H(T t11, Continuation<? super l30.j0> continuation) throws Throwable {
        Throwable th2;
        Continuation<l30.j0>[] continuationArrJ;
        a aVar;
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        Continuation<l30.j0>[] continuationArrJ2 = C2346b.f41479a;
        synchronized (this) {
            try {
                if (S(t11)) {
                    try {
                        u.Companion companion = l30.u.INSTANCE;
                        pVar.resumeWith(l30.u.b(l30.j0.f45804a));
                        continuationArrJ = J(continuationArrJ2);
                        aVar = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        aVar = new a(this, L() + ((long) Q()), t11, pVar);
                        I(aVar);
                        this.queueSize++;
                        if (this.bufferCapacity == 0) {
                            continuationArrJ2 = J(continuationArrJ2);
                        }
                        continuationArrJ = continuationArrJ2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (aVar != null) {
                    f70.r.a(pVar, aVar);
                }
                for (Continuation<l30.j0> continuation2 : continuationArrJ) {
                    if (continuation2 != null) {
                        u.Companion companion2 = l30.u.INSTANCE;
                        continuation2.resumeWith(l30.u.b(l30.j0.f45804a));
                    }
                }
                Object objU = pVar.u();
                if (objU == q30.b.f()) {
                    kotlin.coroutines.jvm.internal.h.c(continuation);
                }
                return objU == q30.b.f() ? objU : l30.j0.f45804a;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(Object item) {
        int iQ = Q();
        Object[] objArrR = this.buffer;
        if (objArrR == null) {
            objArrR = R(null, 0, 2);
        } else if (iQ >= objArrR.length) {
            objArrR = R(objArrR, iQ, objArrR.length * 2);
        }
        h0.g(objArrR, L() + ((long) iQ), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<l30.j0>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation<l30.j0>[] J(Continuation<l30.j0>[] resumesIn) {
        AbstractC2347c[] abstractC2347cArr;
        i0 i0Var;
        Continuation<? super l30.j0> continuation;
        int length = resumesIn.length;
        if (((AbstractC2344a) this).nCollectors != 0 && (abstractC2347cArr = ((AbstractC2344a) this).slots) != null) {
            int length2 = abstractC2347cArr.length;
            int i11 = 0;
            resumesIn = resumesIn;
            while (i11 < length2) {
                AbstractC2347c abstractC2347c = abstractC2347cArr[i11];
                if (abstractC2347c != null && (continuation = (i0Var = (i0) abstractC2347c).cont) != null && U(i0Var) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
                        resumesIn = objArrCopyOf;
                    }
                    ((Continuation[]) resumesIn)[length] = continuation;
                    i0Var.cont = null;
                    length++;
                }
                i11++;
                resumesIn = resumesIn;
            }
        }
        return (Continuation[]) resumesIn;
    }

    private final long K() {
        return L() + ((long) this.bufferSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long L() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    private final Object N(long index) {
        Object[] objArr = this.buffer;
        kotlin.jvm.internal.s.f(objArr);
        Object objF = h0.f(objArr, index);
        return objF instanceof a ? ((a) objF).value : objF;
    }

    private final long O() {
        return L() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    private final int P() {
        return (int) ((L() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q() {
        return this.bufferSize + this.queueSize;
    }

    private final Object[] R(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer != null) {
            long jL = L();
            for (int i11 = 0; i11 < curSize; i11++) {
                long j11 = ((long) i11) + jL;
                h0.g(objArr, j11, h0.f(curBuffer, j11));
            }
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean S(T value) {
        if (getNCollectors() == 0) {
            return T(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i11 = b.f36871a[this.onBufferOverflow.ordinal()];
            if (i11 == 1) {
                return false;
            }
            if (i11 == 2) {
                return true;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        I(value);
        int i12 = this.bufferSize + 1;
        this.bufferSize = i12;
        if (i12 > this.bufferCapacity) {
            F();
        }
        if (P() > this.replay) {
            W(this.replayIndex + 1, this.minCollectorIndex, K(), O());
        }
        return true;
    }

    private final boolean T(T value) {
        if (this.replay == 0) {
            return true;
        }
        I(value);
        int i11 = this.bufferSize + 1;
        this.bufferSize = i11;
        if (i11 > this.replay) {
            F();
        }
        this.minCollectorIndex = L() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long U(i0 slot) {
        long j11 = slot.index;
        if (j11 >= K() && (this.bufferCapacity > 0 || j11 > L() || this.queueSize == 0)) {
            return -1L;
        }
        return j11;
    }

    private final Object V(i0 slot) {
        Object obj;
        Continuation<l30.j0>[] continuationArrX = C2346b.f41479a;
        synchronized (this) {
            try {
                long jU = U(slot);
                if (jU < 0) {
                    obj = h0.f36879a;
                } else {
                    long j11 = slot.index;
                    Object objN = N(jU);
                    slot.index = jU + 1;
                    continuationArrX = X(j11);
                    obj = objN;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation<l30.j0> continuation : continuationArrX) {
            if (continuation != null) {
                u.Companion companion = l30.u.INSTANCE;
                continuation.resumeWith(l30.u.b(l30.j0.f45804a));
            }
        }
        return obj;
    }

    private final void W(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jL = L(); jL < jMin; jL++) {
            Object[] objArr = this.buffer;
            kotlin.jvm.internal.s.f(objArr);
            h0.g(objArr, jL, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    private final Object y(i0 i0Var, Continuation<? super l30.j0> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        synchronized (this) {
            try {
                if (U(i0Var) < 0) {
                    i0Var.cont = pVar;
                } else {
                    u.Companion companion = l30.u.INSTANCE;
                    pVar.resumeWith(l30.u.b(l30.j0.f45804a));
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(a emitter) {
        synchronized (this) {
            if (emitter.index < L()) {
                return;
            }
            Object[] objArr = this.buffer;
            kotlin.jvm.internal.s.f(objArr);
            if (h0.f(objArr, emitter.index) != emitter) {
                return;
            }
            h0.g(objArr, emitter.index, h0.f36879a);
            A();
            l30.j0 j0Var = l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2344a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public i0 j() {
        return new i0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2344a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public i0[] k(int size) {
        return new i0[size];
    }

    protected final T M() {
        Object[] objArr = this.buffer;
        kotlin.jvm.internal.s.f(objArr);
        return (T) h0.f(objArr, (this.replayIndex + ((long) P())) - 1);
    }

    public final Continuation<l30.j0>[] X(long oldIndex) {
        long j11;
        long j12;
        long j13;
        AbstractC2347c[] abstractC2347cArr;
        if (oldIndex > this.minCollectorIndex) {
            return C2346b.f41479a;
        }
        long jL = L();
        long j14 = ((long) this.bufferSize) + jL;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j14++;
        }
        if (((AbstractC2344a) this).nCollectors != 0 && (abstractC2347cArr = ((AbstractC2344a) this).slots) != null) {
            for (AbstractC2347c abstractC2347c : abstractC2347cArr) {
                if (abstractC2347c != null) {
                    long j15 = ((i0) abstractC2347c).index;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.minCollectorIndex) {
            return C2346b.f41479a;
        }
        long jK = K();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jK - j14))) : this.queueSize;
        Continuation<l30.j0>[] continuationArr = C2346b.f41479a;
        long j16 = ((long) this.queueSize) + jK;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            kotlin.jvm.internal.s.f(objArr);
            j13 = 1;
            long j17 = jK;
            int i11 = 0;
            while (true) {
                if (jK >= j16) {
                    j11 = jL;
                    j12 = j14;
                    jK = j17;
                    break;
                }
                Object objF = h0.f(objArr, jK);
                j11 = jL;
                k70.e0 e0Var = h0.f36879a;
                if (objF != e0Var) {
                    kotlin.jvm.internal.s.g(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i12 = i11 + 1;
                    j12 = j14;
                    continuationArr[i11] = aVar.cont;
                    h0.g(objArr, jK, e0Var);
                    h0.g(objArr, j17, aVar.value);
                    long j18 = j17 + 1;
                    if (i12 >= iMin) {
                        jK = j18;
                        break;
                    }
                    i11 = i12;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jK++;
                jL = j11;
                j14 = j12;
            }
        } else {
            j11 = jL;
            j12 = j14;
            j13 = 1;
        }
        Continuation<l30.j0>[] continuationArr2 = continuationArr;
        int i13 = (int) (jK - j11);
        long j19 = getNCollectors() == 0 ? jK : j12;
        long jMax = Math.max(this.replayIndex, jK - ((long) Math.min(this.replay, i13)));
        if (this.bufferCapacity == 0 && jMax < j16) {
            Object[] objArr2 = this.buffer;
            kotlin.jvm.internal.s.f(objArr2);
            if (kotlin.jvm.internal.s.e(h0.f(objArr2, jMax), h0.f36879a)) {
                jK += j13;
                jMax += j13;
            }
        }
        W(jMax, j19, jK, j16);
        A();
        return !(continuationArr2.length == 0) ? J(continuationArr2) : continuationArr2;
    }

    public final long Y() {
        long j11 = this.replayIndex;
        if (j11 < this.minCollectorIndex) {
            this.minCollectorIndex = j11;
        }
        return j11;
    }

    @Override // i70.a0
    public boolean a(T value) {
        int i11;
        boolean z11;
        Continuation<l30.j0>[] continuationArrJ = C2346b.f41479a;
        synchronized (this) {
            if (S(value)) {
                continuationArrJ = J(continuationArrJ);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        for (Continuation<l30.j0> continuation : continuationArrJ) {
            if (continuation != null) {
                u.Companion companion = l30.u.INSTANCE;
                continuation.resumeWith(l30.u.b(l30.j0.f45804a));
            }
        }
        return z11;
    }

    @Override // i70.f0
    public List<T> c() {
        synchronized (this) {
            int iP = P();
            if (iP == 0) {
                return kotlin.collections.u.n();
            }
            ArrayList arrayList = new ArrayList(iP);
            Object[] objArr = this.buffer;
            kotlin.jvm.internal.s.f(objArr);
            for (int i11 = 0; i11 < iP; i11++) {
                arrayList.add(h0.f(objArr, this.replayIndex + ((long) i11)));
            }
            return arrayList;
        }
    }

    @Override // i70.f0, i70.g
    public Object collect(h<? super T> hVar, Continuation<?> continuation) {
        return B(this, hVar, continuation);
    }

    @Override // kotlin.InterfaceC2359o
    public g<T> e(p30.h context, int capacity, h70.a onBufferOverflow) {
        return h0.e(this, context, capacity, onBufferOverflow);
    }

    @Override // i70.a0, i70.h
    public Object emit(T t11, Continuation<? super l30.j0> continuation) {
        return G(this, t11, continuation);
    }

    @Override // i70.a0
    public void h() throws Throwable {
        synchronized (this) {
            try {
                try {
                    W(K(), this.minCollectorIndex, K(), O());
                    l30.j0 j0Var = l30.j0.f45804a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
