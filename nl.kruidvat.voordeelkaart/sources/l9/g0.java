package l9;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.b2;
import f70.e2;
import h70.x;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l9.f0;
import l9.w;

/* JADX INFO: compiled from: PageFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0003#!\u001fB[\u0012(\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u0017*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0011R6\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010,0\u00178\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Ll9/g0;", "", "Key", "Value", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll9/x0;", "pagingSourceFactory", "initialKey", "Ll9/m0;", "config", "Ll9/a1;", "remoteMediator", "<init>", "(Lz30/l;Ljava/lang/Object;Ll9/m0;Ll9/a1;)V", "Ll30/j0;", "k", "()V", "Ll9/h0;", "Lf70/b2;", "job", "Ll9/b1;", "accessor", "Li70/g;", "Ll9/f0;", "j", "(Ll9/h0;Lf70/b2;Ll9/b1;)Li70/g;", "previousPagingSource", "h", "(Ll9/x0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "a", "Lz30/l;", "b", "Ljava/lang/Object;", "c", "Ll9/m0;", "Ll9/k;", "", "d", "Ll9/k;", "refreshEvents", "e", "retryEvents", "Ll9/n0;", "f", "Li70/g;", "i", "()Li70/g;", "flow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Continuation<? super x0<Key, Value>>, Object> pagingSourceFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Key initialKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m0 config;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k<Boolean> refreshEvents;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k<l30.j0> retryEvents;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<n0<Value>> flow;

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, d2 = {"Ll9/g0$a;", "", "Key", "Value", "Ll9/h0;", "snapshot", "Ll9/y0;", "state", "Lf70/b2;", "job", "<init>", "(Ll9/h0;Ll9/y0;Lf70/b2;)V", "a", "Ll9/h0;", "b", "()Ll9/h0;", "Ll9/y0;", "c", "()Ll9/y0;", "Lf70/b2;", "()Lf70/b2;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h0<Key, Value> snapshot;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final PagingState<Key, Value> state;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final b2 job;

        public a(h0<Key, Value> snapshot, PagingState<Key, Value> pagingState, b2 job) {
            kotlin.jvm.internal.s.i(snapshot, "snapshot");
            kotlin.jvm.internal.s.i(job, "job");
            this.snapshot = snapshot;
            this.state = pagingState;
            this.job = job;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b2 getJob() {
            return this.job;
        }

        public final h0<Key, Value> b() {
            return this.snapshot;
        }

        public final PagingState<Key, Value> c() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ll9/g0$b;", "", "Key", "Value", "Ll9/t;", "Ll9/h0;", "pageFetcherSnapshot", "<init>", "(Ll9/g0;Ll9/h0;)V", "Ll9/l1;", "viewportHint", "Ll30/j0;", "a", "(Ll9/l1;)V", "Ll9/h0;", "getPageFetcherSnapshot$paging_common", "()Ll9/h0;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b<Key, Value> implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h0<Key, Value> pageFetcherSnapshot;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0<Key, Value> f46562b;

        public b(g0 g0Var, h0<Key, Value> pageFetcherSnapshot) {
            kotlin.jvm.internal.s.i(pageFetcherSnapshot, "pageFetcherSnapshot");
            this.f46562b = g0Var;
            this.pageFetcherSnapshot = pageFetcherSnapshot;
        }

        @Override // l9.t
        public void a(l1 viewportHint) {
            kotlin.jvm.internal.s.i(viewportHint, "viewportHint");
            this.pageFetcherSnapshot.o(viewportHint);
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Ll9/g0$c;", "Ll9/j1;", "Ll9/k;", "Ll30/j0;", "retryEventBus", "<init>", "(Ll9/g0;Ll9/k;)V", "a", "()V", "b", "Ll9/k;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class c implements j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k<l30.j0> retryEventBus;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0<Key, Value> f46564b;

        public c(g0 g0Var, k<l30.j0> retryEventBus) {
            kotlin.jvm.internal.s.i(retryEventBus, "retryEventBus");
            this.f46564b = g0Var;
            this.retryEventBus = retryEventBus;
        }

        @Override // l9.j1
        public void a() {
            this.retryEventBus.b(l30.j0.f45804a);
        }

        @Override // l9.j1
        public void b() {
            this.f46564b.l();
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", l = {143}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Ll9/e1;", "Ll9/n0;", "Ll30/j0;", "<anonymous>", "(Ll9/e1;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<e1<n0<Value>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0<Key, Value> f46567c;

        /* JADX INFO: compiled from: PageFetcher.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal, R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super Boolean>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f46569b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b1<Key, Value> f46570c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b1<Key, Value> b1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46570c = b1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f46570c, continuation);
                aVar.f46569b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(i70.h<? super Boolean> hVar, Continuation<? super l30.j0> continuation) {
                return ((a) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                if (r1.emit(r7, r6) != r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
            
                return r0;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r6.f46568a
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    l30.v.b(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    java.lang.Object r1 = r6.f46569b
                    i70.h r1 = (i70.h) r1
                    l30.v.b(r7)
                    goto L3a
                L23:
                    l30.v.b(r7)
                    java.lang.Object r7 = r6.f46569b
                    r1 = r7
                    i70.h r1 = (i70.h) r1
                    l9.b1<Key, Value> r7 = r6.f46570c
                    if (r7 == 0) goto L3d
                    r6.f46569b = r1
                    r6.f46568a = r4
                    java.lang.Object r7 = r7.b(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    l9.a1$a r7 = (l9.a1.a) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    l9.a1$a r5 = l9.a1.a.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r4)
                    r6.f46569b = r2
                    r6.f46568a = r3
                    java.lang.Object r7 = r1.emit(r7, r6)
                    if (r7 != r0) goto L53
                L52:
                    return r0
                L53:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.g0.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator, R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Key", "Value", "Ll9/g0$a;", "previousGeneration", "", "triggerRemoteRefresh", "<anonymous>", "(Ll9/g0$a;Z)Ll9/g0$a;"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.q<a<Key, Value>, Boolean, Continuation<? super a<Key, Value>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f46571a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f46572b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f46573c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ boolean f46574d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b1<Key, Value> f46575e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ g0<Key, Value> f46576f;

            /* JADX INFO: compiled from: PageFetcher.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
                a(Object obj) {
                    super(0, obj, g0.class, "refresh", "refresh()V", 0);
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    m();
                    return l30.j0.f45804a;
                }

                public final void m() {
                    ((g0) this.receiver).l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(b1<Key, Value> b1Var, g0<Key, Value> g0Var, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f46575e = b1Var;
                this.f46576f = g0Var;
            }

            public final Object c(a<Key, Value> aVar, boolean z11, Continuation<? super a<Key, Value>> continuation) {
                b bVar = new b(this.f46575e, this.f46576f, continuation);
                bVar.f46573c = aVar;
                bVar.f46574d = z11;
                return bVar.invokeSuspend(l30.j0.f45804a);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
                return c((a) obj, bool.booleanValue(), (Continuation) obj2);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x008a A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 308
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.g0.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Ll9/f0;", "it", "Ll30/j0;", "<anonymous>", "(Ll9/f0;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f0<Value>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46577a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f46578b;

            c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0<Value> f0Var, Continuation<? super l30.j0> continuation) {
                return ((c) create(f0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(continuation);
                cVar.f46578b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f46577a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                f0 f0Var = (f0) this.f46578b;
                v0 v0Var = v0.f46990a;
                if (v0Var.a(2)) {
                    v0Var.b(2, "Sent " + f0Var, null);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: l9.g0$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final /* synthetic */ class C0675d implements i70.h, kotlin.jvm.internal.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e1<n0<Value>> f46579a;

            C0675d(e1<n0<Value>> e1Var) {
                this.f46579a = e1Var;
            }

            @Override // kotlin.jvm.internal.m
            public final l30.i<?> c() {
                return new kotlin.jvm.internal.p(2, this.f46579a, e1.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // i70.h
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public final Object emit(n0<Value> n0Var, Continuation<? super l30.j0> continuation) {
                Object objJ = this.f46579a.j(n0Var, continuation);
                return objJ == q30.b.f() ? objJ : l30.j0.f45804a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof i70.h) && (obj instanceof kotlin.jvm.internal.m)) {
                    return kotlin.jvm.internal.s.e(c(), ((kotlin.jvm.internal.m) obj).c());
                }
                return false;
            }

            public final int hashCode() {
                return c().hashCode();
            }
        }

        /* JADX INFO: compiled from: FlowExt.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        public static final class e extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super n0<Value>>, a<Key, Value>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f46581b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f46582c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g0 f46583d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b1 f46584e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Continuation continuation, g0 g0Var, b1 b1Var) {
                super(3, continuation);
                this.f46583d = g0Var;
                this.f46584e = b1Var;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(i70.h<? super n0<Value>> hVar, a<Key, Value> aVar, Continuation<? super l30.j0> continuation) {
                e eVar = new e(continuation, this.f46583d, this.f46584e);
                eVar.f46581b = hVar;
                eVar.f46582c = aVar;
                return eVar.invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f46580a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.h hVar = (i70.h) this.f46581b;
                    a aVar = (a) this.f46582c;
                    i70.g gVarP = i70.i.P(this.f46583d.j(aVar.b(), aVar.getJob(), this.f46584e), new c(null));
                    g0 g0Var = this.f46583d;
                    n0 n0Var = new n0(gVarP, new c(g0Var, g0Var.retryEvents), new b(this.f46583d, aVar.b()), null, 8, null);
                    this.f46580a = 1;
                    if (hVar.emit(n0Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a1<Key, Value> a1Var, g0<Key, Value> g0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f46567c = g0Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e1<n0<Value>> e1Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(e1Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(null, this.f46567c, continuation);
            dVar.f46566b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46565a;
            if (i11 == 0) {
                l30.v.b(obj);
                e1 e1Var = (e1) this.f46566b;
                i70.g gVarD = n.d(i70.i.A(n.c(i70.i.Q(((g0) this.f46567c).refreshEvents.a(), new a(null, null)), null, new b(null, this.f46567c, null))), new e(null, this.f46567c, null));
                C0675d c0675d = new C0675d(e1Var);
                this.f46565a = 1;
                if (gVarD.collect(c0675d, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", l = {212}, m = "generateNewPagingSource", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f46586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0<Key, Value> f46587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46588d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g0<Key, Value> g0Var, Continuation<? super e> continuation) {
            super(continuation);
            this.f46587c = g0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46586b = obj;
            this.f46588d |= Integer.MIN_VALUE;
            return this.f46587c.h(null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        f(Object obj) {
            super(0, obj, g0.class, "invalidate", "invalidate()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((g0) this.receiver).k();
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        g(Object obj) {
            super(0, obj, g0.class, "invalidate", "invalidate()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((g0) this.receiver).k();
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$injectRemoteEvents$1", f = "PageFetcher.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Ll9/e1;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Ll9/e1;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<e1<f0<Value>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b1<Key, Value> f46591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e0 f46593e;

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e1<f0<Value>> f46594a;

            a(e1<f0<Value>> e1Var) {
                this.f46594a = e1Var;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0<Value> f0Var, Continuation<? super l30.j0> continuation) {
                Object objJ = this.f46594a.j(f0Var, continuation);
                return objJ == q30.b.f() ? objJ : l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: FlowExt.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", l = {146}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Ll9/e1;", "Ll30/j0;", "<anonymous>", "(Ll9/e1;)V"}, k = 3, mv = {2, 0, 0})
        public static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<e1<f0<Value>>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46595a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f46596b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i70.g f46597c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i70.g f46598d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e0 f46599e;

            /* JADX INFO: compiled from: FlowExt.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", l = {R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n"}, d2 = {"T1", "T2", "t1", "t2", "Ll9/h;", "updateFrom", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            public static final class a extends kotlin.coroutines.jvm.internal.m implements z30.r<LoadStates, f0<Value>, l9.h, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f46600a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f46601b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f46602c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f46603d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ e1<f0<Value>> f46604e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ e0 f46605f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(e1 e1Var, Continuation continuation, e0 e0Var) {
                    super(4, continuation);
                    this.f46605f = e0Var;
                    this.f46604e = e1Var;
                }

                @Override // z30.r
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object f(LoadStates loadStates, f0<Value> f0Var, l9.h hVar, Continuation<? super l30.j0> continuation) {
                    a aVar = new a(this.f46604e, continuation, this.f46605f);
                    aVar.f46601b = loadStates;
                    aVar.f46602c = f0Var;
                    aVar.f46603d = hVar;
                    return aVar.invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f46600a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        Object obj2 = this.f46601b;
                        Object obj3 = this.f46602c;
                        l9.h hVar = (l9.h) this.f46603d;
                        e1<f0<Value>> e1Var = this.f46604e;
                        Object cVar = (f0) obj3;
                        LoadStates loadStates = (LoadStates) obj2;
                        if (hVar == l9.h.RECEIVER) {
                            cVar = new f0.c(this.f46605f.d(), loadStates);
                        } else if (cVar instanceof f0.b) {
                            f0.b bVar = (f0.b) cVar;
                            this.f46605f.b(bVar.getSourceLoadStates());
                            cVar = f0.b.e(bVar, null, null, 0, 0, bVar.getSourceLoadStates(), loadStates, 15, null);
                        } else if (cVar instanceof f0.a) {
                            this.f46605f.c(((f0.a) cVar).getLoadType(), w.NotLoading.INSTANCE.b());
                        } else {
                            if (!(cVar instanceof f0.c)) {
                                if (cVar instanceof f0.d) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            f0.c cVar2 = (f0.c) cVar;
                            this.f46605f.b(cVar2.getSource());
                            cVar = new f0.c(cVar2.getSource(), loadStates);
                        }
                        this.f46600a = 1;
                        if (e1Var.j(cVar, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: l9.g0$h$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", l = {132}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            public static final class C0676b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f46606a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ e1<f0<Value>> f46607b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ i70.g f46608c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ AtomicInteger f46609d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ k1 f46610e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ int f46611f;

                /* JADX INFO: renamed from: l9.g0$h$b$b$a */
                /* JADX INFO: compiled from: FlowExt.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class a<T> implements i70.h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ k1 f46612a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ int f46613b;

                    /* JADX INFO: renamed from: l9.g0$h$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                    static final class C0677a extends kotlin.coroutines.jvm.internal.d {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        /* synthetic */ Object f46614a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        int f46615b;

                        C0677a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.a
                        public final Object invokeSuspend(Object obj) {
                            this.f46614a = obj;
                            this.f46615b |= Integer.MIN_VALUE;
                            return a.this.emit(null, this);
                        }
                    }

                    public a(k1 k1Var, int i11) {
                        this.f46612a = k1Var;
                        this.f46613b = i11;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
                    
                        if (f70.i3.a(r0) == r1) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // i70.h
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof l9.g0.h.b.C0676b.a.C0677a
                            if (r0 == 0) goto L13
                            r0 = r7
                            l9.g0$h$b$b$a$a r0 = (l9.g0.h.b.C0676b.a.C0677a) r0
                            int r1 = r0.f46615b
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f46615b = r1
                            goto L18
                        L13:
                            l9.g0$h$b$b$a$a r0 = new l9.g0$h$b$b$a$a
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.f46614a
                            java.lang.Object r1 = q30.b.f()
                            int r2 = r0.f46615b
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            l30.v.b(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L34:
                            l30.v.b(r7)
                            goto L48
                        L38:
                            l30.v.b(r7)
                            l9.k1 r7 = r5.f46612a
                            int r2 = r5.f46613b
                            r0.f46615b = r4
                            java.lang.Object r6 = r7.a(r2, r6, r0)
                            if (r6 != r1) goto L48
                            goto L50
                        L48:
                            r0.f46615b = r3
                            java.lang.Object r6 = f70.i3.a(r0)
                            if (r6 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            l30.j0 r6 = l30.j0.f45804a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: l9.g0.h.b.C0676b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0676b(i70.g gVar, AtomicInteger atomicInteger, e1 e1Var, k1 k1Var, int i11, Continuation continuation) {
                    super(2, continuation);
                    this.f46608c = gVar;
                    this.f46609d = atomicInteger;
                    this.f46610e = k1Var;
                    this.f46611f = i11;
                    this.f46607b = e1Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0676b(this.f46608c, this.f46609d, this.f46607b, this.f46610e, this.f46611f, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0676b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    AtomicInteger atomicInteger;
                    Object objF = q30.b.f();
                    int i11 = this.f46606a;
                    try {
                        if (i11 == 0) {
                            l30.v.b(obj);
                            i70.g gVar = this.f46608c;
                            a aVar = new a(this.f46610e, this.f46611f);
                            this.f46606a = 1;
                            if (gVar.collect(aVar, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            l30.v.b(obj);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            x.a.a(this.f46607b, null, 1, null);
                        }
                        return l30.j0.f45804a;
                    } finally {
                        if (this.f46609d.decrementAndGet() == 0) {
                            x.a.a(this.f46607b, null, 1, null);
                        }
                    }
                }
            }

            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class c implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f70.a0 f46617a;

                public c(f70.a0 a0Var) {
                    this.f46617a = a0Var;
                }

                public final void a() {
                    b2.a.a(this.f46617a, null, 1, null);
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    a();
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(i70.g gVar, i70.g gVar2, Continuation continuation, e0 e0Var) {
                super(2, continuation);
                this.f46597c = gVar;
                this.f46598d = gVar2;
                this.f46599e = e0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(e1<f0<Value>> e1Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(e1Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f46597c, this.f46598d, continuation, this.f46599e);
                bVar.f46596b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f46595a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    e1 e1Var = (e1) this.f46596b;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    k1 k1Var = new k1(new a(e1Var, null, this.f46599e));
                    f70.a0 a0VarB = e2.b(null, 1, null);
                    int i12 = 0;
                    i70.g[] gVarArr = {this.f46597c, this.f46598d};
                    int i13 = 0;
                    while (i13 < 2) {
                        e1 e1Var2 = e1Var;
                        e1Var = e1Var2;
                        f70.k.d(e1Var, a0VarB, null, new C0676b(gVarArr[i13], atomicInteger, e1Var2, k1Var, i12, null), 2, null);
                        i13++;
                        atomicInteger = atomicInteger;
                        i12++;
                        k1Var = k1Var;
                    }
                    c cVar = new c(a0VarB);
                    this.f46595a = 1;
                    if (e1Var.D0(cVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b1<Key, Value> b1Var, h0<Key, Value> h0Var, e0 e0Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f46591c = b1Var;
            this.f46592d = h0Var;
            this.f46593e = e0Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e1<f0<Value>> e1Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(e1Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f46591c, this.f46592d, this.f46593e, continuation);
            hVar.f46590b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46589a;
            if (i11 == 0) {
                l30.v.b(obj);
                e1 e1Var = (e1) this.f46590b;
                i70.g gVarA = d1.a(new b(this.f46591c.getState(), this.f46592d.u(), null, this.f46593e));
                a aVar = new a(e1Var);
                this.f46589a = 1;
                if (gVarA.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g0(z30.l<? super Continuation<? super x0<Key, Value>>, ? extends Object> pagingSourceFactory, Key key, m0 config, a1<Key, Value> a1Var) {
        kotlin.jvm.internal.s.i(pagingSourceFactory, "pagingSourceFactory");
        kotlin.jvm.internal.s.i(config, "config");
        this.pagingSourceFactory = pagingSourceFactory;
        this.initialKey = key;
        this.config = config;
        this.refreshEvents = new k<>(null, 1, null);
        this.retryEvents = new k<>(null, 1, null);
        this.flow = d1.a(new d(a1Var, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(l9.x0<Key, Value> r5, kotlin.coroutines.Continuation<? super l9.x0<Key, Value>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof l9.g0.e
            if (r0 == 0) goto L13
            r0 = r6
            l9.g0$e r0 = (l9.g0.e) r0
            int r1 = r0.f46588d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46588d = r1
            goto L18
        L13:
            l9.g0$e r0 = new l9.g0$e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f46586b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46588d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f46585a
            l9.x0 r5 = (l9.x0) r5
            l30.v.b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r6)
            z30.l<kotlin.coroutines.Continuation<? super l9.x0<Key, Value>>, java.lang.Object> r6 = r4.pagingSourceFactory
            r0.f46585a = r5
            r0.f46588d = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            l9.x0 r6 = (l9.x0) r6
            boolean r0 = r6 instanceof l9.j
            if (r0 == 0) goto L55
            r0 = r6
            l9.j r0 = (l9.j) r0
            l9.m0 r1 = r4.config
            int r1 = r1.pageSize
            r0.a(r1)
        L55:
            if (r6 == r5) goto L8d
            l9.g0$f r0 = new l9.g0$f
            r0.<init>(r4)
            r6.i(r0)
            if (r5 == 0) goto L69
            l9.g0$g r0 = new l9.g0$g
            r0.<init>(r4)
            r5.j(r0)
        L69:
            if (r5 == 0) goto L6e
            r5.f()
        L6e:
            l9.v0 r5 = l9.v0.f46990a
            r0 = 3
            boolean r1 = r5.a(r0)
            if (r1 == 0) goto L8c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Generated new PagingSource "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 0
            r5.b(r0, r1, r2)
        L8c:
            return r6
        L8d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.g0.h(l9.x0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i70.g<f0<Value>> j(h0<Key, Value> h0Var, b2 b2Var, b1<Key, Value> b1Var) {
        return b1Var == null ? h0Var.u() : l9.f.a(b2Var, new h(b1Var, h0Var, new e0(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.refreshEvents.b(Boolean.FALSE);
    }

    public final i70.g<n0<Value>> i() {
        return this.flow;
    }

    public final void l() {
        this.refreshEvents.b(Boolean.TRUE);
    }
}
