package ic;

import bc.a;
import com.adyen.threeds2.R;
import hc.NetworkHeaders;
import hc.NetworkResponse;
import hc.q;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import t0.i;
import x60.r;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\tH\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\t*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u0006*\u00060\u0014j\u0002`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lhc/m$a;", "", "line", "b", "(Lhc/m$a;Ljava/lang/String;)Lhc/m$a;", "Lbc/a$b;", "Ll30/j0;", "a", "(Lbc/a$b;)V", "Lhc/q;", "Ljf0/e;", "e", "(Lhc/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhc/m;", "other", "d", "(Lhc/m;Lhc/m;)Lhc/m;", "Lhc/p;", "f", "(Lhc/p;)Lhc/q;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "c", "(Ljava/lang/AutoCloseable;)V", "coil-network-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.internal.UtilsKt", f = "utils.kt", l = {31}, m = "readBuffer")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f37311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f37312d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f37313e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f37314f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f37315g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37314f = obj;
            this.f37315g |= Integer.MIN_VALUE;
            return e.e(null, this);
        }
    }

    public static final void a(a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders.a b(NetworkHeaders.a aVar, String str) {
        int iN0 = r.n0(str, ':', 0, false, 6, null);
        if (iN0 == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iN0);
        s.h(strSubstring, "substring(...)");
        String string = r.m1(strSubstring).toString();
        String strSubstring2 = str.substring(iN0 + 1);
        s.h(strSubstring2, "substring(...)");
        aVar.a(string, strSubstring2);
        return aVar;
    }

    public static final void c(AutoCloseable autoCloseable) {
        try {
            i.a(autoCloseable);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders d(NetworkHeaders networkHeaders, NetworkHeaders networkHeaders2) {
        NetworkHeaders.a aVarD = networkHeaders.d();
        for (Map.Entry<String, List<String>> entry : networkHeaders2.b().entrySet()) {
            aVarD.d(entry.getKey(), entry.getValue());
        }
        return aVarD.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(hc.q r4, kotlin.coroutines.Continuation<? super jf0.e> r5) throws java.lang.Exception {
        /*
            boolean r0 = r5 instanceof ic.e.a
            if (r0 == 0) goto L13
            r0 = r5
            ic.e$a r0 = (ic.e.a) r0
            int r1 = r0.f37315g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37315g = r1
            goto L18
        L13:
            ic.e$a r0 = new ic.e$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f37314f
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37315g
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r4 = r0.f37312d
            jf0.e r4 = (jf0.e) r4
            java.lang.Object r1 = r0.f37311c
            hc.q r1 = (hc.q) r1
            java.lang.Object r1 = r0.f37310b
            java.lang.AutoCloseable r1 = (java.lang.AutoCloseable) r1
            java.lang.Object r0 = r0.f37309a
            hc.q r0 = (hc.q) r0
            l30.v.b(r5)     // Catch: java.lang.Throwable -> L39
            goto L69
        L39:
            r4 = move-exception
            goto L71
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L43:
            l30.v.b(r5)
            jf0.e r5 = new jf0.e     // Catch: java.lang.Throwable -> L6e
            r5.<init>()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r4)     // Catch: java.lang.Throwable -> L6e
            r0.f37309a = r2     // Catch: java.lang.Throwable -> L6e
            r0.f37310b = r4     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r4)     // Catch: java.lang.Throwable -> L6e
            r0.f37311c = r2     // Catch: java.lang.Throwable -> L6e
            r0.f37312d = r5     // Catch: java.lang.Throwable -> L6e
            r2 = 0
            r0.f37313e = r2     // Catch: java.lang.Throwable -> L6e
            r0.f37315g = r3     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = r4.p(r5, r0)     // Catch: java.lang.Throwable -> L6e
            if (r0 != r1) goto L67
            return r1
        L67:
            r1 = r4
            r4 = r5
        L69:
            r5 = 0
            x30.a.a(r1, r5)
            return r4
        L6e:
            r5 = move-exception
            r1 = r4
            r4 = r5
        L71:
            throw r4     // Catch: java.lang.Throwable -> L72
        L72:
            r5 = move-exception
            x30.a.a(r1, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.e.e(hc.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final q f(NetworkResponse networkResponse) {
        q body = networkResponse.getBody();
        if (body != null) {
            return body;
        }
        throw new IllegalStateException("body == null");
    }
}
