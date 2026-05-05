package uc0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import ie0.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1427h;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import lc0.a3;
import lc0.b3;
import lc0.e3;
import na0.m;
import nl.kruidvat.customer.app.core.KVApp;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: MyKruidvatViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0015\u0010 \u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010!JE\u0010,\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b.\u0010!J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0018J\u000f\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u0010\u0018J\u0019\u00103\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u0010\u0018J?\u00106\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b6\u00107J?\u00108\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b8\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020N0R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020X0R8\u0006¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001a0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Luc0/g1;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "app", "Lna0/m;", "gandalfAccountRepository", "Lie0/c0;", "offersUseCase", "Lie0/l0;", "shop4NopOnlineProductsUseCase", "Lie0/x;", "getDismissedBannersUseCase", "Lie0/o0;", "storeDismissedBannersUseCase", "Lie0/z;", "loyaltyUseCase", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "Lna0/o;", "homeRepository", "<init>", "(Landroid/app/Application;Lna0/m;Lie0/c0;Lie0/l0;Lie0/x;Lie0/o0;Lie0/z;Lnl/kruidvat/customer/utils/n;Lna0/o;)V", "Ll30/j0;", "R", "()V", "E", "", "uid", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "M", "(Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfComponent;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, m20.a.f49005b, "(Ljava/lang/String;)V", "offerId", m20.a.f49006c, "promotionId", "promotionName", "", "zeroIndex", "creativeSlotPrefix", "creativeName", "Ld80/b;", "trackingType", "T", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ld80/b;)V", "G", "F", "K", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Q", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "J", "V", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "U", "b", "Landroid/app/Application;", "c", "Lna0/m;", "d", "Lie0/c0;", "e", "Lie0/l0;", "N", "()Lie0/l0;", "f", "Lie0/x;", "g", "Lie0/o0;", "h", "Lie0/z;", "i", "Lnl/kruidvat/customer/utils/n;", "j", "Lna0/o;", "Li70/b0;", "Luc0/h1;", "k", "Li70/b0;", "_uiState", "Li70/p0;", "l", "Li70/p0;", "O", "()Li70/p0;", "uiState", "Luc0/a;", "m", "I", "accountOffersState", "", "n", "Ljava/util/List;", "trackedPromotions", "Llc0/b3;", "o", "Ll30/m;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Llc0/b3;", "gandalfPageUseCase", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g1 extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final na0.m gandalfAccountRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ie0.c0 offersUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ie0.l0 shop4NopOnlineProductsUseCase;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ie0.x getDismissedBannersUseCase;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ie0.o0 storeDismissedBannersUseCase;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ie0.z loyaltyUseCase;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.o homeRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<MyKvAccountState> _uiState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<MyKvAccountState> uiState;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountOffersState> accountOffersState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final List<String> trackedPromotions;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final l30.m gandalfPageUseCase;

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$1", f = "MyKruidvatViewModel.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75737a;

        a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75737a;
            if (i11 == 0) {
                l30.v.b(obj);
                KVApp.Companion companion = KVApp.INSTANCE;
                if (OAuthManagerExtKt.isLoggedUser(companion.get())) {
                    UserController userController = companion.getApis().getUserController();
                    this.f75737a = 1;
                    if (UserController.getUser$default(userController, null, null, null, this, 7, null) == objF) {
                        return objF;
                    }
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
            return ((a) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$2", f = "MyKruidvatViewModel.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75738a;

        /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$2$1", f = "MyKruidvatViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState;", "it", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<UserState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f75740a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f75741b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g1 f75742c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g1 g1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75742c = g1Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(UserState userState, Continuation<? super l30.j0> continuation) {
                return ((a) create(userState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f75742c, continuation);
                aVar.f75741b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                UserState userState = (UserState) this.f75741b;
                q30.b.f();
                if (this.f75740a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (userState instanceof UserState.Loading) {
                    i70.b0 b0Var = this.f75742c._uiState;
                    do {
                        value = b0Var.getValue();
                    } while (!b0Var.d(value, MyKvAccountState.b((MyKvAccountState) value, null, true, null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
                } else {
                    if (!(userState instanceof UserState.Result)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f75742c.Q(((UserState.Result) userState).getUser());
                }
                return l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return g1.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75738a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<UserState> userState = UserRepository.INSTANCE.getUserState();
                a aVar = new a(g1.this, null);
                this.f75738a = 1;
                if (i70.i.j(userState, aVar, this) == objF) {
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
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$3", f = "MyKruidvatViewModel.kt", l = {387}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75743a;

        /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$3$1", f = "MyKruidvatViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "error", "Ll30/j0;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<String, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f75745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f75746b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g1 f75747c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g1 g1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75747c = g1Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(String str, Continuation<? super l30.j0> continuation) {
                return ((a) create(str, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f75747c, continuation);
                aVar.f75746b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                String str = (String) this.f75746b;
                q30.b.f();
                if (this.f75745a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f75747c._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, MyKvAccountState.b((MyKvAccountState) value, null, false, null, null, null, new Throwable(str), null, 95, null)));
                return l30.j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75743a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<String> p0VarJ = g1.this.getShop4NopOnlineProductsUseCase().j();
                a aVar = new a(g1.this, null);
                this.f75743a = 1;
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

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$activateOffer$1", f = "MyKruidvatViewModel.kt", l = {305}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75748a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f75750c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f75750c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new d(this.f75750c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75748a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.c0 c0Var = g1.this.offersUseCase;
                String str = this.f75750c;
                this.f75748a = 1;
                if (c0Var.b(str, this) == objF) {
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

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$checkLoyaltyPoints$1", f = "MyKruidvatViewModel.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75751a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75751a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.z zVar = g1.this.loyaltyUseCase;
                this.f75751a = 1;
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

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$clearCurrentSessionOffers$1", f = "MyKruidvatViewModel.kt", l = {381}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75753a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75753a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.c0 c0Var = g1.this.offersUseCase;
                this.f75753a = 1;
                if (c0Var.c(this) == objF) {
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

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$clearOfferConfirmationStatus$1", f = "MyKruidvatViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75755a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f75757c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f75757c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new g(this.f75757c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f75755a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            g1.this.offersUseCase.d(this.f75757c);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$getUserOffers$1", f = "MyKruidvatViewModel.kt", l = {196}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75758a;

        /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$getUserOffers$1$2", f = "MyKruidvatViewModel.kt", l = {200}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/m$a;", "it", "Ll30/j0;", "<anonymous>", "(Lna0/m$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<m.State, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f75760a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f75761b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f75762c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f75763d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ g1 f75764e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g1 g1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75764e = g1Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(m.State state, Continuation<? super l30.j0> continuation) {
                return ((a) create(state, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f75764e, continuation);
                aVar.f75763d = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                m.State state = (m.State) this.f75763d;
                Object objF = q30.b.f();
                int i11 = this.f75762c;
                if (i11 == 0) {
                    l30.v.b(obj);
                    List<GandalfComponent> listC = state.c();
                    if (listC != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listC) {
                            if (obj2 instanceof GandalfAccountPersonalOffersComponent) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            arrayList = null;
                        }
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2 != null) {
                            ie0.c0 c0Var = this.f75764e.offersUseCase;
                            this.f75763d = kotlin.coroutines.jvm.internal.l.a(state);
                            this.f75760a = kotlin.coroutines.jvm.internal.l.a(arrayList2);
                            this.f75761b = 0;
                            this.f75762c = 1;
                            if (ie0.c0.g(c0Var, arrayList2, null, this, 2, null) == objF) {
                                return objF;
                            }
                        }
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

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements i70.g<m.State> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f75765a;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f75766a;

                /* JADX INFO: renamed from: uc0.g1$h$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$getUserOffers$1$invokeSuspend$$inlined$filter$1$2", f = "MyKruidvatViewModel.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C1133a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f75767a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f75768b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f75769c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f75770d;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f75772f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f75773g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f75774h;

                    public C1133a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f75767a = obj;
                        this.f75768b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(i70.h hVar) {
                    this.f75766a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof uc0.g1.h.b.a.C1133a
                        if (r0 == 0) goto L13
                        r0 = r7
                        uc0.g1$h$b$a$a r0 = (uc0.g1.h.b.a.C1133a) r0
                        int r1 = r0.f75768b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f75768b = r1
                        goto L18
                    L13:
                        uc0.g1$h$b$a$a r0 = new uc0.g1$h$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f75767a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f75768b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f75773g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f75770d
                        uc0.g1$h$b$a$a r6 = (uc0.g1.h.b.a.C1133a) r6
                        l30.v.b(r7)
                        goto L77
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f75766a
                        r2 = r6
                        na0.m$a r2 = (na0.m.State) r2
                        java.util.List r2 = r2.c()
                        r4 = 0
                        if (r2 == 0) goto L51
                        boolean r2 = r2.isEmpty()
                        if (r2 == 0) goto L4f
                        goto L51
                    L4f:
                        r2 = r4
                        goto L52
                    L51:
                        r2 = r3
                    L52:
                        if (r2 != 0) goto L77
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f75769c = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f75770d = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f75772f = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f75773g = r2
                        r0.f75774h = r4
                        r0.f75768b = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L77
                        return r1
                    L77:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: uc0.g1.h.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(i70.g gVar) {
                this.f75765a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super m.State> hVar, Continuation continuation) {
                Object objCollect = this.f75765a.collect(new a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
            }
        }

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75758a;
            if (i11 == 0) {
                l30.v.b(obj);
                b bVar = new b(g1.this.gandalfAccountRepository.j());
                a aVar = new a(g1.this, null);
                this.f75758a = 1;
                if (i70.i.j(bVar, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$getUserOffers$2", f = "MyKruidvatViewModel.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75775a;

        /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g1 f75777a;

            /* JADX INFO: renamed from: uc0.g1$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final /* synthetic */ class C1134a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f75778a;

                static {
                    int[] iArr = new int[e3.values().length];
                    try {
                        iArr[e3.DEFAULT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[e3.BABY_CLUB_MEMBER.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[e3.NON_BABY_CLUB_MEMBER.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f75778a = iArr;
                }
            }

            /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$getUserOffers$2$1", f = "MyKruidvatViewModel.kt", l = {215}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class b extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f75779a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f75780b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f75781c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                boolean f75782d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f75783e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                /* synthetic */ Object f75784f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ a<T> f75785g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f75786h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f75785g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f75784f = obj;
                    this.f75786h |= Integer.MIN_VALUE;
                    return this.f75785g.emit(null, this);
                }
            }

            a(g1 g1Var) {
                this.f75777a = g1Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00a6 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(na0.m.State r18, kotlin.coroutines.Continuation<? super l30.j0> r19) {
                /*
                    Method dump skipped, instruction units count: 451
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: uc0.g1.i.a.emit(na0.m$a, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75775a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<m.State> p0VarJ = g1.this.gandalfAccountRepository.j();
                a aVar = new a(g1.this);
                this.f75775a = 1;
                if (p0VarJ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: MyKruidvatViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatViewModel$storeDismissedBanner$1", f = "MyKruidvatViewModel.kt", l = {295}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75787a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f75789c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f75789c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new j(this.f75789c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75787a;
            if (i11 == 0) {
                l30.v.b(obj);
                ie0.o0 o0Var = g1.this.storeDismissedBannersUseCase;
                o0.Params params = new o0.Params(this.f75789c);
                this.f75787a = 1;
                obj = o0Var.a(params, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            g1 g1Var = g1.this;
            uc0.e eVar = (uc0.e) obj;
            if ((eVar instanceof MyKVStateSuccess) && ((Boolean) ((MyKVStateSuccess) eVar).a()).booleanValue()) {
                g1Var.P();
            }
            return l30.j0.f45804a;
        }
    }

    public g1(Application app2, na0.m gandalfAccountRepository, ie0.c0 offersUseCase, ie0.l0 shop4NopOnlineProductsUseCase, ie0.x getDismissedBannersUseCase, ie0.o0 storeDismissedBannersUseCase, ie0.z loyaltyUseCase, nl.kruidvat.customer.utils.n connectivityHandler, na0.o homeRepository) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(gandalfAccountRepository, "gandalfAccountRepository");
        kotlin.jvm.internal.s.i(offersUseCase, "offersUseCase");
        kotlin.jvm.internal.s.i(shop4NopOnlineProductsUseCase, "shop4NopOnlineProductsUseCase");
        kotlin.jvm.internal.s.i(getDismissedBannersUseCase, "getDismissedBannersUseCase");
        kotlin.jvm.internal.s.i(storeDismissedBannersUseCase, "storeDismissedBannersUseCase");
        kotlin.jvm.internal.s.i(loyaltyUseCase, "loyaltyUseCase");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        kotlin.jvm.internal.s.i(homeRepository, "homeRepository");
        this.app = app2;
        this.gandalfAccountRepository = gandalfAccountRepository;
        this.offersUseCase = offersUseCase;
        this.shop4NopOnlineProductsUseCase = shop4NopOnlineProductsUseCase;
        this.getDismissedBannersUseCase = getDismissedBannersUseCase;
        this.storeDismissedBannersUseCase = storeDismissedBannersUseCase;
        this.loyaltyUseCase = loyaltyUseCase;
        this.connectivityHandler = connectivityHandler;
        this.homeRepository = homeRepository;
        i70.b0<MyKvAccountState> b0VarA = i70.r0.a(new MyKvAccountState(null, false, null, null, null, null, null, 127, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.accountOffersState = offersUseCase.e();
        this.trackedPromotions = new ArrayList();
        this.gandalfPageUseCase = bk0.b.e(b3.class, null, new z30.a() { // from class: uc0.f1
            @Override // z30.a
            public final Object invoke() {
                return g1.H(this.f75720a);
            }
        }, 2, null);
        C1427h.a(androidx.view.e1.a(this), f70.e1.b(), new a(null));
        C1427h.a(androidx.view.e1.a(this), f70.e1.b(), new b(null));
        f70.k.d(androidx.view.e1.a(this), null, null, new c(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters H(g1 g1Var) {
        return new DefinitionParameters(null, null, 3, null).a(a3.PAGE).a(g1Var.homeRepository);
    }

    private final void J() {
        MyKvAccountState value;
        i70.b0<MyKvAccountState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MyKvAccountState.b(value, null, false, null, kotlin.collections.u.q(new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_hint), 2131165465), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_hint), 2131165500), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_hint), 2131165522), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_hint), 2131165466), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_hint), 2131165545)), kotlin.collections.u.q(new MyKvBabyClubAdvantages(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_title_babyClub), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_hint_babyClub), 2131165480), new MyKvBabyClubAdvantages(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_title_babyClub), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_hint_babyClub), 2131165481), new MyKvBabyClubAdvantages(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_title_babyClub), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_hint_babyClub), 2131165482)), null, null, 101, null)));
    }

    private final void K() {
        MyKvAccountState value;
        i70.b0<MyKvAccountState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MyKvAccountState.b(value, null, true, null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
        this.gandalfAccountRepository.l(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(User user) {
        User user2;
        i70.b0<MyKvAccountState> b0Var = this._uiState;
        while (true) {
            MyKvAccountState value = b0Var.getValue();
            user2 = user;
            if (b0Var.d(value, MyKvAccountState.b(value, user2, false, null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null))) {
                break;
            } else {
                user = user2;
            }
        }
        if (user2 == null) {
            J();
        } else if (kotlin.jvm.internal.s.e(user2.getLoyalty(), Boolean.FALSE)) {
            J();
        } else {
            K();
            P();
        }
    }

    private final void U(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        d80.a.f23479a.k(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
    }

    private final void V(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        int i11 = zeroIndex + 1;
        if (this.trackedPromotions.contains(creativeSlotPrefix + "_" + i11)) {
            return;
        }
        d80.a.f23479a.m(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
        this.trackedPromotions.add(creativeSlotPrefix + "_" + i11);
    }

    public final void D(String offerId) {
        kotlin.jvm.internal.s.i(offerId, "offerId");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new d(offerId, null), 2, null);
    }

    public final void E() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new e(null), 2, null);
    }

    public final void F() {
        f70.k.d(androidx.view.e1.a(this), null, null, new f(null), 3, null);
    }

    public final void G(String offerId) {
        kotlin.jvm.internal.s.i(offerId, "offerId");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new g(offerId, null), 2, null);
    }

    public final i70.p0<AccountOffersState> I() {
        return this.accountOffersState;
    }

    public final b3 L() {
        return (b3) this.gandalfPageUseCase.getValue();
    }

    public final GandalfComponent M(String uid) {
        kotlin.jvm.internal.s.i(uid, "uid");
        List<GandalfComponent> listC = this.gandalfAccountRepository.j().getValue().c();
        Object obj = null;
        if (listC == null) {
            return null;
        }
        Iterator<T> it = listC.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.s.e(((GandalfComponent) next).getUid(), uid)) {
                obj = next;
                break;
            }
        }
        return (GandalfComponent) obj;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final ie0.l0 getShop4NopOnlineProductsUseCase() {
        return this.shop4NopOnlineProductsUseCase;
    }

    public final i70.p0<MyKvAccountState> O() {
        return this.uiState;
    }

    public final void P() {
        if (OAuthManagerExtKt.isLoggedUser(KVApp.INSTANCE.get())) {
            f70.k.d(androidx.view.e1.a(this), null, null, new h(null), 3, null);
            f70.k.d(androidx.view.e1.a(this), null, null, new i(null), 3, null);
        }
    }

    public final void R() {
        Q(KVApp.INSTANCE.getUser());
    }

    public final void S(String uid) {
        kotlin.jvm.internal.s.i(uid, "uid");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new j(uid, null), 2, null);
    }

    public final void T(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName, d80.b trackingType) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        kotlin.jvm.internal.s.i(trackingType, "trackingType");
        if (trackingType == d80.b.VIEW) {
            V(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
        } else {
            U(promotionId, promotionName, zeroIndex, creativeSlotPrefix, creativeName);
        }
    }
}
