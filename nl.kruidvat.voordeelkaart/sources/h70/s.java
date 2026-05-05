package h70;

import com.adyen.threeds2.R;
import f70.i0;
import f70.o0;
import f70.q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0093\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016j\u0004\u0018\u0001`\u00182*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lh70/u;", "Lkotlin/Function0;", "Ll30/j0;", "block", "b", "(Lh70/u;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "Lf70/o0;", "Lp30/h;", "context", "", "capacity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lh70/w;", "f", "(Lf70/o0;Lp30/h;ILz30/p;)Lh70/w;", "Lh70/a;", "onBufferOverflow", "Lf70/q0;", "start", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "e", "(Lf70/o0;Lp30/h;ILh70/a;Lf70/q0;Lz30/l;Lz30/p;)Lh70/w;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: compiled from: Produce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {302}, m = "awaitClose")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f34730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f34731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f34732d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f34731c = obj;
            this.f34732d |= Integer.MIN_VALUE;
            return s.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<j0> f34733a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super j0> nVar) {
            this.f34733a = nVar;
        }

        public final void a(Throwable th2) {
            f70.n<j0> nVar = this.f34733a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(j0.f45804a));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(h70.u<?> r4, z30.a<l30.j0> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            boolean r0 = r6 instanceof h70.s.a
            if (r0 == 0) goto L13
            r0 = r6
            h70.s$a r0 = (h70.s.a) r0
            int r1 = r0.f34732d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f34732d = r1
            goto L18
        L13:
            h70.s$a r0 = new h70.s$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f34731c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f34732d
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f34730b
            r5 = r4
            z30.a r5 = (z30.a) r5
            java.lang.Object r4 = r0.f34729a
            h70.u r4 = (h70.u) r4
            l30.v.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r4 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            l30.v.b(r6)
            p30.h r6 = r0.getContext()
            f70.b2$b r2 = f70.b2.INSTANCE
            p30.h$b r6 = r6.get(r2)
            if (r6 != r4) goto L7f
            r0.f34729a = r4     // Catch: java.lang.Throwable -> L32
            r0.f34730b = r5     // Catch: java.lang.Throwable -> L32
            r0.f34732d = r3     // Catch: java.lang.Throwable -> L32
            f70.p r6 = new f70.p     // Catch: java.lang.Throwable -> L32
            kotlin.coroutines.Continuation r2 = q30.b.c(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.B()     // Catch: java.lang.Throwable -> L32
            h70.s$b r2 = new h70.s$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.l(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.u()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = q30.b.f()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.invoke()
            l30.j0 r4 = l30.j0.f45804a
            return r4
        L7b:
            r5.invoke()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.s.b(h70.u, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(u uVar, z30.a aVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = new z30.a() { // from class: h70.r
                @Override // z30.a
                public final Object invoke() {
                    return s.d();
                }
            };
        }
        return b(uVar, aVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d() {
        return j0.f45804a;
    }

    public static final <E> w<E> e(o0 o0Var, p30.h hVar, int i11, h70.a aVar, q0 q0Var, z30.l<? super Throwable, j0> lVar, z30.p<? super u<? super E>, ? super Continuation<? super j0>, ? extends Object> pVar) {
        t tVar = new t(i0.j(o0Var, hVar), j.b(i11, aVar, null, 4, null));
        if (lVar != null) {
            tVar.W0(lVar);
        }
        tVar.f1(q0Var, tVar, pVar);
        return tVar;
    }

    public static final <E> w<E> f(o0 o0Var, p30.h hVar, int i11, z30.p<? super u<? super E>, ? super Continuation<? super j0>, ? extends Object> pVar) {
        return e(o0Var, hVar, i11, h70.a.SUSPEND, q0.DEFAULT, null, pVar);
    }

    public static /* synthetic */ w g(o0 o0Var, p30.h hVar, int i11, h70.a aVar, q0 q0Var, z30.l lVar, z30.p pVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            aVar = h70.a.SUSPEND;
        }
        if ((i12 & 8) != 0) {
            q0Var = q0.DEFAULT;
        }
        if ((i12 & 16) != 0) {
            lVar = null;
        }
        z30.l lVar2 = lVar;
        return e(o0Var, hVar, i11, aVar, q0Var, lVar2, pVar);
    }

    public static /* synthetic */ w h(o0 o0Var, p30.h hVar, int i11, z30.p pVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return f(o0Var, hVar, i11, pVar);
    }
}
