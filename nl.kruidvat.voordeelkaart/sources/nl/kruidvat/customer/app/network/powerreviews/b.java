package nl.kruidvat.customer.app.network.powerreviews;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import da0.r;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import i70.b0;
import i70.i;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import l9.PagingState;
import l9.x0;
import td0.PdpReviewUiModel;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0003!&\u001eB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u000f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0)8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/b;", "Lka0/a;", "Lnl/kruidvat/customer/app/network/powerreviews/a;", "config", "", "baseUrl", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/a;Ljava/lang/String;)V", "productCode", "", "pageIndex", "pageSize", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;", "l", "(Ljava/lang/String;Ljava/lang/Integer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "m", "k", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "()V", "Ll9/x0;", "Ltd0/a;", "h", "(Ljava/lang/String;)Ll9/x0;", "Lkotlin/Function1;", "Lnl/kruidvat/customer/app/network/powerreviews/b$d;", "update", "o", "(Lz30/l;)V", "b", "Lnl/kruidvat/customer/app/network/powerreviews/a;", "Lma0/b;", "c", "Ll30/m;", "i", "()Lma0/b;", "client", "d", "Ll9/x0;", "latestPagingSource", "Li70/b0;", "e", "Li70/b0;", "currentSearchParams", "f", "j", "()Li70/b0;", "latestReviewSearch", "Lf70/o0;", "g", "Lf70/o0;", "coroutineScope", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends ka0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f52915i = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PowerReviewConfig config;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m client;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private x0<Integer, PdpReviewUiModel> latestPagingSource;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b0<SearchParams> currentSearchParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b0<ReviewsResponse> latestReviewSearch;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController$1", f = "PowerReviewsDisplayController.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52922a;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController$1$1", f = "PowerReviewsDisplayController.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/b$d;", "it", "Ll30/j0;", "<anonymous>", "(Lnl/kruidvat/customer/app/network/powerreviews/b$d;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0823a extends kotlin.coroutines.jvm.internal.m implements p<SearchParams, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f52924a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f52925b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0823a(b bVar, Continuation<? super C0823a> continuation) {
                super(2, continuation);
                this.f52925b = bVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SearchParams searchParams, Continuation<? super j0> continuation) {
                return ((C0823a) create(searchParams, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0823a(this.f52925b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f52924a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                x0 x0Var = this.f52925b.latestPagingSource;
                if (x0Var != null) {
                    x0Var.f();
                }
                return j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52922a;
            if (i11 == 0) {
                v.b(obj);
                b0 b0Var = b.this.currentSearchParams;
                C0823a c0823a = new C0823a(b.this, null);
                this.f52922a = 1;
                if (i.j(b0Var, c0823a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.b$b, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/b$b;", "", "<init>", "()V", "Lnl/kruidvat/customer/app/network/powerreviews/b;", "a", "()Lnl/kruidvat/customer/app/network/powerreviews/b;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final b a() {
            return new b(PowerReviewConfig.INSTANCE.a(nl.kruidvat.customer.app.core.b.a()), null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/b$c;", "Ll9/x0;", "", "Ltd0/a;", "", "productCode", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/b;Ljava/lang/String;)V", "Ll9/x0$a;", "params", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;", "reviewsResponse", "Ll9/x0$b$b;", "k", "(Ll9/x0$a;Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;)Ll9/x0$b$b;", "Ll9/y0;", "state", "l", "(Ll9/y0;)Ljava/lang/Integer;", "Ll9/x0$b;", "h", "(Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class c extends x0<Integer, PdpReviewUiModel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String productCode;

        /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController$ReviewSearchPagingSource", f = "PowerReviewsDisplayController.kt", l = {129}, m = "load", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f52928a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f52929b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f52931d;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f52929b = obj;
                this.f52931d |= Integer.MIN_VALUE;
                return c.this.h(null, this);
            }
        }

        public c(String str) {
            this.productCode = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final l9.x0.b.C0692b<java.lang.Integer, td0.PdpReviewUiModel> k(l9.x0.a<java.lang.Integer> r8, nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse r9) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.b.c.k(l9.x0$a, nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse):l9.x0$b$b");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // l9.x0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(l9.x0.a<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super l9.x0.b<java.lang.Integer, td0.PdpReviewUiModel>> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof nl.kruidvat.customer.app.network.powerreviews.b.c.a
                if (r0 == 0) goto L13
                r0 = r8
                nl.kruidvat.customer.app.network.powerreviews.b$c$a r0 = (nl.kruidvat.customer.app.network.powerreviews.b.c.a) r0
                int r1 = r0.f52931d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f52931d = r1
                goto L18
            L13:
                nl.kruidvat.customer.app.network.powerreviews.b$c$a r0 = new nl.kruidvat.customer.app.network.powerreviews.b$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f52929b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f52931d
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r7 = r0.f52928a
                l9.x0$a r7 = (l9.x0.a) r7
                l30.v.b(r8)
                goto L51
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L35:
                l30.v.b(r8)
                nl.kruidvat.customer.app.network.powerreviews.b r8 = nl.kruidvat.customer.app.network.powerreviews.b.this
                java.lang.String r2 = r6.productCode
                java.lang.Object r4 = r7.a()
                java.lang.Integer r4 = (java.lang.Integer) r4
                int r5 = r7.getLoadSize()
                r0.f52928a = r7
                r0.f52931d = r3
                java.lang.Object r8 = nl.kruidvat.customer.app.network.powerreviews.b.f(r8, r2, r4, r5, r0)
                if (r8 != r1) goto L51
                return r1
            L51:
                nl.kruidvat.customer.app.network.powerreviews.b r8 = nl.kruidvat.customer.app.network.powerreviews.b.this
                i70.b0 r8 = r8.j()
                java.lang.Object r8 = r8.getValue()
                nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse r8 = (nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse) r8
                l9.x0$b$b r7 = r6.k(r7, r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.b.c.h(l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l9.x0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer e(PagingState<Integer, PdpReviewUiModel> state) {
            s.i(state, "state");
            return 0;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.b$d, reason: from toString */
    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\nJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/b$d;", "Landroid/os/Parcelable;", "", "searchTerm", "Lda0/r;", "sorting", "<init>", "(Ljava/lang/String;Lda0/r;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "(Ljava/lang/String;Lda0/r;)Lnl/kruidvat/customer/app/network/powerreviews/b$d;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "b", "Lda0/r;", "g", "()Lda0/r;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SearchParams implements Parcelable {
        public static final Parcelable.Creator<SearchParams> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f52932c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String searchTerm;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final r sorting;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.b$d$a */
        /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements Parcelable.Creator<SearchParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SearchParams createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new SearchParams(parcel.readString(), parcel.readInt() == 0 ? null : r.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchParams[] newArray(int i11) {
                return new SearchParams[i11];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SearchParams() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SearchParams e(SearchParams searchParams, String str, r rVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = searchParams.searchTerm;
            }
            if ((i11 & 2) != 0) {
                rVar = searchParams.sorting;
            }
            return searchParams.a(str, rVar);
        }

        public final SearchParams a(String searchTerm, r sorting) {
            return new SearchParams(searchTerm, sorting);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchParams)) {
                return false;
            }
            SearchParams searchParams = (SearchParams) other;
            return s.e(this.searchTerm, searchParams.searchTerm) && this.sorting == searchParams.sorting;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSearchTerm() {
            return this.searchTerm;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final r getSorting() {
            return this.sorting;
        }

        public int hashCode() {
            String str = this.searchTerm;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            r rVar = this.sorting;
            return iHashCode + (rVar != null ? rVar.hashCode() : 0);
        }

        public String toString() {
            return "SearchParams(searchTerm=" + this.searchTerm + ", sorting=" + this.sorting + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.searchTerm);
            r rVar = this.sorting;
            if (rVar == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(rVar.name());
            }
        }

        public SearchParams(String str, r rVar) {
            this.searchTerm = str;
            this.sorting = rVar;
        }

        public /* synthetic */ SearchParams(String str, r rVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? r.NEWEST : rVar);
        }
    }

    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController", f = "PowerReviewsDisplayController.kt", l = {41}, m = "getReviews", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f52936b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f52938d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52936b = obj;
            this.f52938d |= Integer.MIN_VALUE;
            return b.this.k(null, this);
        }
    }

    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController", f = "PowerReviewsDisplayController.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "getReviewsPage", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f52942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f52943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f52944f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f52946h;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52944f = obj;
            this.f52946h |= Integer.MIN_VALUE;
            return b.this.l(null, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: PowerReviewsDisplayController.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsDisplayController", f = "PowerReviewsDisplayController.kt", l = {170}, m = "loadReviewSearch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f52949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f52950d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f52952f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52950d = obj;
            this.f52952f |= Integer.MIN_VALUE;
            return b.this.m(null, null, 0, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(PowerReviewConfig powerReviewConfig, String baseUrl) {
        super(baseUrl);
        s.i(baseUrl, "baseUrl");
        this.config = powerReviewConfig;
        this.client = n.b(new z30.a() { // from class: ma0.a
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.network.powerreviews.b.g(this.f49682a);
            }
        });
        this.currentSearchParams = r0.a(new SearchParams(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
        this.latestReviewSearch = r0.a(null);
        o0 o0VarA = p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        k.d(o0VarA, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ma0.b g(b bVar) {
        return (ma0.b) bVar.a().b(ma0.b.class);
    }

    private final ma0.b i() {
        Object value = this.client.getValue();
        s.h(value, "getValue(...)");
        return (ma0.b) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r18, java.lang.Integer r19, int r20, kotlin.coroutines.Continuation<? super nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse> r21) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.b.l(java.lang.String, java.lang.Integer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.String r5, java.lang.Integer r6, int r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof nl.kruidvat.customer.app.network.powerreviews.b.g
            if (r0 == 0) goto L13
            r0 = r8
            nl.kruidvat.customer.app.network.powerreviews.b$g r0 = (nl.kruidvat.customer.app.network.powerreviews.b.g) r0
            int r1 = r0.f52952f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52952f = r1
            goto L18
        L13:
            nl.kruidvat.customer.app.network.powerreviews.b$g r0 = new nl.kruidvat.customer.app.network.powerreviews.b$g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f52950d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52952f
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f52948b
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.Object r5 = r0.f52947a
            java.lang.String r5 = (java.lang.String) r5
            l30.v.b(r8)
            goto L53
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r8)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f52947a = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f52948b = r8
            r0.f52949c = r7
            r0.f52952f = r3
            java.lang.Object r8 = r4.l(r5, r6, r7, r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse r8 = (nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse) r8
            i70.b0<nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse> r5 = r4.latestReviewSearch
            r5.setValue(r8)
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.b.m(java.lang.String, java.lang.Integer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final x0<Integer, PdpReviewUiModel> h(String productCode) {
        x0<Integer, PdpReviewUiModel> x0Var = this.latestPagingSource;
        if (x0Var != null) {
            if (x0Var.b()) {
                x0Var = null;
            }
            if (x0Var != null) {
                return x0Var;
            }
        }
        c cVar = new c(productCode);
        this.latestPagingSource = cVar;
        return cVar;
    }

    public final b0<ReviewsResponse> j() {
        return this.latestReviewSearch;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r13, kotlin.coroutines.Continuation<? super nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof nl.kruidvat.customer.app.network.powerreviews.b.e
            if (r0 == 0) goto L14
            r0 = r14
            nl.kruidvat.customer.app.network.powerreviews.b$e r0 = (nl.kruidvat.customer.app.network.powerreviews.b.e) r0
            int r1 = r0.f52938d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f52938d = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            nl.kruidvat.customer.app.network.powerreviews.b$e r0 = new nl.kruidvat.customer.app.network.powerreviews.b$e
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r8.f52936b
            java.lang.Object r0 = q30.b.f()
            int r1 = r8.f52938d
            r2 = 1
            r11 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r13 = r8.f52935a
            java.lang.String r13 = (java.lang.String) r13
            l30.v.b(r14)     // Catch: java.lang.Exception -> L99
            goto L8a
        L30:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L38:
            l30.v.b(r14)
            ma0.b r1 = r12.i()     // Catch: java.lang.Exception -> L99
            nl.kruidvat.customer.app.network.powerreviews.a r14 = r12.config     // Catch: java.lang.Exception -> L99
            if (r14 == 0) goto L49
            java.lang.String r14 = r14.getApiKey()     // Catch: java.lang.Exception -> L99
            r5 = r14
            goto L4a
        L49:
            r5 = r11
        L4a:
            nl.kruidvat.customer.app.network.powerreviews.a r14 = r12.config     // Catch: java.lang.Exception -> L99
            if (r14 == 0) goto L53
            java.lang.Integer r14 = r14.getMerchantId()     // Catch: java.lang.Exception -> L99
            goto L54
        L53:
            r14 = r11
        L54:
            nl.kruidvat.customer.app.network.powerreviews.a r3 = r12.config     // Catch: java.lang.Exception -> L99
            if (r3 == 0) goto L63
            nl.kruidvat.customer.app.network.powerreviews.a$b r3 = r3.getLocale()     // Catch: java.lang.Exception -> L99
            if (r3 == 0) goto L63
            java.lang.String r3 = r3.getCode()     // Catch: java.lang.Exception -> L99
            goto L64
        L63:
            r3 = r11
        L64:
            nl.kruidvat.customer.app.network.powerreviews.a r4 = r12.config     // Catch: java.lang.Exception -> L99
            if (r4 == 0) goto L74
            nl.kruidvat.customer.app.network.powerreviews.a$b r4 = r4.getPageLocale()     // Catch: java.lang.Exception -> L99
            if (r4 == 0) goto L74
            java.lang.String r4 = r4.getCode()     // Catch: java.lang.Exception -> L99
            r7 = r4
            goto L75
        L74:
            r7 = r11
        L75:
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r13)     // Catch: java.lang.Exception -> L99
            r8.f52935a = r4     // Catch: java.lang.Exception -> L99
            r8.f52938d = r2     // Catch: java.lang.Exception -> L99
            r6 = 0
            r9 = 16
            r10 = 0
            r4 = r13
            r2 = r14
            java.lang.Object r14 = ma0.b.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L99
            if (r14 != r0) goto L8a
            return r0
        L8a:
            gk0.y r14 = (gk0.y) r14     // Catch: java.lang.Exception -> L99
            boolean r13 = r14.g()     // Catch: java.lang.Exception -> L99
            if (r13 == 0) goto L99
            java.lang.Object r13 = r14.a()     // Catch: java.lang.Exception -> L99
            nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse r13 = (nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse) r13     // Catch: java.lang.Exception -> L99
            return r13
        L99:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.b.k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void n() {
        SearchParams value;
        b0<SearchParams> b0Var = this.currentSearchParams;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(null, null)));
    }

    public final void o(l<? super SearchParams, SearchParams> update) {
        SearchParams value;
        s.i(update, "update");
        b0<SearchParams> b0Var = this.currentSearchParams;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, update.invoke(value)));
    }

    public /* synthetic */ b(PowerReviewConfig powerReviewConfig, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(powerReviewConfig, (i11 & 2) != 0 ? "https://display.powerreviews.com" : str);
    }
}
