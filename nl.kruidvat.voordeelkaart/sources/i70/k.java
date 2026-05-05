package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"T", "Li70/h;", "Lh70/w;", "channel", "Ll30/j0;", "c", "(Li70/h;Lh70/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "consume", "d", "(Li70/h;Lh70/w;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li70/g;", "e", "(Lh70/w;)Li70/g;", "b", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class k {

    /* JADX INFO: compiled from: Channels.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f36893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f36894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f36895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f36896f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36895e = obj;
            this.f36896f |= Integer.MIN_VALUE;
            return k.d(null, null, false, this);
        }
    }

    public static final <T> g<T> b(h70.w<? extends T> wVar) {
        return new c(wVar, true, null, 0, null, 28, null);
    }

    public static final <T> Object c(h<? super T> hVar, h70.w<? extends T> wVar, Continuation<? super l30.j0> continuation) {
        Object objD = d(hVar, wVar, true, continuation);
        return objD == q30.b.f() ? objD : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object d(i70.h<? super T> r6, h70.w<? extends T> r7, boolean r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            boolean r0 = r9 instanceof i70.k.a
            if (r0 == 0) goto L13
            r0 = r9
            i70.k$a r0 = (i70.k.a) r0
            int r1 = r0.f36896f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36896f = r1
            goto L18
        L13:
            i70.k$a r0 = new i70.k$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f36895e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36896f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f36894d
            java.lang.Object r6 = r0.f36893c
            h70.i r6 = (h70.i) r6
            java.lang.Object r7 = r0.f36892b
            h70.w r7 = (h70.w) r7
            java.lang.Object r2 = r0.f36891a
            i70.h r2 = (i70.h) r2
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f36894d
            java.lang.Object r6 = r0.f36893c
            h70.i r6 = (h70.i) r6
            java.lang.Object r7 = r0.f36892b
            h70.w r7 = (h70.w) r7
            java.lang.Object r2 = r0.f36891a
            i70.h r2 = (i70.h) r2
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            l30.v.b(r9)
            i70.i.y(r6)
            h70.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f36891a = r6     // Catch: java.lang.Throwable -> L3c
            r0.f36892b = r7     // Catch: java.lang.Throwable -> L3c
            r0.f36893c = r9     // Catch: java.lang.Throwable -> L3c
            r0.f36894d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f36896f = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f36891a = r2     // Catch: java.lang.Throwable -> L3c
            r0.f36892b = r7     // Catch: java.lang.Throwable -> L3c
            r0.f36893c = r6     // Catch: java.lang.Throwable -> L3c
            r0.f36894d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f36896f = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            h70.n.a(r7, r6)
        L9a:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            h70.n.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.k.d(i70.h, h70.w, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> g<T> e(h70.w<? extends T> wVar) {
        return new c(wVar, false, null, 0, null, 28, null);
    }
}
