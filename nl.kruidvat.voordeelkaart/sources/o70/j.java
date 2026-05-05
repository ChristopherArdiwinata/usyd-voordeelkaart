package o70;

import com.adyen.threeds2.R;
import f70.g3;
import f70.n;
import f70.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k70.b0;
import k70.c0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.q;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0011\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020(8\u0002X\u0082\u0004R\u000b\u0010-\u001a\u00020,8\u0002X\u0082\u0004¨\u0006."}, d2 = {"Lo70/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "Ll30/j0;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "()I", "m", "()V", "Lf70/g3;", "waiter", "", "l", "(Lf70/g3;)Z", "w", "()Z", "v", "(Ljava/lang/Object;)Z", "u", "c", "Lf70/n;", "i", "(Lf70/n;)V", "a", "I", "Lkotlin/Function3;", "", "Lp30/h;", "b", "Lz30/q;", "onCancellationRelease", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lo70/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f56822c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f56823d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f56824e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f56825f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f56826g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int permits;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q<Throwable, j0, p30.h, j0> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements z30.p<Long, m, m> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f56829b = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ m invoke(Long l11, m mVar) {
            return m(l11.longValue(), mVar);
        }

        public final m m(long j11, m mVar) {
            return l.j(j11, mVar);
        }
    }

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends p implements z30.p<Long, m, m> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f56830b = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ m invoke(Long l11, m mVar) {
            return m(l11.longValue(), mVar);
        }

        public final m m(long j11, m mVar) {
            return l.j(j11, mVar);
        }
    }

    public j(int i11, int i12) {
        this.permits = i11;
        if (i11 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i11).toString());
        }
        if (i12 < 0 || i12 > i11) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i11).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i11 - i12;
        this.onCancellationRelease = new q() { // from class: o70.i
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j.t(this.f56821a, (Throwable) obj, (j0) obj2, (p30.h) obj3);
            }
        };
    }

    private final Object j(Continuation<? super j0> continuation) {
        f70.p pVarB = r.b(q30.b.c(continuation));
        try {
            if (!l(pVarB)) {
                i(pVarB);
            }
            Object objU = pVarB.u();
            if (objU == q30.b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objU == q30.b.f() ? objU : j0.f45804a;
        } catch (Throwable th2) {
            pVarB.O();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(g3 waiter) {
        Object objC;
        m mVar = (m) f56824e.get(this);
        long andIncrement = f56825f.getAndIncrement(this);
        a aVar = a.f56829b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f56824e;
        long j11 = andIncrement / ((long) l.f56836f);
        loop0: while (true) {
            objC = k70.b.c(mVar, j11, aVar);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (b0Var.p()) {
                            b0Var.n();
                        }
                    } else if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        m mVar2 = (m) c0.b(objC);
        int i11 = (int) (andIncrement % ((long) l.f56836f));
        if (h70.l.a(mVar2.getF56837e(), i11, null, waiter)) {
            waiter.d(mVar2, i11);
            return true;
        }
        if (!h70.l.a(mVar2.getF56837e(), i11, l.f56832b, l.f56833c)) {
            return false;
        }
        if (waiter instanceof n) {
            s.g(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((n) waiter).M(j0.f45804a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof n70.k)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((n70.k) waiter).e(j0.f45804a);
        }
        return true;
    }

    private final void m() {
        int i11;
        do {
            i11 = f56826g.get(this);
            if (i11 <= this.permits) {
                return;
            }
        } while (!f56826g.compareAndSet(this, i11, this.permits));
    }

    private final int n() {
        int andDecrement;
        do {
            andDecrement = f56826g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(j jVar, Throwable th2, j0 j0Var, p30.h hVar) {
        jVar.a();
        return j0.f45804a;
    }

    private final boolean v(Object obj) {
        if (!(obj instanceof n)) {
            if (obj instanceof n70.k) {
                return ((n70.k) obj).f(this, j0.f45804a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        n nVar = (n) obj;
        Object objH = nVar.H(j0.f45804a, null, this.onCancellationRelease);
        if (objH == null) {
            return false;
        }
        nVar.P(objH);
        return true;
    }

    private final boolean w() {
        Object objC;
        m mVar = (m) f56822c.get(this);
        long andIncrement = f56823d.getAndIncrement(this);
        long j11 = andIncrement / ((long) l.f56836f);
        b bVar = b.f56830b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f56822c;
        loop0: while (true) {
            objC = k70.b.c(mVar, j11, bVar);
            if (c0.c(objC)) {
                break;
            }
            b0 b0VarB = c0.b(objC);
            while (true) {
                b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                if (b0Var.id >= b0VarB.id) {
                    break loop0;
                }
                if (!b0VarB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                    if (b0Var.p()) {
                        b0Var.n();
                    }
                } else if (b0VarB.p()) {
                    b0VarB.n();
                }
            }
        }
        m mVar2 = (m) c0.b(objC);
        mVar2.b();
        if (mVar2.id > j11) {
            return false;
        }
        int i11 = (int) (andIncrement % ((long) l.f56836f));
        Object andSet = mVar2.getF56837e().getAndSet(i11, l.f56832b);
        if (andSet != null) {
            if (andSet == l.f56835e) {
                return false;
            }
            return v(andSet);
        }
        int i12 = l.f56831a;
        for (int i13 = 0; i13 < i12; i13++) {
            if (mVar2.getF56837e().get(i11) == l.f56833c) {
                return true;
            }
        }
        return !h70.l.a(mVar2.getF56837e(), i11, l.f56832b, l.f56834d);
    }

    public final void a() {
        do {
            int andIncrement = f56826g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!w());
    }

    public final int b() {
        return Math.max(f56826g.get(this), 0);
    }

    public final Object c(Continuation<? super j0> continuation) {
        if (n() > 0) {
            return j0.f45804a;
        }
        Object objJ = j(continuation);
        return objJ == q30.b.f() ? objJ : j0.f45804a;
    }

    protected final void i(n<? super j0> waiter) {
        while (n() <= 0) {
            s.g(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (l((g3) waiter)) {
                return;
            }
        }
        waiter.M(j0.f45804a, this.onCancellationRelease);
    }

    public final boolean u() {
        while (true) {
            int i11 = f56826g.get(this);
            if (i11 > this.permits) {
                m();
            } else {
                if (i11 <= 0) {
                    return false;
                }
                if (f56826g.compareAndSet(this, i11, i11 - 1)) {
                    return true;
                }
            }
        }
    }
}
