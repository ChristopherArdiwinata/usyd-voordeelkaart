package kc;

import com.adyen.threeds2.R;
import hc.NetworkRequest;
import hc.NetworkResponse;
import hc.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import ve0.e;
import z30.p;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, d2 = {"Lkc/a;", "Lhc/h;", "Lve0/e$a;", "callFactory", "c", "(Lve0/e$a;)Lve0/e$a;", "T", "Lhc/n;", "request", "Lkotlin/Function2;", "Lhc/p;", "Lkotlin/coroutines/Continuation;", "", "block", "e", "(Lve0/e$a;Lhc/n;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lve0/e$a;", "coil-network-okhttp"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e.a callFactory;

    /* JADX INFO: renamed from: kc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: utils.kt */
    @f(c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", f = "utils.kt", l = {24, 24, 25}, m = "executeRequest-impl")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0626a<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f43880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f43881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f43882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f43883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f43884h;

        C0626a(Continuation<? super C0626a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f43883g = obj;
            this.f43884h |= Integer.MIN_VALUE;
            return a.e(null, null, null, this);
        }
    }

    private /* synthetic */ a(e.a aVar) {
        this.callFactory = aVar;
    }

    public static final /* synthetic */ a b(e.a aVar) {
        return new a(aVar);
    }

    public static boolean d(e.a aVar, Object obj) {
        return (obj instanceof a) && s.e(aVar, ((a) obj).getCallFactory());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> java.lang.Object e(ve0.e.a r8, hc.NetworkRequest r9, z30.p<? super hc.NetworkResponse, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r10, kotlin.coroutines.Continuation<? super T> r11) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.a.e(ve0.e$a, hc.n, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static int f(e.a aVar) {
        return aVar.hashCode();
    }

    public static String g(e.a aVar) {
        return "CallFactoryNetworkClient(callFactory=" + aVar + ')';
    }

    @Override // hc.h
    public <T> Object a(NetworkRequest networkRequest, p<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        return e(this.callFactory, networkRequest, pVar, continuation);
    }

    public boolean equals(Object other) {
        return d(this.callFactory, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ e.a getCallFactory() {
        return this.callFactory;
    }

    public int hashCode() {
        return f(this.callFactory);
    }

    public String toString() {
        return g(this.callFactory);
    }

    public static e.a c(e.a aVar) {
        return aVar;
    }
}
