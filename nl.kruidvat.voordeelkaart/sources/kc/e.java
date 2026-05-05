package kc;

import com.adyen.threeds2.R;
import hc.NetworkHeaders;
import hc.NetworkResponse;
import hc.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jf0.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import l30.s;
import ve0.d0;
import ve0.e0;
import ve0.u;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0082@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhc/n;", "Lve0/b0;", "h", "(Lhc/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhc/o;", "Ljf0/h;", "d", "(Lhc/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lve0/d0;", "Lhc/p;", "g", "(Lve0/d0;)Lhc/p;", "Lhc/m;", "Lve0/u;", "e", "(Lhc/m;)Lve0/u;", "f", "(Lve0/u;)Lhc/m;", "coil-network-okhttp"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", l = {39}, m = "readByteString")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f43889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f43890d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f43889c = obj;
            this.f43890d |= Integer.MIN_VALUE;
            return e.d(null, this);
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", l = {32}, m = "toRequest")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f43894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f43895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f43896f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f43895e = obj;
            this.f43896f |= Integer.MIN_VALUE;
            return e.h(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(hc.o r4, kotlin.coroutines.Continuation<? super jf0.h> r5) {
        /*
            boolean r0 = r5 instanceof kc.e.a
            if (r0 == 0) goto L13
            r0 = r5
            kc.e$a r0 = (kc.e.a) r0
            int r1 = r0.f43890d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43890d = r1
            goto L18
        L13:
            kc.e$a r0 = new kc.e$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f43889c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f43890d
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.f43888b
            jf0.e r4 = (jf0.e) r4
            java.lang.Object r0 = r0.f43887a
            hc.o r0 = (hc.o) r0
            l30.v.b(r5)
            goto L53
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            l30.v.b(r5)
            jf0.e r5 = new jf0.e
            r5.<init>()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r4)
            r0.f43887a = r2
            r0.f43888b = r5
            r0.f43890d = r3
            java.lang.Object r4 = r4.p(r5, r0)
            if (r4 != r1) goto L52
            return r1
        L52:
            r4 = r5
        L53:
            jf0.h r4 = r4.v0()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.e.d(hc.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final u e(NetworkHeaders networkHeaders) {
        u.a aVar = new u.a();
        for (Map.Entry<String, List<String>> entry : networkHeaders.b().entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                aVar.e(key, it.next());
            }
        }
        return aVar.f();
    }

    private static final NetworkHeaders f(u uVar) {
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        for (s<? extends String, ? extends String> sVar : uVar) {
            aVar.a(sVar.a(), sVar.b());
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkResponse g(d0 d0Var) {
        g source;
        int code = d0Var.getCode();
        long sentRequestAtMillis = d0Var.getSentRequestAtMillis();
        long receivedResponseAtMillis = d0Var.getReceivedResponseAtMillis();
        NetworkHeaders networkHeadersF = f(d0Var.getHeaders());
        e0 body = d0Var.getBody();
        return new NetworkResponse(code, sentRequestAtMillis, receivedResponseAtMillis, networkHeadersF, (body == null || (source = body.getSource()) == null) ? null : i.a(source), d0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(hc.NetworkRequest r6, kotlin.coroutines.Continuation<? super ve0.b0> r7) {
        /*
            boolean r0 = r7 instanceof kc.e.b
            if (r0 == 0) goto L13
            r0 = r7
            kc.e$b r0 = (kc.e.b) r0
            int r1 = r0.f43896f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43896f = r1
            goto L18
        L13:
            kc.e$b r0 = new kc.e$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f43895e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f43896f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r6 = r0.f43894d
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r1 = r0.f43893c
            ve0.b0$a r1 = (ve0.b0.a) r1
            java.lang.Object r2 = r0.f43892b
            ve0.b0$a r2 = (ve0.b0.a) r2
            java.lang.Object r0 = r0.f43891a
            hc.n r0 = (hc.NetworkRequest) r0
            l30.v.b(r7)
            goto L71
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            l30.v.b(r7)
            ve0.b0$a r7 = new ve0.b0$a
            r7.<init>()
            java.lang.String r2 = r6.getUrl()
            r7.k(r2)
            java.lang.String r2 = r6.getMethod()
            hc.o r5 = r6.getBody()
            if (r5 == 0) goto L81
            r0.f43891a = r6
            r0.f43892b = r7
            r0.f43893c = r7
            r0.f43894d = r2
            r0.f43896f = r4
            java.lang.Object r0 = d(r5, r0)
            if (r0 != r1) goto L6c
            return r1
        L6c:
            r1 = r7
            r7 = r0
            r0 = r6
            r6 = r2
            r2 = r1
        L71:
            jf0.h r7 = (jf0.h) r7
            if (r7 == 0) goto L7c
            ve0.c0$a r5 = ve0.c0.INSTANCE
            ve0.c0 r3 = ve0.c0.Companion.o(r5, r7, r3, r4, r3)
            goto L87
        L7c:
            r7 = r0
            r0 = r6
            r6 = r7
            r7 = r1
            goto L83
        L81:
            r0 = r2
            r2 = r7
        L83:
            r1 = r0
            r0 = r6
            r6 = r1
            r1 = r7
        L87:
            r1.f(r6, r3)
            hc.m r6 = r0.getHeaders()
            ve0.u r6 = e(r6)
            r2.e(r6)
            ve0.b0 r6 = r2.b()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.e.h(hc.n, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
