package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B?\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Li70/t0;", "T", "Li70/h;", "collector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "action", "<init>", "(Li70/h;Lz30/p;)V", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li70/h;", "b", "Lz30/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h<T> collector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.p<h<? super T>, Continuation<? super l30.j0>, Object> action;

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {422, 426}, m = "onSubscription")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t0<T> f37010d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f37011e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t0<T> t0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f37010d = t0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37009c = obj;
            this.f37011e |= Integer.MIN_VALUE;
            return this.f37010d.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t0(h<? super T> hVar, z30.p<? super h<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        this.collector = hVar;
        this.action = pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (((i70.t0) r7).c(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j70.t] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof i70.t0.a
            if (r0 == 0) goto L13
            r0 = r7
            i70.t0$a r0 = (i70.t0.a) r0
            int r1 = r0.f37011e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37011e = r1
            goto L18
        L13:
            i70.t0$a r0 = new i70.t0$a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f37009c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37011e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r7)
            goto L79
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.f37008b
            j70.t r2 = (kotlin.C2364t) r2
            java.lang.Object r4 = r0.f37007a
            i70.t0 r4 = (i70.t0) r4
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L40
            goto L60
        L40:
            r7 = move-exception
            goto L7f
        L42:
            l30.v.b(r7)
            j70.t r2 = new j70.t
            i70.h<T> r7 = r6.collector
            p30.h r5 = r0.getContext()
            r2.<init>(r7, r5)
            z30.p<i70.h<? super T>, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r7 = r6.action     // Catch: java.lang.Throwable -> L40
            r0.f37007a = r6     // Catch: java.lang.Throwable -> L40
            r0.f37008b = r2     // Catch: java.lang.Throwable -> L40
            r0.f37011e = r4     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch: java.lang.Throwable -> L40
            if (r7 != r1) goto L5f
            goto L78
        L5f:
            r4 = r6
        L60:
            r2.releaseIntercepted()
            i70.h<T> r7 = r4.collector
            boolean r2 = r7 instanceof i70.t0
            if (r2 == 0) goto L7c
            i70.t0 r7 = (i70.t0) r7
            r2 = 0
            r0.f37007a = r2
            r0.f37008b = r2
            r0.f37011e = r3
            java.lang.Object r7 = r7.c(r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L7c:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L7f:
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.t0.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i70.h
    public Object emit(T t11, Continuation<? super l30.j0> continuation) {
        return this.collector.emit(t11, continuation);
    }
}
