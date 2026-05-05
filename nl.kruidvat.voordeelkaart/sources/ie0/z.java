package ie0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints;
import i70.r0;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateMap;
import zb0.p2;

/* JADX INFO: compiled from: LoyaltyUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0012J\u001a\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R&\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001d0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010(¨\u0006*"}, d2 = {"Lie0/z;", "", "Landroid/content/Context;", "context", "Lzb0/p2;", "loyaltyRepository", "Lna0/k;", "configurationsRepository", "<init>", "(Landroid/content/Context;Lzb0/p2;Lna0/k;)V", "", "campaign", "", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/loyalty/AccountLoyaltyPoints;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "f", "", "forced", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "b", "Lzb0/p2;", "Lna0/k;", "Li70/b0;", "Lie0/y;", "Li70/b0;", "_loyaltyState", "Li70/p0;", "e", "Li70/p0;", "()Li70/p0;", "loyaltyState", "Ll4/w;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "Ll4/w;", "pointsByCampaign", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p2 loyaltyRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<LoyaltyBalanceState> _loyaltyState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<LoyaltyBalanceState> loyaltyState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateMap<String, i70.b0<LoyaltyPoints>> pointsByCampaign;

    /* JADX INFO: compiled from: LoyaltyUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.LoyaltyUseCase", f = "LoyaltyUseCase.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "checkLoyaltyPoints", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f38365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f38366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f38368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f38369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f38370f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f38372h;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38370f = obj;
            this.f38372h |= Integer.MIN_VALUE;
            return z.this.a(false, this);
        }
    }

    /* JADX INFO: compiled from: LoyaltyUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.LoyaltyUseCase", f = "LoyaltyUseCase.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "fetchPointsBalances", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f38373a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38375c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38373a = obj;
            this.f38375c |= Integer.MIN_VALUE;
            return z.this.c(this);
        }
    }

    /* JADX INFO: compiled from: LoyaltyUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.LoyaltyUseCase", f = "LoyaltyUseCase.kt", l = {40}, m = "fetchPointsForCampaign", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38377b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f38379d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38377b = obj;
            this.f38379d |= Integer.MIN_VALUE;
            return z.this.d(null, this);
        }
    }

    /* JADX INFO: compiled from: LoyaltyUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.LoyaltyUseCase", f = "LoyaltyUseCase.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "refresh", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f38384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f38385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f38386g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f38388i;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38386g = obj;
            this.f38388i |= Integer.MIN_VALUE;
            return z.this.f(this);
        }
    }

    public z(Context context, p2 loyaltyRepository, na0.k configurationsRepository) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(loyaltyRepository, "loyaltyRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        this.context = context;
        this.loyaltyRepository = loyaltyRepository;
        this.configurationsRepository = configurationsRepository;
        i70.b0<LoyaltyBalanceState> b0VarA = r0.a(new LoyaltyBalanceState(0L, null, 3, null));
        this._loyaltyState = b0VarA;
        this.loyaltyState = i70.i.b(b0VarA);
        this.pointsByCampaign = C3837g5.h();
    }

    public static /* synthetic */ Object b(z zVar, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return zVar.a(z11, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r11, kotlin.coroutines.Continuation<? super l30.j0> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof ie0.z.a
            if (r0 == 0) goto L13
            r0 = r12
            ie0.z$a r0 = (ie0.z.a) r0
            int r1 = r0.f38372h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38372h = r1
            goto L18
        L13:
            ie0.z$a r0 = new ie0.z$a
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f38370f
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f38372h
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            long r0 = r0.f38368d
            l30.v.b(r12)
            goto L9e
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            l30.v.b(r12)
            nl.kruidvat.customer.app.core.KVApp$a r12 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.model.user.User r12 = r12.getUser()
            r2 = 0
            if (r12 == 0) goto L4d
            java.lang.Boolean r12 = r12.getLoyalty()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r3)
            boolean r12 = kotlin.jvm.internal.s.e(r12, r4)
            goto L4e
        L4d:
            r12 = r2
        L4e:
            if (r12 != 0) goto L53
            l30.j0 r11 = l30.j0.f45804a
            return r11
        L53:
            na0.k r12 = r10.configurationsRepository
            aa0.a r4 = aa0.a.LoyaltyPointsUpdateIntervalHybrisKey
            java.lang.String r12 = r12.d(r4)
            if (r12 == 0) goto L68
            java.lang.Integer r12 = x60.r.v(r12)
            if (r12 == 0) goto L68
            int r12 = r12.intValue()
            goto L6a
        L68:
            r12 = 300(0x12c, float:4.2E-43)
        L6a:
            long r4 = java.lang.System.currentTimeMillis()
            i70.b0<ie0.y> r6 = r10._loyaltyState
            java.lang.Object r6 = r6.getValue()
            ie0.y r6 = (ie0.LoyaltyBalanceState) r6
            long r6 = r6.getLastUpdate()
            long r6 = r4 - r6
            int r8 = r12 * 1000
            long r8 = (long) r8
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L84
            r2 = r3
        L84:
            if (r11 != 0) goto L88
            if (r2 == 0) goto Lb3
        L88:
            zb0.p2 r8 = r10.loyaltyRepository
            r0.f38365a = r11
            r0.f38366b = r12
            r0.f38368d = r4
            r0.f38369e = r6
            r0.f38367c = r2
            r0.f38372h = r3
            java.lang.Object r12 = r8.a(r0)
            if (r12 != r1) goto L9d
            return r1
        L9d:
            r0 = r4
        L9e:
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints r12 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints) r12
            i70.b0<ie0.y> r11 = r10._loyaltyState
        La2:
            java.lang.Object r2 = r11.getValue()
            r3 = r2
            ie0.y r3 = (ie0.LoyaltyBalanceState) r3
            ie0.y r3 = r3.a(r0, r12)
            boolean r2 = r11.d(r2, r3)
            if (r2 == 0) goto La2
        Lb3:
            l30.j0 r11 = l30.j0.f45804a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.z.a(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ie0.z.b
            if (r0 == 0) goto L13
            r0 = r6
            ie0.z$b r0 = (ie0.z.b) r0
            int r1 = r0.f38375c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38375c = r1
            goto L18
        L13:
            ie0.z$b r0 = new ie0.z$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f38373a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f38375c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)
            goto L61
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            l30.v.b(r6)
            nl.kruidvat.customer.app.core.KVApp$a r6 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.model.user.User r6 = r6.getUser()
            if (r6 == 0) goto L49
            java.lang.Boolean r6 = r6.getLoyalty()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r3)
            boolean r6 = kotlin.jvm.internal.s.e(r6, r2)
            goto L4a
        L49:
            r6 = 0
        L4a:
            if (r6 != 0) goto L56
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r6 = r5.pointsByCampaign
            r6.clear()
            java.util.List r6 = kotlin.collections.u.n()
            return r6
        L56:
            zb0.p2 r6 = r5.loyaltyRepository
            r0.f38375c = r3
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L61
            return r1
        L61:
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList r6 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList) r6
            if (r6 == 0) goto L6a
            java.util.List r6 = r6.getPointsBalances()
            goto L6b
        L6a:
            r6 = 0
        L6b:
            if (r6 != 0) goto L71
            java.util.List r6 = kotlin.collections.u.n()
        L71:
            java.util.Iterator r0 = r6.iterator()
        L75:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lad
            java.lang.Object r1 = r0.next()
            com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints r1 = (com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints) r1
            java.lang.String r2 = r1.getAccountId()
            if (r2 != 0) goto L88
            goto L75
        L88:
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints r3 = new com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints
            java.lang.Integer r4 = r1.getPointsBalance()
            com.ovolab.asw.consumer2.network.model.Price r1 = r1.getPointsAmount()
            r3.<init>(r4, r1)
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r1 = r5.pointsByCampaign
            java.lang.Object r1 = r1.get(r2)
            i70.b0 r1 = (i70.b0) r1
            if (r1 == 0) goto La3
            r1.setValue(r3)
            goto L75
        La3:
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r1 = r5.pointsByCampaign
            i70.b0 r3 = i70.r0.a(r3)
            r1.put(r2, r3)
            goto L75
        Lad:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.z.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.Integer> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ie0.z.c
            if (r0 == 0) goto L13
            r0 = r7
            ie0.z$c r0 = (ie0.z.c) r0
            int r1 = r0.f38379d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38379d = r1
            goto L18
        L13:
            ie0.z$c r0 = new ie0.z$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f38377b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f38379d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.f38376a
            java.lang.String r6 = (java.lang.String) r6
            l30.v.b(r7)
            goto L68
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            l30.v.b(r7)
            nl.kruidvat.customer.app.core.KVApp$a r7 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.model.user.User r7 = r7.getUser()
            if (r7 == 0) goto L4e
            java.lang.Boolean r7 = r7.getLoyalty()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r4)
            boolean r7 = kotlin.jvm.internal.s.e(r7, r2)
            goto L4f
        L4e:
            r7 = r3
        L4f:
            if (r7 != 0) goto L5b
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r6 = r5.pointsByCampaign
            r6.clear()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.b.d(r3)
            return r6
        L5b:
            zb0.p2 r7 = r5.loyaltyRepository
            r0.f38376a = r6
            r0.f38379d = r4
            java.lang.Object r7 = r7.b(r6, r0)
            if (r7 != r1) goto L68
            return r1
        L68:
            com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints r7 = (com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints) r7
            if (r7 == 0) goto L8d
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r0 = r5.pointsByCampaign
            java.lang.Object r0 = r0.get(r6)
            i70.b0 r0 = (i70.b0) r0
            if (r0 == 0) goto L7a
            r0.setValue(r7)
            goto L83
        L7a:
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r0 = r5.pointsByCampaign
            i70.b0 r1 = i70.r0.a(r7)
            r0.put(r6, r1)
        L83:
            java.lang.Integer r6 = r7.getPointsBalance()
            if (r6 == 0) goto L8d
            int r3 = r6.intValue()
        L8d:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.b.d(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.z.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i70.p0<LoyaltyBalanceState> e() {
        return this.loyaltyState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ie0.z.d
            if (r0 == 0) goto L13
            r0 = r10
            ie0.z$d r0 = (ie0.z.d) r0
            int r1 = r0.f38388i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38388i = r1
            goto L18
        L13:
            ie0.z$d r0 = new ie0.z$d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f38386g
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f38388i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L38
            int r2 = r0.f38384e
            java.lang.Object r5 = r0.f38383d
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.f38381b
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.f38380a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            l30.v.b(r10)
            goto L52
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L40:
            l30.v.b(r10)
            l4.w<java.lang.String, i70.b0<com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints>> r10 = r9.pointsByCampaign
            java.util.Set r10 = r10.keySet()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r2 = r10.iterator()
            r6 = r10
            r5 = r2
            r2 = r3
        L52:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L80
            java.lang.Object r10 = r5.next()
            r7 = r10
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f38380a = r8
            r0.f38381b = r5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.l.a(r10)
            r0.f38382c = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f38383d = r10
            r0.f38384e = r2
            r0.f38385f = r3
            r0.f38388i = r4
            java.lang.Object r10 = r9.d(r7, r0)
            if (r10 != r1) goto L52
            return r1
        L80:
            l30.j0 r10 = l30.j0.f45804a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.z.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
