package ie0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfProductsAdditionalInformation;
import i70.r0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b\"\u0010(¨\u0006*"}, d2 = {"Lie0/u;", "", "Lna0/f;", "cartRepository", "Lie0/z;", "loyaltyUseCase", "<init>", "(Lna0/f;Lie0/z;)V", "", "stamps", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "pageEntity", "", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "productsInfo", "Ll30/j0;", "f", "(ILcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Ljava/util/List;)V", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "component", "e", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsOverviewComponent;", "digitalSavingsOverview", "Lcom/ovolab/asw/consumer2/network/model/loyalty/AccountLoyaltyPoints;", "campaigns", "d", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsOverviewComponent;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lna0/f;", "b", "Lie0/z;", "Li70/b0;", "Lie0/r;", "c", "Li70/b0;", "_campaigns", "Li70/g;", "Lie0/p;", "Li70/g;", "()Li70/g;", "digitalSavingsCampaignsBalanceState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z loyaltyUseCase;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<DigitalSavingsCampaigns> _campaigns;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<DigitalSavingsBalancesState> digitalSavingsCampaignsBalanceState;

    /* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.DigitalSavingsUseCase$digitalSavingsCampaignsBalanceState$1", f = "DigitalSavingsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lna0/h;", "cartState", "Lie0/r;", "campaignsState", "Lie0/p;", "<anonymous>", "(Lna0/h;Lie0/r;)Lie0/p;"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<na0.h, DigitalSavingsCampaigns, Continuation<? super DigitalSavingsBalancesState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f38331c;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(na0.h hVar, DigitalSavingsCampaigns digitalSavingsCampaigns, Continuation<? super DigitalSavingsBalancesState> continuation) {
            a aVar = new a(continuation);
            aVar.f38330b = hVar;
            aVar.f38331c = digitalSavingsCampaigns;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.u.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.DigitalSavingsUseCase", f = "DigitalSavingsUseCase.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "loadCampaign", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38335d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f38336e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f38338g;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38336e = obj;
            this.f38338g |= Integer.MIN_VALUE;
            return u.this.e(null, this);
        }
    }

    public u(na0.f cartRepository, z loyaltyUseCase) {
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        this.cartRepository = cartRepository;
        this.loyaltyUseCase = loyaltyUseCase;
        i70.b0<DigitalSavingsCampaigns> b0VarA = r0.a(new DigitalSavingsCampaigns(null, 1, null));
        this._campaigns = b0VarA;
        this.digitalSavingsCampaignsBalanceState = i70.i.m(cartRepository.M(), b0VarA, new a(null));
    }

    private final void f(int stamps, final GandalfDigitalSavings pageEntity, List<GandalfProductsAdditionalInformation> productsInfo) {
        DigitalSavingsCampaigns value;
        DigitalSavingsCampaigns digitalSavingsCampaigns;
        List<DigitalSavingsCampaign> arrayList;
        i70.b0<DigitalSavingsCampaigns> b0Var = this._campaigns;
        do {
            value = b0Var.getValue();
            digitalSavingsCampaigns = value;
            List<DigitalSavingsCampaign> listB = digitalSavingsCampaigns.b();
            if (listB == null || (arrayList = kotlin.collections.u.n1(listB)) == null) {
                arrayList = new ArrayList<>();
            }
            final z30.l lVar = new z30.l() { // from class: ie0.s
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(u.g(pageEntity, (DigitalSavingsCampaign) obj));
                }
            };
            arrayList.removeIf(new Predicate() { // from class: ie0.t
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return u.h(lVar, obj);
                }
            });
            arrayList.add(new DigitalSavingsCampaign(stamps, pageEntity, productsInfo));
        } while (!b0Var.d(value, digitalSavingsCampaigns.a(arrayList)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(GandalfDigitalSavings gandalfDigitalSavings, DigitalSavingsCampaign it) {
        kotlin.jvm.internal.s.i(it, "it");
        return kotlin.jvm.internal.s.e(it.getPage().getAccountId(), gandalfDigitalSavings.getAccountId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(z30.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public final i70.g<DigitalSavingsBalancesState> c() {
        return this.digitalSavingsCampaignsBalanceState;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(com.ovolab.aswgandalf.model.GandalfDigitalSavingsOverviewComponent r6, java.util.List<com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints> r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            r5 = this;
            java.util.List r6 = r6.getGandalfNestedComponents()
            if (r6 == 0) goto L60
            java.util.Iterator r6 = r6.iterator()
        La:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L60
            java.lang.Object r8 = r6.next()
            com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent r8 = (com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent) r8
            if (r8 == 0) goto La
            java.util.List r0 = r8.getGandalfProductsAdditionalInformation()
            if (r0 != 0) goto L1f
            goto La
        L1f:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r8 = r8.getGandalfPageEntity()
            if (r8 != 0) goto L26
            goto La
        L26:
            java.lang.String r1 = r8.getAccountId()
            if (r1 != 0) goto L2d
            goto La
        L2d:
            if (r7 == 0) goto L5b
            java.util.Iterator r2 = r7.iterator()
        L33:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints r4 = (com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints) r4
            java.lang.String r4 = r4.getAccountId()
            boolean r4 = kotlin.jvm.internal.s.e(r4, r1)
            if (r4 == 0) goto L33
            goto L4c
        L4b:
            r3 = 0
        L4c:
            com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints r3 = (com.ovolab.asw.consumer2.network.model.loyalty.AccountLoyaltyPoints) r3
            if (r3 == 0) goto L5b
            java.lang.Integer r1 = r3.getPointsBalance()
            if (r1 == 0) goto L5b
            int r1 = r1.intValue()
            goto L5c
        L5b:
            r1 = 0
        L5c:
            r5.f(r1, r8, r0)
            goto La
        L60:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.u.d(com.ovolab.aswgandalf.model.GandalfDigitalSavingsOverviewComponent, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ie0.u.b
            if (r0 == 0) goto L13
            r0 = r8
            ie0.u$b r0 = (ie0.u.b) r0
            int r1 = r0.f38338g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38338g = r1
            goto L18
        L13:
            ie0.u$b r0 = new ie0.u$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f38336e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f38338g
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r7 = r0.f38335d
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.f38334c
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r7 = (com.ovolab.aswgandalf.model.GandalfDigitalSavings) r7
            java.lang.Object r1 = r0.f38333b
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.f38332a
            com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent r0 = (com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent) r0
            l30.v.b(r8)
            goto L7d
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            l30.v.b(r8)
            if (r7 == 0) goto L89
            java.util.List r8 = r7.getGandalfProductsAdditionalInformation()
            if (r8 != 0) goto L4d
            goto L89
        L4d:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r2 = r7.getGandalfPageEntity()
            if (r2 != 0) goto L56
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L56:
            java.lang.String r4 = r2.getAccountId()
            if (r4 != 0) goto L5f
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L5f:
            ie0.z r5 = r6.loyaltyUseCase
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f38332a = r7
            r0.f38333b = r8
            r0.f38334c = r2
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r4)
            r0.f38335d = r7
            r0.f38338g = r3
            java.lang.Object r7 = r5.d(r4, r0)
            if (r7 != r1) goto L7a
            return r1
        L7a:
            r1 = r8
            r8 = r7
            r7 = r2
        L7d:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r6.f(r8, r7, r1)
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L89:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.u.e(com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
