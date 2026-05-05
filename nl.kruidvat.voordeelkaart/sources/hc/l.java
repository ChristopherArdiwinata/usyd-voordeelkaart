package hc;

import ac.u;
import android.content.Context;
import bc.a;
import cc.SourceFetchResult;
import cc.j;
import coil3.network.HttpException;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import hc.NetworkHeaders;
import hc.l;
import java.io.IOException;
import jf0.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import lc.Options;
import sc.w;
import wb.h0;
import wb.s;

/* JADX INFO: compiled from: NetworkFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJB\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\u0014\u0010,\u001a\u00020(*\u00020+H\u0082@¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020(*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b2\u00103J#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lhc/l;", "Lcc/j;", "", "url", "Llc/m;", "options", "Ll30/m;", "Lhc/h;", "networkClient", "Lbc/a;", "diskCache", "Lhc/b;", "cacheStrategy", "Lhc/d;", "connectivityChecker", "<init>", "(Ljava/lang/String;Llc/m;Ll30/m;Ll30/m;Ll30/m;Lhc/d;)V", "Lbc/a$c;", "m", "()Lbc/a$c;", "snapshot", "Lhc/p;", "cacheResponse", "Lhc/n;", "networkRequest", "networkResponse", "r", "(Lbc/a$c;Lhc/p;Lhc/n;Lhc/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()Lhc/n;", "T", "request", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "h", "(Lhc/n;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lbc/a$c;)Lhc/p;", "Lac/u;", "n", "(Lbc/a$c;)Lac/u;", "Lhc/q;", "p", "(Lhc/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljf0/e;", "o", "(Ljf0/e;)Lac/u;", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentType", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "Llc/m;", "c", "Ll30/m;", "d", "e", "f", "Lhc/d;", "i", "()Ljava/lang/String;", "diskCacheKey", "Ljf0/k;", "j", "()Ljf0/k;", "fileSystem", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l implements cc.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m<h> networkClient;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m<bc.a> diskCache;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m<hc.b> cacheStrategy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final hc.d connectivityChecker;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"T", "Lhc/p;", "response", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    static final class b<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<NetworkResponse, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f34850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<NetworkResponse, Continuation<? super T>, Object> f34851c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.p<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f34851c = pVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super T> continuation) {
            return ((b) create(networkResponse, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f34851c, continuation);
            bVar.f34850b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.f34850b;
            Object objF = q30.b.f();
            int i11 = this.f34849a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            int code = networkResponse.getCode();
            if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
                throw new HttpException(networkResponse);
            }
            z30.p<NetworkResponse, Continuation<? super T>, Object> pVar = this.f34851c;
            this.f34850b = kotlin.coroutines.jvm.internal.l.a(networkResponse);
            this.f34849a = 1;
            Object objInvoke = pVar.invoke(networkResponse, this);
            return objInvoke == objF ? objF : objInvoke;
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius, R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated, 102}, m = "fetch")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f34853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f34854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f34855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f34856e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f34857f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f34859h;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f34857f = obj;
            this.f34859h |= Integer.MIN_VALUE;
            return l.this.a(this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", l = {104}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhc/p;", "response", "Lcc/o;", "<anonymous>", "(Lhc/p;)Lcc/o;"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f34861b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super SourceFetchResult> continuation) {
            return ((d) create(networkResponse, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = l.this.new d(continuation);
            dVar.f34861b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.f34861b;
            Object objF = q30.b.f();
            int i11 = this.f34860a;
            if (i11 == 0) {
                v.b(obj);
                l lVar = l.this;
                q qVarF = ic.e.f(networkResponse);
                this.f34861b = networkResponse;
                this.f34860a = 1;
                obj = lVar.p(qVarF, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            l lVar2 = l.this;
            return new SourceFetchResult((u) obj, lVar2.k(lVar2.url, networkResponse.getHeaders().c("Content-Type")), ac.h.NETWORK);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", f = "NetworkFetcher.kt", l = {76, R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhc/p;", "response", "Lcc/o;", "<anonymous>", "(Lhc/p;)Lcc/o;"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f34864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f34865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0<a.c> f34866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l f34867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n0<NetworkResponse> f34868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ NetworkRequest f34869g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n0<a.c> n0Var, l lVar, n0<NetworkResponse> n0Var2, NetworkRequest networkRequest, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f34866d = n0Var;
            this.f34867e = lVar;
            this.f34868f = n0Var2;
            this.f34869g = networkRequest;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super SourceFetchResult> continuation) {
            return ((e) create(networkResponse, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f34866d, this.f34867e, this.f34868f, this.f34869g, continuation);
            eVar.f34865c = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
        
            if (r12 == r0) goto L25;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v9, types: [T, hc.p] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: hc.l.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {245}, m = "toImageSource")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f34871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f34872c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f34874e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f34872c = obj;
            this.f34874e |= Integer.MIN_VALUE;
            return l.this.p(null, this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {138, 153}, m = "writeToDiskCache")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f34876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f34877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f34878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f34879e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f34880f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f34881g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f34882h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f34884j;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f34882h = obj;
            this.f34884j |= Integer.MIN_VALUE;
            return l.this.r(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(String str, Options options, l30.m<? extends h> mVar, l30.m<? extends bc.a> mVar2, l30.m<? extends hc.b> mVar3, hc.d dVar) {
        this.url = str;
        this.options = options;
        this.networkClient = mVar;
        this.diskCache = mVar2;
        this.cacheStrategy = mVar3;
        this.connectivityChecker = dVar;
    }

    private final <T> Object h(NetworkRequest networkRequest, z30.p<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        if (this.options.getNetworkCachePolicy().getReadEnabled()) {
            ic.f.a();
        }
        return this.networkClient.getValue().a(networkRequest, new b(pVar, null), continuation);
    }

    private final String i() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    private final jf0.k j() {
        jf0.k fileSystem;
        bc.a value = this.diskCache.getValue();
        return (value == null || (fileSystem = value.getFileSystem()) == null) ? this.options.getFileSystem() : fileSystem;
    }

    private final NetworkRequest l() {
        NetworkHeaders.a aVarD = hc.g.b(this.options).d();
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean z11 = this.options.getNetworkCachePolicy().getReadEnabled() && this.connectivityChecker.c();
        if (!z11 && readEnabled) {
            aVarD.c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z11 || readEnabled) {
            if (!z11 && !readEnabled) {
                aVarD.c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            aVarD.c("Cache-Control", "no-cache");
        } else {
            aVarD.c("Cache-Control", "no-cache, no-store");
        }
        return new NetworkRequest(this.url, hc.g.c(this.options), aVarD.b(), hc.g.a(this.options), this.options.getExtras());
    }

    private final a.c m() {
        bc.a value;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (value = this.diskCache.getValue()) == null) {
            return null;
        }
        return value.b(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u n(a.c cVar) {
        return ac.v.d(cVar.getData(), j(), i(), cVar, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u o(jf0.e eVar) {
        return ac.v.c(eVar, j(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(hc.q r5, kotlin.coroutines.Continuation<? super ac.u> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof hc.l.f
            if (r0 == 0) goto L13
            r0 = r6
            hc.l$f r0 = (hc.l.f) r0
            int r1 = r0.f34874e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f34874e = r1
            goto L18
        L13:
            hc.l$f r0 = new hc.l$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f34872c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f34874e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f34871b
            jf0.e r5 = (jf0.e) r5
            java.lang.Object r0 = r0.f34870a
            hc.q r0 = (hc.q) r0
            l30.v.b(r6)
            goto L53
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r6)
            jf0.e r6 = new jf0.e
            r6.<init>()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f34870a = r2
            r0.f34871b = r6
            r0.f34874e = r3
            java.lang.Object r5 = r5.p(r6, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            r5 = r6
        L53:
            ac.u r5 = r4.o(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hc.l.p(hc.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkResponse q(a.c cVar) throws Throwable {
        Throwable th2;
        NetworkResponse networkResponseA;
        try {
            jf0.g gVarC = z.c(j().p0(cVar.i()));
            try {
                networkResponseA = hc.a.f34822a.a(gVarC);
                if (gVarC != null) {
                    try {
                        gVarC.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } else {
                    th2 = null;
                }
            } catch (Throwable th4) {
                if (gVarC != null) {
                    try {
                        gVarC.close();
                    } catch (Throwable th5) {
                        l30.g.a(th4, th5);
                    }
                }
                th2 = th4;
                networkResponseA = null;
            }
            if (th2 == null) {
                return networkResponseA;
            }
            throw th2;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0140, code lost:
    
        if (r0.h1(r3, r4, r6) == r7) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(bc.a.c r11, hc.NetworkResponse r12, hc.NetworkRequest r13, hc.NetworkResponse r14, kotlin.coroutines.Continuation<? super bc.a.c> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hc.l.r(bc.a$c, hc.p, hc.n, hc.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017b A[Catch: Exception -> 0x01ae, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ae, blocks: (B:72:0x0177, B:74:0x017b), top: B:93:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bf  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, bc.a$c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, hc.p] */
    @Override // cc.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super cc.i> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hc.l.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String k(String url, String contentType) {
        String strB;
        if ((contentType == null || x60.r.V(contentType, "text/plain", false, 2, null)) && (strB = w.f68827a.b(url)) != null) {
            return strB;
        }
        if (contentType != null) {
            return x60.r.g1(contentType, ';', null, 2, null);
        }
        return null;
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lhc/l$a;", "Lcc/j$a;", "Lwb/h0;", "Lkotlin/Function0;", "Lhc/h;", "networkClient", "Lhc/b;", "cacheStrategy", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lhc/d;", "connectivityChecker", "<init>", "(Lz30/a;Lz30/a;Lz30/l;)V", "data", "", "g", "(Lwb/h0;)Z", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "e", "(Lwb/h0;Llc/m;Lwb/s;)Lcc/j;", "Ll30/m;", "a", "Ll30/m;", "networkClientLazy", "b", "cacheStrategyLazy", "Lic/b;", "c", "Lic/b;", "connectivityCheckerLazy", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l30.m<h> networkClientLazy;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final l30.m<hc.b> cacheStrategyLazy;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ic.b<Context, hc.d> connectivityCheckerLazy;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: hc.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NetworkFetcher.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0490a extends kotlin.jvm.internal.p implements z30.l<Context, hc.d> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0490a f34848b = new C0490a();

            C0490a() {
                super(1, hc.f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // z30.l
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final hc.d invoke(Context context) {
                return hc.f.a(context);
            }
        }

        public a(z30.a<? extends h> aVar, z30.a<? extends hc.b> aVar2, z30.l<? super Context, ? extends hc.d> lVar) {
            this.networkClientLazy = l30.n.b(aVar);
            this.cacheStrategyLazy = l30.n.b(aVar2);
            this.connectivityCheckerLazy = ic.c.a(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final hc.b d() {
            return hc.b.f34824b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final bc.a f(s sVar) {
            return sVar.a();
        }

        private final boolean g(h0 data) {
            return kotlin.jvm.internal.s.e(data.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String(), "http") || kotlin.jvm.internal.s.e(data.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String(), Constants.SCHEME);
        }

        @Override // cc.j.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public cc.j a(h0 data, Options options, final s imageLoader) {
            if (g(data)) {
                return new l(data.getData(), options, this.networkClientLazy, l30.n.b(new z30.a() { // from class: hc.j
                    @Override // z30.a
                    public final Object invoke() {
                        return l.a.f(imageLoader);
                    }
                }), this.cacheStrategyLazy, this.connectivityCheckerLazy.a(options.getContext()));
            }
            return null;
        }

        public /* synthetic */ a(z30.a aVar, z30.a aVar2, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i11 & 2) != 0 ? new z30.a() { // from class: hc.k
                @Override // z30.a
                public final Object invoke() {
                    return l.a.d();
                }
            } : aVar2, (i11 & 4) != 0 ? C0490a.f34848b : lVar);
        }
    }
}
