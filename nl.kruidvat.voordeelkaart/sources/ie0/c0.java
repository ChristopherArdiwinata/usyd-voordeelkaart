package ie0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import i70.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uc0.AccountOffersState;
import uc0.MyKVStateSuccess;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: compiled from: OffersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006'"}, d2 = {"Lie0/c0;", "", "Lna0/v;", "offersRepository", "Lie0/a;", "activateOfferUseCase", "Lie0/w;", "fetchOffersUseCase", "<init>", "(Lna0/v;Lie0/a;Lie0/w;)V", "", "Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "personalOffersComponents", "", "activatedOfferNumber", "Ll30/j0;", "f", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Ljava/lang/String;)V", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lna0/v;", "Lie0/a;", "Lie0/w;", "Li70/b0;", "Luc0/a;", "Li70/b0;", "_accountOffersState", "Li70/p0;", "e", "Li70/p0;", "()Li70/p0;", "accountOffersState", "Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.v offersRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ie0.a activateOfferUseCase;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final w fetchOffersUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<AccountOffersState> _accountOffersState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountOffersState> accountOffersState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<GandalfAccountPersonalOffersComponent> personalOffersComponents;

    /* JADX INFO: compiled from: OffersUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.OffersUseCase", f = "OffersUseCase.kt", l = {R.styleable.AppCompatTheme_ratingBarStyle, 101, 102}, m = "activateOffer", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f38001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38002c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f38004e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38002c = obj;
            this.f38004e |= Integer.MIN_VALUE;
            return c0.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: OffersUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.OffersUseCase", f = "OffersUseCase.kt", l = {R.styleable.AppCompatTheme_windowActionBar}, m = "clearCurrentSessionOffers", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f38005a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38007c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38005a = obj;
            this.f38007c |= Integer.MIN_VALUE;
            return c0.this.c(this);
        }
    }

    /* JADX INFO: compiled from: OffersUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.OffersUseCase", f = "OffersUseCase.kt", l = {33, 34, 38}, m = "getUserOffers", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f38012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f38013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f38014g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f38015h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f38016i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f38017j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f38019l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38017j = obj;
            this.f38019l |= Integer.MIN_VALUE;
            return c0.this.f(null, null, this);
        }
    }

    public c0(na0.v offersRepository, ie0.a activateOfferUseCase, w fetchOffersUseCase) {
        kotlin.jvm.internal.s.i(offersRepository, "offersRepository");
        kotlin.jvm.internal.s.i(activateOfferUseCase, "activateOfferUseCase");
        kotlin.jvm.internal.s.i(fetchOffersUseCase, "fetchOffersUseCase");
        this.offersRepository = offersRepository;
        this.activateOfferUseCase = activateOfferUseCase;
        this.fetchOffersUseCase = fetchOffersUseCase;
        i70.b0<AccountOffersState> b0VarA = r0.a(new AccountOffersState(null, null, null, null, 15, null));
        this._accountOffersState = b0VarA;
        this.accountOffersState = i70.i.b(b0VarA);
    }

    public static /* synthetic */ Object g(c0 c0Var, List list, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return c0Var.f(list, str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(uc0.e eVar, MyKvUserPersonalOffer it) {
        kotlin.jvm.internal.s.i(it, "it");
        return kotlin.jvm.internal.s.e(it.getComponentId(), ((MyKvUserPersonalOffer) ((MyKVStateSuccess) eVar).a()).getComponentId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c0, code lost:
    
        if (f(r15, r2, r0) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r14, kotlin.coroutines.Continuation<? super l30.j0> r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.c0.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ie0.c0.b
            if (r0 == 0) goto L14
            r0 = r10
            ie0.c0$b r0 = (ie0.c0.b) r0
            int r1 = r0.f38007c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f38007c = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            ie0.c0$b r0 = new ie0.c0$b
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f38005a
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f38007c
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            l30.v.b(r10)
            r1 = r9
            goto L47
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L34:
            l30.v.b(r10)
            r10 = r2
            java.util.List<com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent> r2 = r9.personalOffersComponents
            r4.f38007c = r10
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r9
            java.lang.Object r10 = g(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L47
            return r0
        L47:
            i70.b0<uc0.a> r10 = r1._accountOffersState
        L49:
            java.lang.Object r0 = r10.getValue()
            r2 = r0
            uc0.a r2 = (uc0.AccountOffersState) r2
            r7 = 11
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            uc0.a r2 = uc0.AccountOffersState.b(r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = r10.d(r0, r2)
            if (r0 == 0) goto L49
            l30.j0 r10 = l30.j0.f45804a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.c0.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(String offerId) {
        AccountOffersState value;
        AccountOffersState accountOffersState;
        List<String> listC;
        kotlin.jvm.internal.s.i(offerId, "offerId");
        i70.b0<AccountOffersState> b0Var = this._accountOffersState;
        do {
            value = b0Var.getValue();
            accountOffersState = value;
            listC = accountOffersState.c();
            if (listC == null) {
                listC = kotlin.collections.u.n();
            }
        } while (!b0Var.d(value, AccountOffersState.b(accountOffersState, null, kotlin.collections.u.M0(listC, offerId), null, null, 13, null)));
    }

    public final i70.p0<AccountOffersState> e() {
        return this.accountOffersState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r3 == r5) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
    
        if (r3 == r5) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0154, code lost:
    
        if (r8 != r5) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0154 -> B:56:0x0157). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.util.List<com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent> r38, java.lang.String r39, kotlin.coroutines.Continuation<? super l30.j0> r40) {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.c0.f(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
