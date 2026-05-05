package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u001aO\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\f\u0010\t\u001aD\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\r\u0010\t\u001aY\u0010\u0011\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u000e\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"T", "", "timeMillis", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "c", "(JLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly60/b;", "timeout", "d", "e", "U", "Lf70/b3;", "coroutine", "b", "(Lf70/b3;Lz30/p;)Ljava/lang/Object;", "time", "Lf70/x0;", "delay", "Lf70/b2;", "Lkotlinx/coroutines/TimeoutCancellationException;", "a", "(JLf70/x0;Lf70/b2;)Lkotlinx/coroutines/TimeoutCancellationException;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c3 {

    /* JADX INFO: compiled from: Timeout.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {102}, m = "withTimeoutOrNull")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f27467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f27469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f27470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f27471e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27470d = obj;
            this.f27471e |= Integer.MIN_VALUE;
            return c3.e(0L, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.coroutines.TimeoutCancellationException a(long r2, f70.x0 r4, f70.b2 r5) {
        /*
            boolean r0 = r4 instanceof f70.z0
            if (r0 == 0) goto L7
            f70.z0 r4 = (f70.z0) r4
            goto L8
        L7:
            r4 = 0
        L8:
            if (r4 == 0) goto L18
            y60.b$a r0 = y60.b.INSTANCE
            y60.e r0 = y60.e.MILLISECONDS
            long r0 = y60.d.D(r2, r0)
            java.lang.String r4 = r4.i0(r0)
            if (r4 != 0) goto L2e
        L18:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Timed out waiting for "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r2 = " ms"
            r4.append(r2)
            java.lang.String r4 = r4.toString()
        L2e:
            kotlinx.coroutines.TimeoutCancellationException r2 = new kotlinx.coroutines.TimeoutCancellationException
            r2.<init>(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f70.c3.a(long, f70.x0, f70.b2):kotlinx.coroutines.TimeoutCancellationException");
    }

    private static final <U, T extends U> Object b(b3<U, ? super T> b3Var, z30.p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar) {
        d2.h(b3Var, y0.d(b3Var.uCont.getContext()).b1(b3Var.time, b3Var, b3Var.getContext()));
        return l70.b.e(b3Var, b3Var, pVar);
    }

    public static final <T> Object c(long j11, z30.p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        if (j11 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new b3(j11, continuation), pVar);
        if (objB == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objB;
    }

    public static final <T> Object d(long j11, z30.p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        return c(y0.e(j11), pVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, f70.b3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object e(long r7, z30.p<? super f70.o0, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            boolean r0 = r10 instanceof f70.c3.a
            if (r0 == 0) goto L13
            r0 = r10
            f70.c3$a r0 = (f70.c3.a) r0
            int r1 = r0.f27471e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27471e = r1
            goto L18
        L13:
            f70.c3$a r0 = new f70.c3$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f27470d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f27471e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r7 = r0.f27469c
            kotlin.jvm.internal.n0 r7 = (kotlin.jvm.internal.n0) r7
            java.lang.Object r8 = r0.f27468b
            z30.p r8 = (z30.p) r8
            l30.v.b(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L32
            return r10
        L32:
            r8 = move-exception
            goto L6f
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            l30.v.b(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L46
            return r3
        L46:
            kotlin.jvm.internal.n0 r10 = new kotlin.jvm.internal.n0
            r10.<init>()
            r0.f27468b = r9     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f27469c = r10     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f27467a = r7     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f27471e = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            f70.b3 r2 = new f70.b3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r2.<init>(r7, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r10.f45123a = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            java.lang.Object r7 = b(r2, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            java.lang.Object r8 = q30.b.f()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            if (r7 != r8) goto L6b
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            goto L6b
        L68:
            r8 = move-exception
            r7 = r10
            goto L6f
        L6b:
            if (r7 != r1) goto L6e
            return r1
        L6e:
            return r7
        L6f:
            f70.b2 r9 = r8.coroutine
            T r7 = r7.f45123a
            if (r9 != r7) goto L76
            return r3
        L76:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f70.c3.e(long, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
