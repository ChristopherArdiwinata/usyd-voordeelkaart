package zb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsOverviewComponent;
import com.ovolab.aswgandalf.model.GandalfLayout;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.x0;
import i6.j;
import ie0.DigitalSavingsBalanceState;
import ie0.DigitalSavingsBalancesState;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2194c0;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jg;
import kotlin.pd;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u001aI\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Lzb0/s1;", "overviewUiState", "Lie0/p;", "campaignsState", "Lcom/ovolab/asw/consumer2/UserState;", "user", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "Lkotlin/Function1;", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "onOpen", "t", "(Lzb0/s1;Lie0/p;Lcom/ovolab/asw/consumer2/UserState;Lz30/a;Lz30/l;Lz3/q;I)V", "Lo4/m;", "modifier", "", "buttonText", "", "isVisible", "onToggleVisibility", "p", "(Lo4/m;Ljava/lang/String;ZLz30/a;Lz3/q;II)V", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "E", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "image", "n", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "isInactiveSectionVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r1 {

    /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreenKt$DigitalSavingsOverviewScreen$2$1$1$3$1$1$1$1", f = "DigitalSavingsOverviewScreen.kt", l = {173, 174}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f92829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v2.z0 f92830c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, v2.z0 z0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92829b = i11;
            this.f92830c = z0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92829b, this.f92830c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (kotlin.C2526c2.b(r3, 350.0f, null, r9, 2, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r9.f92828a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r10)
                goto L3e
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1a:
                l30.v.b(r10)
                goto L2d
            L1e:
                l30.v.b(r10)
                int r10 = r9.f92829b
                long r4 = (long) r10
                r9.f92828a = r3
                java.lang.Object r10 = f70.y0.b(r4, r9)
                if (r10 != r0) goto L2d
                goto L3d
            L2d:
                v2.z0 r3 = r9.f92830c
                r9.f92828a = r2
                r4 = 1135542272(0x43af0000, float:350.0)
                r5 = 0
                r7 = 2
                r8 = 0
                r6 = r9
                java.lang.Object r10 = kotlin.C2526c2.b(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L3e
            L3d:
                return r0
            L3e:
                l30.j0 r10 = l30.j0.f45804a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: zb0.r1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<x0.b<l6.s>, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f92831a;

        b(int i11) {
            this.f92831a = i11;
        }

        public final void a(x0.b<l6.s> keyframes) {
            kotlin.jvm.internal.s.i(keyframes, "$this$keyframes");
            keyframes.d(this.f92831a);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x0.b<l6.s> bVar) {
            a(bVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<x0.b<l6.s>, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f92832a;

        c(int i11) {
            this.f92832a = i11;
        }

        public final void a(x0.b<l6.s> keyframes) {
            kotlin.jvm.internal.s.i(keyframes, "$this$keyframes");
            keyframes.d(this.f92832a);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x0.b<l6.s> bVar) {
            a(bVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.q<InterfaceC2223m, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GandalfDigitalSavingsComponent f92833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DigitalSavingsBalancesState f92834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<GandalfDigitalSavingsComponent, l30.j0> f92835c;

        /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<String, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l<GandalfDigitalSavingsComponent, l30.j0> f92836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ GandalfDigitalSavingsComponent f92837b;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.l<? super GandalfDigitalSavingsComponent, l30.j0> lVar, GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent) {
                this.f92836a = lVar;
                this.f92837b = gandalfDigitalSavingsComponent;
            }

            public final void a(String it) {
                kotlin.jvm.internal.s.i(it, "it");
                this.f92836a.invoke(this.f92837b);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
                a(str);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent, DigitalSavingsBalancesState digitalSavingsBalancesState, z30.l<? super GandalfDigitalSavingsComponent, l30.j0> lVar) {
            this.f92833a = gandalfDigitalSavingsComponent;
            this.f92834b = digitalSavingsBalancesState;
            this.f92835c = lVar;
        }

        public final void a(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
            Object next;
            Integer fullCard;
            kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3804c0.m()) {
                C3804c0.q(-711436692, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsOverviewScreen.kt:204)");
            }
            GandalfDigitalSavings gandalfPageEntity = this.f92833a.getGandalfPageEntity();
            String accountId = gandalfPageEntity != null ? gandalfPageEntity.getAccountId() : null;
            if (accountId == null) {
                interfaceC3901q.Y(1253216813);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1253216814);
                GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent = this.f92833a;
                DigitalSavingsBalancesState digitalSavingsBalancesState = this.f92834b;
                z30.l<GandalfDigitalSavingsComponent, l30.j0> lVar = this.f92835c;
                Iterator<T> it = digitalSavingsBalancesState.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.s.e(((DigitalSavingsBalanceState) next).getCampaignId(), accountId)) {
                            break;
                        }
                    }
                }
                DigitalSavingsBalanceState digitalSavingsBalanceState = (DigitalSavingsBalanceState) next;
                if (digitalSavingsBalanceState == null) {
                    GandalfDigitalSavings gandalfPageEntity2 = gandalfDigitalSavingsComponent.getGandalfPageEntity();
                    digitalSavingsBalanceState = new DigitalSavingsBalanceState(accountId, 0, 0, (gandalfPageEntity2 == null || (fullCard = gandalfPageEntity2.getFullCard()) == null) ? 0 : fullCard.intValue());
                }
                boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(gandalfDigitalSavingsComponent);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(lVar, gandalfDigitalSavingsComponent);
                    interfaceC3901q.w(objE);
                }
                u.r(gandalfDigitalSavingsComponent, digitalSavingsBalanceState, true, (z30.l) objE, e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), interfaceC3901q, 24960, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2223m, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f92838a;

        public e(List list) {
            this.f92838a = list;
        }

        public final Object a(int i11) {
            this.f92838a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f92839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GandalfDigitalSavingsOverviewComponent f92840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f92842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DigitalSavingsBalancesState f92843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f92844f;

        public f(List list, GandalfDigitalSavingsOverviewComponent gandalfDigitalSavingsOverviewComponent, InterfaceC3848i2 interfaceC3848i2, int i11, DigitalSavingsBalancesState digitalSavingsBalancesState, z30.l lVar) {
            this.f92839a = list;
            this.f92840b = gandalfDigitalSavingsOverviewComponent;
            this.f92841c = interfaceC3848i2;
            this.f92842d = i11;
            this.f92843e = digitalSavingsBalancesState;
            this.f92844f = lVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent = (GandalfDigitalSavingsComponent) this.f92839a.get(i11);
            interfaceC3901q.Y(-67983109);
            boolean z11 = this.f92840b.layoutType() != GandalfLayout.DIGITAL_SAVINGS_OVERVIEW_INACTIVE || r1.u(this.f92841c);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new b(this.f92842d);
                interfaceC3901q.w(objE);
            }
            i2.x0 x0VarF = i2.l.f((z30.l) objE);
            e.Companion companion2 = o4.e.INSTANCE;
            AbstractC2194c0 abstractC2194c0M = C2188a0.m(x0VarF, companion2.l(), false, null, 12, null);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new c(this.f92842d);
                interfaceC3901q.w(objE2);
            }
            C2220l.f(z11, null, abstractC2194c0M, C2188a0.A(i2.l.f((z30.l) objE2), companion2.l(), false, null, 12, null), null, h4.m.e(-711436692, true, new d(gandalfDigitalSavingsComponent, this.f92843e, this.f92844f), interfaceC3901q, 54), interfaceC3901q, 200064, 18);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f92845a;

        static {
            int[] iArr = new int[GandalfLayout.values().length];
            try {
                iArr[GandalfLayout.DIGITAL_SAVINGS_OVERVIEW_ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GandalfLayout.DIGITAL_SAVINGS_OVERVIEW_HYBRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GandalfLayout.DIGITAL_SAVINGS_OVERVIEW_INACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f92845a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(DigitalSavingsOverviewUiState digitalSavingsOverviewUiState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1443984533, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsOverviewScreen.kt:134)");
            }
            DigitalSavingsOverviewEmptyUiState emptyState = digitalSavingsOverviewUiState.getEmptyState();
            if (emptyState == null) {
                interfaceC3901q.Y(-649145281);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-649145280);
                n(e3.r(e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), 0.0f, l6.i.j(96), 0.0f, 0.0f, 13, null), emptyState.getImage(), emptyState.getTitle(), emptyState.getDescription(), interfaceC3901q, 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(GandalfDigitalSavingsOverviewComponent gandalfDigitalSavingsOverviewComponent, final f70.o0 o0Var, final v2.z0 z0Var, final InterfaceC3848i2 interfaceC3848i2, final int i11, v2.f item, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-994438941, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsOverviewScreen.kt:150)");
            }
            List<GandalfDigitalSavingsComponent> gandalfNestedComponents = gandalfDigitalSavingsOverviewComponent.getGandalfNestedComponents();
            if (gandalfNestedComponents == null || gandalfNestedComponents.isEmpty()) {
                interfaceC3901q.Y(1347380191);
            } else {
                interfaceC3901q.Y(1354077927);
                int i13 = g.f92845a[gandalfDigitalSavingsOverviewComponent.layoutType().ordinal()];
                if (i13 == 1 || i13 == 2) {
                    interfaceC3901q.Y(1354254937);
                    E(e3.r(e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null), gandalfDigitalSavingsOverviewComponent.getTitle(), gandalfDigitalSavingsOverviewComponent.getContent(), interfaceC3901q, 6, 0);
                    interfaceC3901q.R();
                } else if (i13 != 3) {
                    interfaceC3901q.Y(2121945127);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(1354814487);
                    String buttonText = gandalfDigitalSavingsOverviewComponent.getButtonText();
                    if (buttonText == null) {
                        buttonText = "";
                    }
                    boolean zU = u(interfaceC3848i2);
                    o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
                    boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var);
                    Object objE = interfaceC3901q.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: zb0.o1
                            @Override // z30.a
                            public final Object invoke() {
                                return r1.C(o0Var, interfaceC3848i2, i11, z0Var);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    p(mVarP, buttonText, zU, (z30.a) objE, interfaceC3901q, 6, 0);
                    interfaceC3901q.R();
                }
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2, int i11, v2.z0 z0Var) {
        v(interfaceC3848i2, !u(interfaceC3848i2));
        if (u(interfaceC3848i2)) {
            f70.k.d(o0Var, null, null, new a(i11, z0Var, null), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(DigitalSavingsOverviewUiState digitalSavingsOverviewUiState, DigitalSavingsBalancesState digitalSavingsBalancesState, UserState userState, z30.a aVar, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        t(digitalSavingsOverviewUiState, digitalSavingsBalancesState, userState, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void E(o4.m mVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        o4.m mVar4;
        String str3;
        InterfaceC3901q interfaceC3901q3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(742877646);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(742877646, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewSection (DigitalSavingsOverviewScreen.kt:286)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar5);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String str4 = null;
            if (str == null || x60.r.q0(str)) {
                mVar4 = mVar5;
                str3 = null;
            } else {
                mVar4 = mVar5;
                str3 = str;
            }
            if (str3 == null) {
                interfaceC3901qJ.Y(-654635096);
                interfaceC3901qJ.R();
                interfaceC3901q3 = interfaceC3901qJ;
                mVar3 = mVar4;
            } else {
                interfaceC3901qJ.Y(-654635095);
                mVar3 = mVar4;
                C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(800), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
                interfaceC3901q3 = interfaceC3901qJ;
                interfaceC3901q3.R();
            }
            if (str2 != null && !x60.r.q0(str2)) {
                str4 = str2;
            }
            if (str4 == null) {
                interfaceC3901q3.Y(-654184449);
                interfaceC3901q3.R();
                interfaceC3901q2 = interfaceC3901q3;
            } else {
                interfaceC3901q3.Y(-654184448);
                interfaceC3901q2 = interfaceC3901q3;
                String str5 = str4;
                C3423nc.o(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.b(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.g(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.l(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.h1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r1.F(mVar3, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        E(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void n(o4.m mVar, final String str, final String str2, final String str3, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        String str4;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(587818511);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            str4 = str;
            i13 |= interfaceC3901qJ.X(str4) ? 32 : 16;
        } else {
            str4 = str;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(587818511, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsEmptyOverviewScreen (DigitalSavingsOverviewScreen.kt:327)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(16)), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3126q1.b(str4, x3.r(o4.m.INSTANCE, l6.i.j(64)), null, null, null, null, null, interfaceC3901qJ, ((i13 >> 3) & 14) | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q2 = interfaceC3901qJ;
            String str5 = str2 == null ? "" : str2;
            long jE = ce0.b.e();
            long jO = ce0.b.o();
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion2 = i6.j.INSTANCE;
            C3423nc.o(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jE, fontWeight, null, null, mVarB, null, ce0.b.j(), null, null, null, 0L, null, null, null, companion2.a(), 0, jO, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q2, 0, 0, 131070);
            String str6 = str3 == null ? "" : str3;
            long jA = ce0.b.a();
            long jK = ce0.b.k();
            C3423nc.o(str6, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jA, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, companion2.a(), 0, jK, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.p1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r1.o(mVar3, str, str2, str3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(o4.m mVar, String str, String str2, String str3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, str, str2, str3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void p(o4.m mVar, final String str, final boolean z11, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(422235352);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(422235352, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewInactiveSection (DigitalSavingsOverviewScreen.kt:236)");
            }
            j.f fVarE = t2.j.f70622a.e();
            o4.m mVarH = x3.h(mVar4, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarE, o4.e.INSTANCE.l(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            float fG = k00.a.g(32, interfaceC3901qJ, 6);
            long jG = v4.r1.INSTANCE.g();
            long jB = ce0.a.b();
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: zb0.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return r1.q((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3007e2.i(u5.w.d(mVar4, false, (z30.l) objE, 1, null), jG, 0L, jB, null, 0.0f, false, fG, 0.0f, 0.0f, null, false, null, aVar, h4.m.e(-520391986, true, new z30.q() { // from class: zb0.f1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return r1.r(str, z11, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 3120, (i13 & 7168) | 24576, 8052);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.g1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r1.s(mVar3, str, z11, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.g());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(String str, boolean z11, t3 KVButtonContainer, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVButtonContainer, "$this$KVButtonContainer");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-520391986, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewInactiveSection.<anonymous>.<anonymous> (DigitalSavingsOverviewScreen.kt:250)");
            }
            long jB = ce0.b.b();
            long jL = ce0.b.l();
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jB, new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.g(), null, null, null, 0L, null, null, null, 0, 0, jL, null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 131070);
            C3559x2.e(s5.d.c(z11 ? nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_up : nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_down, interfaceC3901q, 0), s5.f.b(z11 ? nl.kruidvat.voordeelkaart.R.string.accessibility_digital_savings_inactive_section_visible : nl.kruidvat.voordeelkaart.R.string.accessibility_digital_savings_inactive_section_hidden, interfaceC3901q, 0), null, ce0.a.u0(), interfaceC3901q, z4.c.f91912g | 3072, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(o4.m mVar, String str, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(mVar, str, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void t(final DigitalSavingsOverviewUiState overviewUiState, final DigitalSavingsBalancesState campaignsState, final UserState user, final z30.a<l30.j0> onBack, final z30.l<? super GandalfDigitalSavingsComponent, l30.j0> onOpen, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(overviewUiState, "overviewUiState");
        kotlin.jvm.internal.s.i(campaignsState, "campaignsState");
        kotlin.jvm.internal.s.i(user, "user");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onOpen, "onOpen");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-435452703);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(overviewUiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(campaignsState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(user) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onOpen) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i12 & 9363) != 9362, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-435452703, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen (DigitalSavingsOverviewScreen.kt:74)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(x3.f(o4.m.INSTANCE, 0.0f, 1, null), h4.m.e(710952976, true, new z30.p() { // from class: zb0.e1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r1.w(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, false, false, false, null, null, null, null, null, null, null, h4.m.e(-1741133143, true, new z30.r() { // from class: zb0.i1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return r1.x(user, overviewUiState, campaignsState, onOpen, interfaceC3848i2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 1572918, 805306368, 524220);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.j1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r1.D(overviewUiState, campaignsState, user, onBack, onOpen, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void v(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(710952976, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous> (DigitalSavingsOverviewScreen.kt:79)");
            }
            jg.b(false, false, true, null, null, aVar, interfaceC3901q, 384, 27);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(UserState userState, final DigitalSavingsOverviewUiState digitalSavingsOverviewUiState, final DigitalSavingsBalancesState digitalSavingsBalancesState, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        User user;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1741133143, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous> (DigitalSavingsOverviewScreen.kt:88)");
            }
            UserState.Result result = userState instanceof UserState.Result ? (UserState.Result) userState : null;
            if ((result == null || (user = result.getUser()) == null) ? false : kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.TRUE)) {
                interfaceC3901q.Y(222849588);
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
                    interfaceC3901q.w(objE);
                }
                final f70.o0 o0Var = (f70.o0) objE;
                final v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901q, 0, 3);
                j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
                o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                boolean zG = interfaceC3901q.G(digitalSavingsOverviewUiState) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0VarC) | interfaceC3901q.G(digitalSavingsBalancesState) | interfaceC3901q.X(lVar);
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == companion.a()) {
                    final int i12 = 100;
                    Object obj = new z30.l() { // from class: zb0.k1
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return r1.y(digitalSavingsOverviewUiState, o0Var, z0VarC, interfaceC3848i2, i12, digitalSavingsBalancesState, lVar, (v2.r0) obj2);
                        }
                    };
                    interfaceC3901q.w(obj);
                    objE2 = obj;
                }
                v2.e.d(mVarF, z0VarC, null, false, fVarR, null, null, false, null, (z30.l) objE2, interfaceC3901q, 24582, 492);
            } else {
                interfaceC3901q.Y(218776281);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(final DigitalSavingsOverviewUiState digitalSavingsOverviewUiState, final f70.o0 o0Var, final v2.z0 z0Var, final InterfaceC3848i2 interfaceC3848i2, final int i11, DigitalSavingsBalancesState digitalSavingsBalancesState, z30.l lVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (digitalSavingsOverviewUiState.getHasRedeemableCampaigns()) {
            final String title = digitalSavingsOverviewUiState.getTitle();
            if (title != null) {
                v2.r0.g(LazyColumn, null, null, h4.m.c(-2020288674, true, new z30.q() { // from class: zb0.l1
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return r1.z(title, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
            }
        } else {
            v2.r0.g(LazyColumn, null, null, h4.m.c(1443984533, true, new z30.q() { // from class: zb0.m1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return r1.A(digitalSavingsOverviewUiState, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        List<GandalfDigitalSavingsOverviewComponent> listD = digitalSavingsOverviewUiState.d();
        if (listD != null) {
            for (final GandalfDigitalSavingsOverviewComponent gandalfDigitalSavingsOverviewComponent : listD) {
                v2.r0.g(LazyColumn, null, null, h4.m.c(-994438941, true, new z30.q() { // from class: zb0.n1
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return r1.B(gandalfDigitalSavingsOverviewComponent, o0Var, z0Var, interfaceC3848i2, i11, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
                List<GandalfDigitalSavingsComponent> gandalfNestedComponents = gandalfDigitalSavingsOverviewComponent.getGandalfNestedComponents();
                if (gandalfNestedComponents == null) {
                    gandalfNestedComponents = kotlin.collections.u.n();
                }
                LazyColumn.c(gandalfNestedComponents.size(), null, new e(gandalfNestedComponents), h4.m.c(2039820996, true, new f(gandalfNestedComponents, gandalfDigitalSavingsOverviewComponent, interfaceC3848i2, i11, digitalSavingsBalancesState, lVar)));
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2020288674, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsOverviewScreen.kt:103)");
            }
            j.f fVarE = t2.j.f70622a.e();
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = e3.r(e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarE, o4.e.INSTANCE.l(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.e(), new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.j(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.o(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 131070);
            float f12 = 8;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kvclub_heart, interfaceC3901q, 6), null, e3.r(e3.r(companion, l6.i.j(f12), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), ce0.a.Q(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }
}
