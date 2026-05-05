package k70;

import com.adyen.threeds2.R;
import f70.k1;
import f70.z2;
import kotlin.Metadata;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0010\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001a"}, d2 = {"Lf70/k0;", "Lp30/h;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", "Ll30/j0;", "c", "(Lf70/k0;Lp30/h;Ljava/lang/Runnable;)V", "", "d", "(Lf70/k0;Lp30/h;)Z", "T", "Lkotlin/coroutines/Continuation;", "Ll30/u;", "result", "b", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "Lk70/h;", "e", "(Lk70/h;)Z", "Lk70/e0;", "a", "Lk70/e0;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f43386a = new e0("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f43387b = new e0("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x0067, DONT_GENERATE, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x003e, B:13:0x004c, B:15:0x0052, B:28:0x0091, B:18:0x0069, B:20:0x0079, B:25:0x0088, B:27:0x008e, B:33:0x009e, B:36:0x00a7, B:35:0x00a4, B:23:0x007f), top: B:45:0x003e, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void b(kotlin.coroutines.Continuation<? super T> r6, java.lang.Object r7) {
        /*
            boolean r0 = r6 instanceof k70.h
            if (r0 == 0) goto Lb2
            k70.h r6 = (k70.h) r6
            java.lang.Object r0 = f70.d0.b(r7)
            f70.k0 r1 = r6.dispatcher
            p30.h r2 = r6.getContext()
            boolean r1 = d(r1, r2)
            r2 = 1
            if (r1 == 0) goto L26
            r6._state = r0
            r6.resumeMode = r2
            f70.k0 r7 = r6.dispatcher
            p30.h r0 = r6.getContext()
            c(r7, r0, r6)
            goto Lac
        L26:
            f70.z2 r1 = f70.z2.f27578a
            f70.k1 r1 = r1.b()
            boolean r3 = r1.e2()
            if (r3 == 0) goto L3b
            r6._state = r0
            r6.resumeMode = r2
            r1.a2(r6)
            goto Lac
        L3b:
            r1.c2(r2)
            p30.h r3 = r6.getContext()     // Catch: java.lang.Throwable -> L67
            f70.b2$b r4 = f70.b2.INSTANCE     // Catch: java.lang.Throwable -> L67
            p30.h$b r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L67
            f70.b2 r3 = (f70.b2) r3     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L69
            boolean r4 = r3.e()     // Catch: java.lang.Throwable -> L67
            if (r4 != 0) goto L69
            java.util.concurrent.CancellationException r7 = r3.S()     // Catch: java.lang.Throwable -> L67
            r6.a(r0, r7)     // Catch: java.lang.Throwable -> L67
            l30.u$a r0 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = l30.v.a(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L67
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L67
            goto L91
        L67:
            r7 = move-exception
            goto La8
        L69:
            kotlin.coroutines.Continuation<T> r0 = r6.continuation     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = r6.countOrElement     // Catch: java.lang.Throwable -> L67
            p30.h r4 = r0.getContext()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = k70.l0.i(r4, r3)     // Catch: java.lang.Throwable -> L67
            k70.e0 r5 = k70.l0.f43397a     // Catch: java.lang.Throwable -> L67
            if (r3 == r5) goto L7e
            f70.e3 r0 = f70.i0.m(r0, r4, r3)     // Catch: java.lang.Throwable -> L67
            goto L7f
        L7e:
            r0 = 0
        L7f:
            kotlin.coroutines.Continuation<T> r5 = r6.continuation     // Catch: java.lang.Throwable -> L9b
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L9b
            l30.j0 r7 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8e
            boolean r7 = r0.h1()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L91
        L8e:
            k70.l0.f(r4, r3)     // Catch: java.lang.Throwable -> L67
        L91:
            boolean r7 = r1.h2()     // Catch: java.lang.Throwable -> L67
            if (r7 != 0) goto L91
        L97:
            r1.X1(r2)
            goto Lac
        L9b:
            r7 = move-exception
            if (r0 == 0) goto La4
            boolean r0 = r0.h1()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto La7
        La4:
            k70.l0.f(r4, r3)     // Catch: java.lang.Throwable -> L67
        La7:
            throw r7     // Catch: java.lang.Throwable -> L67
        La8:
            r6.g(r7)     // Catch: java.lang.Throwable -> Lad
            goto L97
        Lac:
            return
        Lad:
            r6 = move-exception
            r1.X1(r2)
            throw r6
        Lb2:
            r6.resumeWith(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k70.i.b(kotlin.coroutines.Continuation, java.lang.Object):void");
    }

    public static final void c(f70.k0 k0Var, p30.h hVar, Runnable runnable) {
        try {
            k0Var.R1(hVar, runnable);
        } catch (Throwable th2) {
            throw new DispatchException(th2, k0Var, hVar);
        }
    }

    public static final boolean d(f70.k0 k0Var, p30.h hVar) throws DispatchException {
        try {
            return k0Var.T1(hVar);
        } catch (Throwable th2) {
            throw new DispatchException(th2, k0Var, hVar);
        }
    }

    public static final boolean e(h<? super l30.j0> hVar) {
        l30.j0 j0Var = l30.j0.f45804a;
        k1 k1VarB = z2.f27578a.b();
        if (k1VarB.f2()) {
            return false;
        }
        if (k1VarB.e2()) {
            hVar._state = j0Var;
            hVar.resumeMode = 1;
            k1VarB.a2(hVar);
            return true;
        }
        k1VarB.c2(true);
        try {
            hVar.run();
            do {
            } while (k1VarB.h2());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }
}
