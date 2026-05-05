package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import p30.h;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "Ll30/j0;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly60/b;", "duration", "c", "e", "(J)J", "Lp30/h;", "Lf70/x0;", "d", "(Lp30/h;)Lf70/x0;", "delay", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: Delay.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.DelayKt", f = "Delay.kt", l = {160}, m = "awaitCancellation")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f27571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27572b;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27571a = obj;
            this.f27572b |= Integer.MIN_VALUE;
            return y0.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlin.coroutines.Continuation<?> r4) {
        /*
            boolean r0 = r4 instanceof f70.y0.a
            if (r0 == 0) goto L13
            r0 = r4
            f70.y0$a r0 = (f70.y0.a) r0
            int r1 = r0.f27572b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27572b = r1
            goto L18
        L13:
            f70.y0$a r0 = new f70.y0$a
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f27571a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f27572b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            l30.v.b(r4)
            goto L52
        L31:
            l30.v.b(r4)
            r0.f27572b = r3
            f70.p r4 = new f70.p
            kotlin.coroutines.Continuation r2 = q30.b.c(r0)
            r4.<init>(r2, r3)
            r4.B()
            java.lang.Object r4 = r4.u()
            java.lang.Object r2 = q30.b.f()
            if (r4 != r2) goto L4f
            kotlin.coroutines.jvm.internal.h.c(r0)
        L4f:
            if (r4 != r1) goto L52
            return r1
        L52:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f70.y0.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object b(long j11, Continuation<? super l30.j0> continuation) {
        if (j11 <= 0) {
            return l30.j0.f45804a;
        }
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        if (j11 < Long.MAX_VALUE) {
            d(pVar.getContext()).D0(j11, pVar);
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : l30.j0.f45804a;
    }

    public static final Object c(long j11, Continuation<? super l30.j0> continuation) {
        Object objB = b(e(j11), continuation);
        return objB == q30.b.f() ? objB : l30.j0.f45804a;
    }

    public static final x0 d(p30.h hVar) {
        h.b bVar = hVar.get(p30.e.INSTANCE);
        x0 x0Var = bVar instanceof x0 ? (x0) bVar : null;
        return x0Var == null ? u0.a() : x0Var;
    }

    public static final long e(long j11) {
        boolean zN = y60.b.N(j11);
        if (zN) {
            return y60.b.w(y60.b.O(j11, y60.d.D(999999L, y60.e.NANOSECONDS)));
        }
        if (zN) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }
}
