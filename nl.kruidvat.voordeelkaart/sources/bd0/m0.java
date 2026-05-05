package bd0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.C1408o;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.ovolab.asw.consumer2.network.model.page.ComponentList;
import com.ovolab.asw.consumer2.network.model.page.PageAdapted;
import com.ovolab.asw.consumer2.network.model.page.Slot;
import com.ovolab.asw.consumer2.network.model.page.SlotList;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralContainerComponent;
import com.ovolab.aswgandalf.model.GandalfTitleComponent;
import f70.o0;
import i70.p0;
import i70.r0;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.model.Shop4NopType;
import x60.MatchGroup;

/* JADX INFO: compiled from: Shop4NopViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R#\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020+0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lbd0/m0;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "Lie0/l0;", "shop4NopOnlineProductsUseCase", "Lna0/j;", "componentsRepository", "Lna0/f;", "cartRepository", "<init>", "(Landroid/app/Application;Lie0/l0;Lna0/j;Lna0/f;)V", "", "components", "Ll30/j0;", "B", "(Ljava/lang/String;)V", "htmlString", "A", "(Ljava/lang/String;)Ljava/lang/String;", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "shop4NopType", "E", "(Lnl/kruidvat/customer/app/model/Shop4NopType;)V", "z", "()V", "c", "Landroid/app/Application;", "d", "Lie0/l0;", "C", "()Lie0/l0;", "e", "Lna0/j;", "Li70/g;", "Ll9/n0;", "Lie0/e0;", "f", "Li70/g;", "getOnlineFreeProductsPagingDataFlow", "()Li70/g;", "onlineFreeProductsPagingDataFlow", "Li70/b0;", "Lbd0/l0;", "g", "Li70/b0;", "_uiState", "Li70/p0;", "h", "Li70/p0;", m20.a.f49006c, "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ie0.l0 shop4NopOnlineProductsUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.j componentsRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<l9.n0<ProductUiState>> onlineFreeProductsPagingDataFlow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Shop4NopUiState> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p0<Shop4NopUiState> uiState;

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$1", f = "Shop4NopViewModel.kt", l = {37}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10235a;

        /* JADX INFO: renamed from: bd0.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Shop4NopViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$1$1", f = "Shop4NopViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0162a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10237a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f10238b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m0 f10239c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0162a(m0 m0Var, Continuation<? super C0162a> continuation) {
                super(2, continuation);
                this.f10239c = m0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C0162a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0162a c0162a = new C0162a(this.f10239c, continuation);
                c0162a.f10238b = obj;
                return c0162a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                LoyaltyInformation loyaltyInformation;
                String pointsBalance;
                Integer numV;
                User user = (User) this.f10238b;
                q30.b.f();
                if (this.f10237a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f10239c._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, Shop4NopUiState.b((Shop4NopUiState) value, null, null, null, null, (user == null || (loyaltyInformation = user.getLoyaltyInformation()) == null || (pointsBalance = loyaltyInformation.getPointsBalance()) == null || (numV = x60.r.v(pointsBalance)) == null) ? 0 : numV.intValue(), 0, null, 111, null)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f10235a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0162a c0162a = new C0162a(m0.this, null);
                this.f10235a = 1;
                if (i70.i.j(gVarA, c0162a, this) == objF) {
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

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$2", f = "Shop4NopViewModel.kt", l = {49}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ na0.f f10241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m0 f10242c;

        /* JADX INFO: compiled from: Shop4NopViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$2$1", f = "Shop4NopViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/h;", "cartState", "Ll30/j0;", "<anonymous>", "(Lna0/h;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<na0.h, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10243a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f10244b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m0 f10245c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m0 m0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10245c = m0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(na0.h hVar, Continuation<? super l30.j0> continuation) {
                return ((a) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10245c, continuation);
                aVar.f10244b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = r13.f10244b
                    na0.h r0 = (na0.h) r0
                    q30.b.f()
                    int r1 = r13.f10243a
                    if (r1 != 0) goto Lbf
                    l30.v.b(r14)
                    com.ovolab.asw.consumer2.network.model.cart.Cart r14 = r0.getCart()
                    r0 = 0
                    if (r14 == 0) goto L9b
                    java.util.List r14 = r14.getEntries()
                    if (r14 == 0) goto L9b
                    java.util.Iterator r14 = r14.iterator()
                    r2 = r0
                L21:
                    boolean r4 = r14.hasNext()
                    if (r4 == 0) goto L9a
                    java.lang.Object r4 = r14.next()
                    com.ovolab.asw.consumer2.network.model.order.OrderEntry r4 = (com.ovolab.asw.consumer2.network.model.order.OrderEntry) r4
                    com.ovolab.asw.consumer2.network.model.product.Product r5 = r4.getProduct()
                    r6 = 0
                    if (r5 == 0) goto L39
                    com.ovolab.asw.consumer2.network.model.product.TopPromotion r5 = r5.getTopPromotion()
                    goto L3a
                L39:
                    r5 = r6
                L3a:
                    r7 = 1
                    r8 = 0
                    if (r5 == 0) goto L4b
                    java.lang.Boolean r9 = r5.getShop4Nop()
                    java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
                    boolean r9 = kotlin.jvm.internal.s.e(r9, r10)
                    goto L4c
                L4b:
                    r9 = r8
                L4c:
                    if (r9 == 0) goto L87
                    java.lang.Integer r9 = r4.getQuantity()
                    if (r9 == 0) goto L59
                    int r9 = r9.intValue()
                    goto L5a
                L59:
                    r9 = r8
                L5a:
                    if (r9 <= 0) goto L87
                    java.util.List r4 = r4.getAppliedPromotions()
                    if (r4 == 0) goto L84
                    java.util.Iterator r4 = r4.iterator()
                L66:
                    boolean r9 = r4.hasNext()
                    if (r9 == 0) goto L82
                    java.lang.Object r9 = r4.next()
                    r10 = r9
                    com.ovolab.asw.consumer2.network.model.cart.CartPromotion r10 = (com.ovolab.asw.consumer2.network.model.cart.CartPromotion) r10
                    java.lang.Integer r10 = r10.getPromoNumber()
                    java.lang.Integer r11 = r5.getCode()
                    boolean r10 = kotlin.jvm.internal.s.e(r10, r11)
                    if (r10 == 0) goto L66
                    r6 = r9
                L82:
                    com.ovolab.asw.consumer2.network.model.cart.CartPromotion r6 = (com.ovolab.asw.consumer2.network.model.cart.CartPromotion) r6
                L84:
                    if (r6 == 0) goto L87
                    goto L88
                L87:
                    r7 = r8
                L88:
                    if (r7 == 0) goto L21
                    if (r5 == 0) goto L97
                    java.lang.Double r4 = r5.getPointsForRedemption()
                    if (r4 == 0) goto L97
                    double r4 = r4.doubleValue()
                    goto L98
                L97:
                    r4 = r0
                L98:
                    double r2 = r2 + r4
                    goto L21
                L9a:
                    r0 = r2
                L9b:
                    bd0.m0 r14 = r13.f10245c
                    i70.b0 r14 = bd0.m0.y(r14)
                La1:
                    java.lang.Object r2 = r14.getValue()
                    r3 = r2
                    bd0.l0 r3 = (bd0.Shop4NopUiState) r3
                    int r9 = (int) r0
                    r11 = 95
                    r12 = 0
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    r8 = 0
                    r10 = 0
                    bd0.l0 r3 = bd0.Shop4NopUiState.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    boolean r2 = r14.d(r2, r3)
                    if (r2 == 0) goto La1
                    l30.j0 r14 = l30.j0.f45804a
                    return r14
                Lbf:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: bd0.m0.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(na0.f fVar, m0 m0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10241b = fVar;
            this.f10242c = m0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f10241b, this.f10242c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f10240a;
            if (i11 == 0) {
                l30.v.b(obj);
                p0<na0.h> p0VarM = this.f10241b.M();
                a aVar = new a(this.f10242c, null);
                this.f10240a = 1;
                if (i70.i.j(p0VarM, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$3", f = "Shop4NopViewModel.kt", l = {76}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f10247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10249d;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            m0 m0Var;
            Object value;
            Shop4NopUiState shop4NopUiState;
            Object objF = q30.b.f();
            int i11 = this.f10249d;
            if (i11 == 0) {
                l30.v.b(obj);
                String str = (String) KVApp.INSTANCE.get().E(aa0.a.Shop4NopOnlineTitleWithSubtitleComponent);
                if (str != null) {
                    m0 m0Var2 = m0.this;
                    na0.j jVar = m0Var2.componentsRepository;
                    this.f10246a = m0Var2;
                    this.f10247b = kotlin.coroutines.jvm.internal.l.a(str);
                    this.f10248c = 0;
                    this.f10249d = 1;
                    obj = jVar.a(str, this);
                    if (obj == objF) {
                        return objF;
                    }
                    m0Var = m0Var2;
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m0Var = (m0) this.f10246a;
            l30.v.b(obj);
            Component component = (Component) obj;
            if (component != null) {
                TitleWithRollUpComponent titleWithRollUpComponent = component instanceof TitleWithRollUpComponent ? (TitleWithRollUpComponent) component : null;
                if (titleWithRollUpComponent != null) {
                    i70.b0 b0Var = m0Var._uiState;
                    do {
                        value = b0Var.getValue();
                        shop4NopUiState = (Shop4NopUiState) value;
                    } while (!b0Var.d(value, Shop4NopUiState.b(shop4NopUiState, null, Shop4NopTabState.b(shop4NopUiState.getOnlineTab(), titleWithRollUpComponent.getTitle(), titleWithRollUpComponent.getPlainText(), null, 4, null), null, null, 0, 0, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$4", f = "Shop4NopViewModel.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f10252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10254d;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            m0 m0Var;
            Object value;
            Shop4NopUiState shop4NopUiState;
            Object objF = q30.b.f();
            int i11 = this.f10254d;
            if (i11 == 0) {
                l30.v.b(obj);
                String str = (String) KVApp.INSTANCE.get().E(aa0.a.Shop4NopOnlineProductsLinkComponent);
                if (str != null) {
                    m0 m0Var2 = m0.this;
                    na0.j jVar = m0Var2.componentsRepository;
                    this.f10251a = m0Var2;
                    this.f10252b = kotlin.coroutines.jvm.internal.l.a(str);
                    this.f10253c = 0;
                    this.f10254d = 1;
                    obj = jVar.a(str, this);
                    if (obj == objF) {
                        return objF;
                    }
                    m0Var = m0Var2;
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m0Var = (m0) this.f10251a;
            l30.v.b(obj);
            Component component = (Component) obj;
            if (component != null) {
                GandalfCMSParagraphComponent gandalfCMSParagraphComponent = component instanceof GandalfCMSParagraphComponent ? (GandalfCMSParagraphComponent) component : null;
                if (gandalfCMSParagraphComponent != null) {
                    i70.b0 b0Var = m0Var._uiState;
                    do {
                        value = b0Var.getValue();
                        shop4NopUiState = (Shop4NopUiState) value;
                    } while (!b0Var.d(value, Shop4NopUiState.b(shop4NopUiState, null, Shop4NopTabState.b(shop4NopUiState.getOnlineTab(), null, null, gandalfCMSParagraphComponent.getContent(), 3, null), null, null, 0, 0, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$5", f = "Shop4NopViewModel.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10258c;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF;
            Object value;
            List<Slot> contentSlot;
            List<Component> component;
            Object value2;
            Shop4NopUiState shop4NopUiState;
            List<Component> component2;
            List<Component> component3;
            Object value3;
            Shop4NopUiState shop4NopUiState2;
            ComponentList components;
            List<Component> component4;
            Object value4;
            Shop4NopUiState shop4NopUiState3;
            Object objF2 = q30.b.f();
            int i11 = this.f10258c;
            if (i11 == 0) {
                l30.v.b(obj);
                String str = (String) KVApp.INSTANCE.get().E(aa0.a.Shop4NopOfflineProductsPageId);
                if (str != null) {
                    na0.j jVar = m0.this.componentsRepository;
                    this.f10256a = kotlin.coroutines.jvm.internal.l.a(str);
                    this.f10257b = 0;
                    this.f10258c = 1;
                    objF = jVar.f(str, this);
                    if (objF == objF2) {
                        return objF2;
                    }
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            objF = obj;
            PageAdapted pageAdapted = (PageAdapted) objF;
            if (pageAdapted != null) {
                m0 m0Var = m0.this;
                KVApp.Companion companion = KVApp.INSTANCE;
                KVApp kVApp = companion.get();
                aa0.a aVar = aa0.a.Shop4NopOfflineProductsSlotsPositions;
                String strD = kVApp.D("titleAndTiles", aVar);
                String strD2 = companion.get().D(OTUXParamsKeys.OT_UX_DESCRIPTION, aVar);
                String strD3 = companion.get().D("bottomLink", aVar);
                i70.b0 b0Var = m0Var._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, Shop4NopUiState.b((Shop4NopUiState) value, null, null, null, kotlin.collections.u.n(), 0, 0, null, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
                SlotList contentSlots = pageAdapted.getContentSlots();
                if (contentSlots != null && (contentSlot = contentSlots.getContentSlot()) != null) {
                    for (Slot slot : contentSlot) {
                        String position = slot.getPosition();
                        if (kotlin.jvm.internal.s.e(position, strD2)) {
                            ComponentList components2 = slot.getComponents();
                            if (components2 != null && (component = components2.getComponent()) != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : component) {
                                    if (obj2 instanceof GandalfCMSParagraphComponent) {
                                        arrayList.add(obj2);
                                    }
                                }
                                GandalfCMSParagraphComponent gandalfCMSParagraphComponent = (GandalfCMSParagraphComponent) kotlin.collections.u.u0(arrayList);
                                if (gandalfCMSParagraphComponent != null) {
                                    i70.b0 b0Var2 = m0Var._uiState;
                                    do {
                                        value2 = b0Var2.getValue();
                                        shop4NopUiState = (Shop4NopUiState) value2;
                                    } while (!b0Var2.d(value2, Shop4NopUiState.b(shop4NopUiState, null, null, Shop4NopTabState.b(shop4NopUiState.getInStoreTab(), null, gandalfCMSParagraphComponent.getPlainText(), null, 5, null), null, 0, 0, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null)));
                                }
                            }
                        } else if (kotlin.jvm.internal.s.e(position, strD)) {
                            ComponentList components3 = slot.getComponents();
                            if (components3 != null && (component3 = components3.getComponent()) != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : component3) {
                                    if (obj3 instanceof GandalfTitleComponent) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                GandalfTitleComponent gandalfTitleComponent = (GandalfTitleComponent) kotlin.collections.u.u0(arrayList2);
                                if (gandalfTitleComponent != null) {
                                    i70.b0 b0Var3 = m0Var._uiState;
                                    do {
                                        value3 = b0Var3.getValue();
                                        shop4NopUiState2 = (Shop4NopUiState) value3;
                                    } while (!b0Var3.d(value3, Shop4NopUiState.b(shop4NopUiState2, null, null, Shop4NopTabState.b(shop4NopUiState2.getInStoreTab(), gandalfTitleComponent.getTitle(), null, null, 6, null), null, 0, 0, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null)));
                                }
                            }
                            ComponentList components4 = slot.getComponents();
                            if (components4 != null && (component2 = components4.getComponent()) != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : component2) {
                                    if (obj4 instanceof GandalfGeneralContainerComponent) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    String children = ((GandalfGeneralContainerComponent) it.next()).getChildren();
                                    String string = children != null ? x60.r.m1(children).toString() : null;
                                    if (string != null) {
                                        arrayList4.add(string);
                                    }
                                }
                                String strC0 = kotlin.collections.u.C0(arrayList4, " ", null, null, 0, null, null, 62, null);
                                if (strC0 != null) {
                                    m0Var.B(strC0);
                                }
                            }
                        } else if (kotlin.jvm.internal.s.e(position, strD3) && (components = slot.getComponents()) != null && (component4 = components.getComponent()) != null) {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj5 : component4) {
                                if (obj5 instanceof GandalfCMSParagraphComponent) {
                                    arrayList5.add(obj5);
                                }
                            }
                            GandalfCMSParagraphComponent gandalfCMSParagraphComponent2 = (GandalfCMSParagraphComponent) kotlin.collections.u.u0(arrayList5);
                            if (gandalfCMSParagraphComponent2 != null) {
                                i70.b0 b0Var4 = m0Var._uiState;
                                do {
                                    value4 = b0Var4.getValue();
                                    shop4NopUiState3 = (Shop4NopUiState) value4;
                                } while (!b0Var4.d(value4, Shop4NopUiState.b(shop4NopUiState3, null, null, Shop4NopTabState.b(shop4NopUiState3.getInStoreTab(), null, null, gandalfCMSParagraphComponent2.getContent(), 3, null), null, 0, 0, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null)));
                            }
                        }
                    }
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$6", f = "Shop4NopViewModel.kt", l = {218}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10260a;

        /* JADX INFO: compiled from: Shop4NopViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$6$1", f = "Shop4NopViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<String, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10262a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f10263b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m0 f10264c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m0 m0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10264c = m0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(String str, Continuation<? super l30.j0> continuation) {
                return ((a) create(str, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10264c, continuation);
                aVar.f10263b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                String str = (String) this.f10263b;
                q30.b.f();
                if (this.f10262a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f10264c._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, Shop4NopUiState.b((Shop4NopUiState) value, null, null, null, null, 0, 0, new Throwable(str), 63, null)));
                return l30.j0.f45804a;
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f10260a;
            if (i11 == 0) {
                l30.v.b(obj);
                p0<String> p0VarJ = m0.this.getShop4NopOnlineProductsUseCase().j();
                a aVar = new a(m0.this, null);
                this.f10260a = 1;
                if (i70.i.j(p0VarJ, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: Shop4NopViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopViewModel$fetchOfflineProductsTiles$1", f = "Shop4NopViewModel.kt", l = {183}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m0 f10268d;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f10269a;

            public a(List list) {
                this.f10269a = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(Integer.valueOf(kotlin.collections.u.x0(this.f10269a, ((GandalfCMSParagraphComponent) t11).getUid())), Integer.valueOf(kotlin.collections.u.x0(this.f10269a, ((GandalfCMSParagraphComponent) t12).getUid())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, m0 m0Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f10267c = str;
            this.f10268d = m0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f10267c, this.f10268d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List list;
            Object value;
            Shop4NopUiState shop4NopUiState;
            ArrayList arrayList;
            Object objF = q30.b.f();
            int i11 = this.f10266b;
            if (i11 == 0) {
                l30.v.b(obj);
                List listP0 = x60.r.P0(this.f10267c, new String[]{" "}, false, 0, 6, null);
                na0.j jVar = this.f10268d.componentsRepository;
                String str = this.f10267c;
                int size = listP0.size();
                this.f10265a = listP0;
                this.f10266b = 1;
                obj = jVar.b(str, " ", size, this);
                if (obj == objF) {
                    return objF;
                }
                list = listP0;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f10265a;
                l30.v.b(obj);
            }
            List list2 = (List) obj;
            i70.b0 b0Var = this.f10268d._uiState;
            m0 m0Var = this.f10268d;
            do {
                value = b0Var.getValue();
                shop4NopUiState = (Shop4NopUiState) value;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Component component = (Component) it.next();
                    GandalfCMSParagraphComponent gandalfCMSParagraphComponent = component instanceof GandalfCMSParagraphComponent ? (GandalfCMSParagraphComponent) component : null;
                    if (gandalfCMSParagraphComponent != null) {
                        arrayList2.add(gandalfCMSParagraphComponent);
                    }
                }
                List<GandalfCMSParagraphComponent> listY0 = kotlin.collections.u.Y0(arrayList2, new a(list));
                arrayList = new ArrayList(kotlin.collections.u.y(listY0, 10));
                for (GandalfCMSParagraphComponent gandalfCMSParagraphComponent2 : listY0) {
                    String plainText = gandalfCMSParagraphComponent2.getPlainText();
                    String content = gandalfCMSParagraphComponent2.getContent();
                    arrayList.add(new Shop4NopInStoreTile(plainText, content != null ? m0Var.A(content) : null));
                }
            } while (!b0Var.d(value, Shop4NopUiState.b(shop4NopUiState, null, null, null, arrayList, 0, 0, null, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Application app2, ie0.l0 shop4NopOnlineProductsUseCase, na0.j componentsRepository, na0.f cartRepository) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(shop4NopOnlineProductsUseCase, "shop4NopOnlineProductsUseCase");
        kotlin.jvm.internal.s.i(componentsRepository, "componentsRepository");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        this.app = app2;
        this.shop4NopOnlineProductsUseCase = shop4NopOnlineProductsUseCase;
        this.componentsRepository = componentsRepository;
        this.onlineFreeProductsPagingDataFlow = shop4NopOnlineProductsUseCase.l();
        i70.b0<Shop4NopUiState> b0VarA = r0.a(new Shop4NopUiState(null, null, null, null, 0, 0, null, 127, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        f70.k.d(e1.a(this), null, null, new a(null), 3, null);
        f70.k.d(e1.a(this), null, null, new b(cartRepository, this, null), 3, null);
        f70.k.d(e1.a(this), f70.e1.b(), null, new c(null), 2, null);
        f70.k.d(e1.a(this), f70.e1.b(), null, new d(null), 2, null);
        f70.k.d(e1.a(this), f70.e1.b(), null, new e(null), 2, null);
        f70.k.d(e1.a(this), null, null, new f(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A(String htmlString) {
        x60.j groups;
        MatchGroup matchGroup;
        x60.k kVarD = x60.o.d(new x60.o("src=\"([^\"]+)\""), htmlString, 0, 2, null);
        if (kVarD == null || (groups = kVarD.getGroups()) == null || (matchGroup = groups.get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(String components) {
        f70.k.d(e1.a(this), f70.e1.b(), null, new g(components, this, null), 2, null);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ie0.l0 getShop4NopOnlineProductsUseCase() {
        return this.shop4NopOnlineProductsUseCase;
    }

    public final p0<Shop4NopUiState> D() {
        return this.uiState;
    }

    public final void E(Shop4NopType shop4NopType) {
        kotlin.jvm.internal.s.i(shop4NopType, "shop4NopType");
        i70.b0<Shop4NopUiState> b0Var = this._uiState;
        while (true) {
            Shop4NopUiState value = b0Var.getValue();
            Shop4NopType shop4NopType2 = shop4NopType;
            if (b0Var.d(value, Shop4NopUiState.b(value, shop4NopType2, null, null, null, 0, 0, null, R.styleable.AppCompatTheme_windowNoTitle, null))) {
                return;
            } else {
                shop4NopType = shop4NopType2;
            }
        }
    }

    public final void z() {
        Shop4NopUiState value;
        i70.b0<Shop4NopUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, Shop4NopUiState.b(value, null, null, null, null, 0, 0, null, 63, null)));
    }
}
