package pc0;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.view.e1;
import ba0.a;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import ie0.LoyaltyBalanceState;
import kotlin.C1427h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.main.LoginState;
import pc0.z0;

/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020 ¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020 ¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020 ¢\u0006\u0004\b'\u0010$J\u0017\u0010*\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020 ¢\u0006\u0004\b,\u0010$J\u0019\u0010.\u001a\u00020 2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b.\u0010\"J\r\u0010/\u001a\u00020 ¢\u0006\u0004\b/\u0010$J\r\u00100\u001a\u00020 ¢\u0006\u0004\b0\u0010$J\u0017\u00103\u001a\u00020 2\b\b\u0002\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020 ¢\u0006\u0004\b5\u0010$J\r\u00106\u001a\u00020 ¢\u0006\u0004\b6\u0010$J\r\u00107\u001a\u00020 ¢\u0006\u0004\b7\u0010$J\r\u00108\u001a\u00020 ¢\u0006\u0004\b8\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020Z0^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020d0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010\\R\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020d0^8\u0006¢\u0006\f\n\u0004\bg\u0010`\u001a\u0004\bh\u0010bR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020j0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010\\R\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020j0^8\u0006¢\u0006\f\n\u0004\bm\u0010`\u001a\u0004\bn\u0010bR\u001b\u0010u\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020v0^8\u0006¢\u0006\f\n\u0004\bw\u0010`\u001a\u0004\bx\u0010bR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u0002010Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\\R\u001d\u0010|\u001a\b\u0012\u0004\u0012\u0002010^8\u0006¢\u0006\f\n\u0004\bA\u0010`\u001a\u0004\b{\u0010b¨\u0006}"}, d2 = {"Lpc0/z0;", "Lpa0/c;", "Landroid/app/Application;", "application", "Lnl/kruidvat/customer/app/ui/main/b;", "loginUseCase", "Lna0/f;", "cartRepository", "Lqb0/b;", "cartSharedPreferences", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "Lle0/e;", "criteoUseCase", "Lie0/z;", "loyaltyUseCase", "Lna0/m;", "gandalfAccountRepository", "Lna0/y;", "previousPurchaseRepository", "Lna0/x;", "ordersHistoryRepository", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "Lna0/k;", "configurationsRepository", "Lna0/p;", "gandalfMappingRepository", "<init>", "(Landroid/app/Application;Lnl/kruidvat/customer/app/ui/main/b;Lna0/f;Lqb0/b;Lnl/kruidvat/customer/utils/n;Lle0/e;Lie0/z;Lna0/m;Lna0/y;Lna0/x;Lcom/ovolab/aswgandalf/repository/e;Lna0/k;Lna0/p;)V", "Lpc0/p;", "tab", "Ll30/j0;", "a0", "(Lpc0/p;)V", "g0", "()V", "c0", "U", "b0", "Landroid/content/Intent;", "intent", "Z", "(Landroid/content/Intent;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "destinationTab", "X", "f0", "K", "", "showCardScanner", "d0", "(Z)V", "J", "V", "I", "W", "g", "Landroid/app/Application;", "h", "Lnl/kruidvat/customer/app/ui/main/b;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Lnl/kruidvat/customer/app/ui/main/b;", "i", "Lna0/f;", "M", "()Lna0/f;", "j", "Lqb0/b;", "k", "Lnl/kruidvat/customer/utils/n;", "l", "Lle0/e;", "m", "Lie0/z;", "n", "Lna0/m;", "o", "Lna0/y;", "p", "Lna0/x;", "q", "Lcom/ovolab/aswgandalf/repository/e;", "getGandalfRepository", "()Lcom/ovolab/aswgandalf/repository/e;", "r", "Lna0/k;", "x", "Lna0/p;", "Li70/b0;", "Lpc0/x0;", "y", "Li70/b0;", "_uiState", "Li70/p0;", "A", "Li70/p0;", m20.a.f49005b, "()Li70/p0;", "uiState", "Lpc0/b1;", "B", "_tabState", "C", "R", "tabState", "Lpc0/a;", m20.a.f49006c, "_intentState", "E", "N", "intentState", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "F", "Ll30/m;", "T", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "Lnl/kruidvat/customer/app/ui/main/a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "O", "loginState", "_showSearchScan", "Q", "showSearchScan", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 extends pa0.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.p0<MainUiState> uiState;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.b0<TabState> _tabState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final i70.p0<TabState> tabState;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.b0<IntentState> _intentState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.p0<IntentState> intentState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final l30.m userController;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final i70.p0<LoginState> loginState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final i70.b0<Boolean> _showSearchScan;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final i70.p0<Boolean> showSearchScan;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.ui.main.b loginUseCase;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartSharedPreferences;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final le0.e criteoUseCase;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final na0.m gandalfAccountRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final na0.y previousPurchaseRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final na0.x ordersHistoryRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final com.ovolab.aswgandalf.repository.e gandalfRepository;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final na0.p gandalfMappingRepository;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<MainUiState> _uiState;

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$1", f = "MainViewModel.kt", l = {R.styleable.AppCompatTheme_panelMenuListWidth, R.styleable.AppCompatTheme_popupMenuStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61336a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r6.d(r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f61336a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                l30.v.b(r6)
                goto L32
            L1e:
                l30.v.b(r6)
                pc0.z0 r6 = pc0.z0.this
                na0.k r6 = pc0.z0.F(r6)
                r5.f61336a = r3
                r1 = 0
                r4 = 0
                java.lang.Object r6 = na0.k.f(r6, r1, r5, r3, r4)
                if (r6 != r0) goto L32
                goto L40
            L32:
                pc0.z0 r6 = pc0.z0.this
                na0.p r6 = pc0.z0.G(r6)
                r5.f61336a = r2
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L41
            L40:
                return r0
            L41:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: pc0.z0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$2", f = "MainViewModel.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61338a;

        /* JADX INFO: compiled from: MainViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$2$1", f = "MainViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lie0/y;", "it", "Ll30/j0;", "<anonymous>", "(Lie0/y;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<LoyaltyBalanceState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61340a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f61341b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z0 f61342c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z0 z0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f61342c = z0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final User m(LoyaltyPoints loyaltyPoints, User user) {
                Integer pointsBalance;
                if (user == null) {
                    return null;
                }
                LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
                if (loyaltyInformation != null) {
                    parcelableCopy$default = LoyaltyInformation.copy$default(loyaltyInformation, null, null, null, null, null, null, null, null, null, null, null, null, null, String.valueOf((loyaltyPoints == null || (pointsBalance = loyaltyPoints.getPointsBalance()) == null) ? 0 : pointsBalance.intValue()), loyaltyPoints != null ? loyaltyPoints.getPointsBalanceAmount() : null, null, null, null, 237567, null);
                }
                return User.copy$default(user, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, parcelableCopy$default, null, null, null, null, null, null, null, null, 66977791, null);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f61342c, continuation);
                aVar.f61341b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                LoyaltyBalanceState loyaltyBalanceState = (LoyaltyBalanceState) this.f61341b;
                q30.b.f();
                if (this.f61340a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                final LoyaltyPoints loyaltyPoints = loyaltyBalanceState.getLoyaltyPoints();
                UserRepository.INSTANCE.updateUser(this.f61342c.application, KVApp.INSTANCE.get().getEncryptedKey(), new z30.l() { // from class: pc0.a1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return z0.b.a.m(loyaltyPoints, (User) obj2);
                    }
                });
                return l30.j0.f45804a;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(LoyaltyBalanceState loyaltyBalanceState, Continuation<? super l30.j0> continuation) {
                return ((a) create(loyaltyBalanceState, continuation)).invokeSuspend(l30.j0.f45804a);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61338a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<LoyaltyBalanceState> p0VarE = z0.this.loyaltyUseCase.e();
                a aVar = new a(z0.this, null);
                this.f61338a = 1;
                if (i70.i.j(p0VarE, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$checkLoyaltyPoints$1", f = "MainViewModel.kt", l = {214}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61343a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61343a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = z0.this.loyaltyUseCase;
                this.f61343a = 1;
                if (ie0.z.b(zVar, false, this, 1, null) == objF) {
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

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$logout$2", f = "MainViewModel.kt", l = {174}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61345a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61345a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.f cartRepository = z0.this.getCartRepository();
                a.d dVar = a.d.f9892a;
                this.f61345a = 1;
                if (na0.f.J(cartRepository, dVar, false, this, 2, null) == objF) {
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

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$logout$3", f = "MainViewModel.kt", l = {178}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f61348b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f61348b = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new e(this.f61348b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61347a;
            if (i11 == 0) {
                l30.v.b(obj);
                Context context = this.f61348b;
                kotlin.jvm.internal.s.f(context);
                this.f61347a = 1;
                if (je0.d.b(context, null, this) == objF) {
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

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((e) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: MainViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainViewModel$updateCart$1", f = "MainViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61349a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61349a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            na0.f.X(z0.this.getCartRepository(), false, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Application application, nl.kruidvat.customer.app.ui.main.b loginUseCase, na0.f cartRepository, qb0.b cartSharedPreferences, nl.kruidvat.customer.utils.n connectivityHandler, le0.e criteoUseCase, ie0.z loyaltyUseCase, na0.m gandalfAccountRepository, na0.y previousPurchaseRepository, na0.x ordersHistoryRepository, com.ovolab.aswgandalf.repository.e gandalfRepository, na0.k configurationsRepository, na0.p gandalfMappingRepository) {
        super(application);
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(loginUseCase, "loginUseCase");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(cartSharedPreferences, "cartSharedPreferences");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        kotlin.jvm.internal.s.i(criteoUseCase, "criteoUseCase");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        kotlin.jvm.internal.s.i(gandalfAccountRepository, "gandalfAccountRepository");
        kotlin.jvm.internal.s.i(previousPurchaseRepository, "previousPurchaseRepository");
        kotlin.jvm.internal.s.i(ordersHistoryRepository, "ordersHistoryRepository");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(gandalfMappingRepository, "gandalfMappingRepository");
        this.application = application;
        this.loginUseCase = loginUseCase;
        this.cartRepository = cartRepository;
        this.cartSharedPreferences = cartSharedPreferences;
        this.connectivityHandler = connectivityHandler;
        this.criteoUseCase = criteoUseCase;
        this.loyaltyUseCase = loyaltyUseCase;
        this.gandalfAccountRepository = gandalfAccountRepository;
        this.previousPurchaseRepository = previousPurchaseRepository;
        this.ordersHistoryRepository = ordersHistoryRepository;
        this.gandalfRepository = gandalfRepository;
        this.configurationsRepository = configurationsRepository;
        this.gandalfMappingRepository = gandalfMappingRepository;
        i70.b0<MainUiState> b0VarA = i70.r0.a(new MainUiState(false, false, false, false, 15, null));
        this._uiState = b0VarA;
        this.uiState = b0VarA;
        i70.b0<TabState> b0VarA2 = i70.r0.a(new TabState(null, 1, null));
        this._tabState = b0VarA2;
        this.tabState = b0VarA2;
        i70.b0<IntentState> b0VarA3 = i70.r0.a(new IntentState(false, null, 3, null));
        this._intentState = b0VarA3;
        this.intentState = b0VarA3;
        this.userController = l30.n.b(new z30.a() { // from class: pc0.y0
            @Override // z30.a
            public final Object invoke() {
                return z0.h0();
            }
        });
        this.loginState = loginUseCase.j();
        i70.b0<Boolean> b0VarA4 = i70.r0.a(Boolean.FALSE);
        this._showSearchScan = b0VarA4;
        this.showSearchScan = b0VarA4;
        f70.k.d(e1.a(this), f70.e1.b(), null, new a(null), 2, null);
        f70.k.d(e1.a(this), null, null, new b(null), 3, null);
    }

    private final UserController T() {
        return (UserController) this.userController.getValue();
    }

    public static /* synthetic */ void Y(z0 z0Var, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pVar = null;
        }
        z0Var.X(pVar);
    }

    public static /* synthetic */ void e0(z0 z0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        z0Var.d0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserController h0() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    public final void I() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new c(null), 2, null);
    }

    public final void J() {
        MainUiState value;
        i70.b0<MainUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MainUiState.b(value, false, false, true, false, 9, null)));
    }

    public final void K() {
        this._showSearchScan.setValue(Boolean.FALSE);
    }

    public final void L() {
        IntentState value;
        i70.b0<IntentState> b0Var = this._intentState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, IntentState.b(value, false, null, 1, null)));
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final na0.f getCartRepository() {
        return this.cartRepository;
    }

    public final i70.p0<IntentState> N() {
        return this.intentState;
    }

    public final i70.p0<LoginState> O() {
        return this.loginState;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final nl.kruidvat.customer.app.ui.main.b getLoginUseCase() {
        return this.loginUseCase;
    }

    public final i70.p0<Boolean> Q() {
        return this.showSearchScan;
    }

    public final i70.p0<TabState> R() {
        return this.tabState;
    }

    public final i70.p0<MainUiState> S() {
        return this.uiState;
    }

    public final void U() {
        MainUiState value;
        i70.b0<MainUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MainUiState.b(value, false, false, false, false, 14, null)));
    }

    public final void V() {
        this.loginUseCase.t();
    }

    public final void W() {
        MainUiState value;
        i70.b0<MainUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MainUiState.b(value, false, false, false, true, 7, null)));
    }

    public final void X(p destinationTab) {
        Context applicationContext = t().getApplicationContext();
        this.ordersHistoryRepository.i();
        UserController userControllerT = T();
        kotlin.jvm.internal.s.f(applicationContext);
        userControllerT.logout(applicationContext);
        this.loginUseCase.q();
        nl.kruidvat.customer.utils.m0.INSTANCE.a(applicationContext);
        if (destinationTab != null) {
            this._uiState.setValue(new MainUiState(false, false, false, false, 15, null));
            a0(destinationTab);
        }
        this.gandalfAccountRepository.e();
        this.cartSharedPreferences.f();
        this.cartRepository.z();
        this.previousPurchaseRepository.c();
        f70.k.d(e1.a(this), f70.e1.b(), null, new d(null), 2, null);
        C1427h.b(e1.a(this), null, new e(applicationContext, null), 1, null);
    }

    public final void Z(Intent intent) {
        IntentState value;
        i70.b0<IntentState> b0Var = this._intentState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, IntentState.b(value, false, intent, 1, null)));
    }

    public final void a0(p tab) {
        TabState value;
        i70.b0<TabState> b0Var = this._tabState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(tab)));
        if (tab != null) {
            c0();
        }
    }

    public final void b0() {
        IntentState value;
        i70.b0<IntentState> b0Var = this._intentState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, IntentState.b(value, true, null, 2, null)));
    }

    public final void c0() {
        MainUiState value;
        i70.b0<MainUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MainUiState.b(value, true, false, false, false, 14, null)));
    }

    public final void d0(boolean showCardScanner) {
        i70.b0<MainUiState> b0Var = this._uiState;
        while (true) {
            MainUiState value = b0Var.getValue();
            boolean z11 = showCardScanner;
            if (b0Var.d(value, MainUiState.b(value, false, true, z11, false, 9, null))) {
                return;
            } else {
                showCardScanner = z11;
            }
        }
    }

    public final void f0() {
        this._showSearchScan.setValue(Boolean.TRUE);
    }

    public final void g0() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new f(null), 2, null);
    }
}
