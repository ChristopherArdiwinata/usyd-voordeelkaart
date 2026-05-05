package ra0;

import android.app.Application;
import android.content.Context;
import androidx.view.C1387b;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestion;
import com.ovolab.asw.consumer2.network.model.address.Country;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.ClaimedPointsResponse;
import com.ovolab.asw.consumer2.network.model.user.PersonalInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.AddressController;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.utils.Credentials;
import f70.b2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kc0.FormStepUIState;
import kotlin.C1441v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateMap;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: AccountViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 l2\u00020\u0001:\u0001mB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000eJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fH\u0082@¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u000eJ\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u000eJ9\u00101\u001a\u00020\u00162\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020:0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020D0>8\u0006¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bU\u0010VR\u0017\u0010]\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010`\u001a\u00020X8\u0006¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010\\R\u0017\u0010c\u001a\u00020X8\u0006¢\u0006\f\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\\R\u0017\u0010f\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\R\u0014\u0010i\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006n"}, d2 = {"Lra0/m1;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "Lra0/r1;", "userPrefUseCase", "Lnl/kruidvat/customer/utils/e0;", "kvLocationUpdateReceiver", "Lna0/k;", "configurationsRepository", "<init>", "(Landroid/app/Application;Lra0/r1;Lnl/kruidvat/customer/utils/e0;Lna0/k;)V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()V", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", OTVendorUtils.CONSENT_TYPE, "l0", "(Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;)V", "i0", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Lf70/b2;", "g0", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)Lf70/b2;", "b0", "s0", "Landroid/content/Context;", "context", "o0", "(Landroid/content/Context;)V", "q0", "k0", "e0", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "U", "()Lcom/ovolab/asw/consumer2/utils/Credentials;", "Lra0/q1;", "j0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "n0", "f0", "a0", "", "", "", "originalData", "updatedData", "m0", "(Ljava/util/Map;Ljava/util/Map;)Lf70/b2;", "c", "Lra0/r1;", "d", "Lnl/kruidvat/customer/utils/e0;", "e", "Lna0/k;", "Li70/b0;", "Lra0/e1;", "f", "Li70/b0;", "_uiState", "Li70/p0;", "g", "Li70/p0;", "c0", "()Li70/p0;", "uiState", "Lra0/b1;", "h", "Z", "preferencesState", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "i", "Ll30/m;", "d0", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "j", m20.a.f49005b, "()Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "addressController", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "k", "X", "()Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oauthManager", "Lkc0/a1;", "l", "Lkc0/a1;", "R", "()Lkc0/a1;", "accountFormStepUseCase", "m", "V", "editEmailFormStepUseCase", "n", "W", "editPasswordFormStepUseCase", "o", "Y", "pointsFormUseCase", "p", "Ljava/lang/String;", "appVersionString", "T", "()Landroid/app/Application;", "q", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 extends C1387b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f65050r = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<String> f65051x = kotlin.collections.u.q(EContextPaymentMethod.FIRST_NAME, "middleName", EContextPaymentMethod.LAST_NAME, "gender", "dateOfBirth", "mobileNumber", "phone");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<String> f65052y = kotlin.collections.u.q("town", "postalCode", "line1", "line2", "pobox");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final r1 userPrefUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.e0 kvLocationUpdateReceiver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<AccountUiState> _uiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountUiState> uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountPreferencesState> preferencesState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l30.m userController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m addressController;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m oauthManager;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 accountFormStepUseCase;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 editEmailFormStepUseCase;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 editPasswordFormStepUseCase;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final kc0.a1 pointsFormUseCase;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String appVersionString;

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$1", f = "AccountViewModel.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65067a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Application f65069c;

        /* JADX INFO: renamed from: ra0.m1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AccountViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$1$1", f = "AccountViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState;", "userState", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1021a extends kotlin.coroutines.jvm.internal.m implements z30.p<UserState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65070a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f65071b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m1 f65072c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Application f65073d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1021a(m1 m1Var, Application application, Continuation<? super C1021a> continuation) {
                super(2, continuation);
                this.f65072c = m1Var;
                this.f65073d = application;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(UserState userState, Continuation<? super l30.j0> continuation) {
                return ((C1021a) create(userState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C1021a c1021a = new C1021a(this.f65072c, this.f65073d, continuation);
                c1021a.f65071b = obj;
                return c1021a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                List<x0> listC;
                String pointsBalance;
                Object value2;
                PersonalInformation personalInformation;
                Object value3;
                UserState userState = (UserState) this.f65071b;
                q30.b.f();
                if (this.f65070a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (kotlin.jvm.internal.s.e(userState, UserState.Loading.INSTANCE)) {
                    i70.b0 b0Var = this.f65072c._uiState;
                    do {
                        value3 = b0Var.getValue();
                    } while (!b0Var.d(value3, AccountUiState.b((AccountUiState) value3, kotlin.coroutines.jvm.internal.b.a(true), false, null, null, null, null, null, null, null, false, false, null, 4094, null)));
                } else {
                    if (!(userState instanceof UserState.Result)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i70.b0 b0Var2 = this.f65072c._uiState;
                    do {
                        value = b0Var2.getValue();
                    } while (!b0Var2.d(value, AccountUiState.b((AccountUiState) value, kotlin.coroutines.jvm.internal.b.a(true), false, null, null, null, null, null, null, null, false, false, null, 4094, null)));
                    User user = ((UserState.Result) userState).getUser();
                    String firstName = user != null ? user.getFirstName() : null;
                    boolean zIsLoggedUser = OAuthManagerExtKt.isLoggedUser(this.f65073d);
                    boolean zE = user != null ? kotlin.jvm.internal.s.e(user.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true)) : false;
                    boolean z11 = ((user == null || (personalInformation = user.getPersonalInformation()) == null) ? false : kotlin.jvm.internal.s.e(personalInformation.isBabyClubAllowed(), kotlin.coroutines.jvm.internal.b.a(true))) && !C1441v.a(user);
                    if (!zIsLoggedUser) {
                        listC = y0.f65322a.b(this.f65072c.appVersionString);
                    } else if (zE) {
                        y0 y0Var = y0.f65322a;
                        String str = this.f65072c.appVersionString;
                        LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
                        if (loyaltyInformation == null || (pointsBalance = loyaltyInformation.getPointsBalance()) == null) {
                            pointsBalance = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
                        }
                        listC = y0Var.d(str, z11, firstName, pointsBalance);
                    } else {
                        listC = y0.f65322a.c(this.f65072c.appVersionString, z11, firstName);
                    }
                    List<x0> list = listC;
                    i70.b0 b0Var3 = this.f65072c._uiState;
                    do {
                        value2 = b0Var3.getValue();
                    } while (!b0Var3.d(value2, AccountUiState.b((AccountUiState) value2, kotlin.coroutines.jvm.internal.b.a(false), false, kotlin.coroutines.jvm.internal.b.a(zIsLoggedUser), kotlin.coroutines.jvm.internal.b.a(zE), null, null, list, null, null, false, false, null, 4018, null)));
                    if (zIsLoggedUser) {
                        this.f65072c.g0(user);
                    }
                    this.f65072c.f0();
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Application application, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65069c = application;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new a(this.f65069c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f65067a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<UserState> userState = UserRepository.INSTANCE.getUserState();
                C1021a c1021a = new C1021a(m1.this, this.f65069c, null);
                this.f65067a = 1;
                if (i70.i.j(userState, c1021a, this) == objF) {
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

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$deleteAccount$1", f = "AccountViewModel.kt", l = {154, 157}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f65075b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
        
            if (r4.Q(r19) == r1) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                r19 = this;
                r0 = r19
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f65075b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L27
                if (r2 == r4) goto L21
                if (r2 != r3) goto L19
                java.lang.Object r1 = r0.f65074a
                ra0.q1 r1 = (ra0.q1) r1
                l30.v.b(r20)
                goto L8f
            L19:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L21:
                l30.v.b(r20)
                r2 = r20
                goto L35
            L27:
                l30.v.b(r20)
                ra0.m1 r2 = ra0.m1.this
                r0.f65075b = r4
                java.lang.Object r2 = ra0.m1.M(r2, r0)
                if (r2 != r1) goto L35
                goto L59
            L35:
                ra0.q1 r2 = (ra0.q1) r2
                ra0.q1$b r4 = ra0.q1.b.f65161a
                boolean r4 = kotlin.jvm.internal.s.e(r2, r4)
                if (r4 == 0) goto L5a
                e90.a r4 = e90.a.f25306a
                i80.f r5 = new i80.f
                r5.<init>()
                r4.a(r5)
                ra0.m1 r4 = ra0.m1.this
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r2)
                r0.f65074a = r2
                r0.f65075b = r3
                java.lang.Object r2 = ra0.m1.B(r4, r0)
                if (r2 != r1) goto L8f
            L59:
                return r1
            L5a:
                boolean r1 = r2 instanceof ra0.q1.Error
                if (r1 == 0) goto L8d
                ra0.m1 r1 = ra0.m1.this
                i70.b0 r1 = ra0.m1.L(r1)
            L64:
                java.lang.Object r3 = r1.getValue()
                r4 = r3
                ra0.e1 r4 = (ra0.AccountUiState) r4
                r5 = r2
                ra0.q1$a r5 = (ra0.q1.Error) r5
                java.lang.Throwable r9 = r5.getException()
                r17 = 4079(0xfef, float:5.716E-42)
                r18 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                ra0.e1 r4 = ra0.AccountUiState.b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                boolean r3 = r1.d(r3, r4)
                if (r3 == 0) goto L64
                goto L8f
            L8d:
                if (r2 != 0) goto Lbd
            L8f:
                ra0.m1 r1 = ra0.m1.this
                i70.b0 r1 = ra0.m1.L(r1)
            L95:
                java.lang.Object r2 = r1.getValue()
                r3 = r2
                ra0.e1 r3 = (ra0.AccountUiState) r3
                r4 = 0
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r4)
                r16 = 4094(0xffe, float:5.737E-42)
                r17 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                ra0.e1 r3 = ra0.AccountUiState.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                boolean r2 = r1.d(r2, r3)
                if (r2 == 0) goto L95
                l30.j0 r1 = l30.j0.f45804a
                return r1
            Lbd:
                kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
                r1.<init>()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.m1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel", f = "AccountViewModel.kt", l = {200}, m = "deleteUser", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65077a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65079c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65077a = obj;
            this.f65079c |= Integer.MIN_VALUE;
            return m1.this.Q(this);
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$getStaticForms$1", f = "AccountViewModel.kt", l = {228, 229}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65080a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (kc0.a1.u(r3, r4, null, false, null, r8, 14, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r12.f65080a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r13)
                goto L52
            L12:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1a:
                l30.v.b(r13)
                r8 = r12
                goto L3b
            L1f:
                l30.v.b(r13)
                ra0.m1 r13 = ra0.m1.this
                kc0.a1 r4 = r13.getEditEmailFormStepUseCase()
                da0.g r5 = da0.g.CHANGE_EMAIL_FORM
                r12.f65080a = r3
                r6 = 0
                r7 = 0
                r8 = 0
                r10 = 14
                r11 = 0
                r9 = r12
                java.lang.Object r13 = kc0.a1.u(r4, r5, r6, r7, r8, r9, r10, r11)
                r8 = r9
                if (r13 != r0) goto L3b
                goto L51
            L3b:
                ra0.m1 r13 = ra0.m1.this
                kc0.a1 r3 = r13.getEditPasswordFormStepUseCase()
                da0.g r4 = da0.g.CHANGE_PASSWORD_FORM
                r8.f65080a = r2
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 14
                r10 = 0
                java.lang.Object r13 = kc0.a1.u(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r13 != r0) goto L52
            L51:
                return r0
            L52:
                l30.j0 r13 = l30.j0.f45804a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.m1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$getSuggestedAddress$1", f = "AccountViewModel.kt", l = {308}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65082a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FormStepUIState f65084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<Field> f65085d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(FormStepUIState formStepUIState, List<Field> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f65084c = formStepUIState;
            this.f65085d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new f(this.f65084c, this.f65085d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object addressSuggestion$default;
            AddressSuggestion addressSuggestion;
            List<Address> suggestedAddresses;
            Address address;
            Object next;
            Object objF = q30.b.f();
            int i11 = this.f65082a;
            Object obj2 = null;
            if (i11 == 0) {
                l30.v.b(obj);
                AddressController addressControllerS = m1.this.S();
                SnapshotStateMap<String, Object> snapshotStateMapK = this.f65084c.k();
                Object obj3 = snapshotStateMapK != null ? snapshotStateMapK.get("postalCode") : null;
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    return l30.j0.f45804a;
                }
                Object obj4 = this.f65084c.k().get("line2");
                String str2 = obj4 instanceof String ? (String) obj4 : null;
                if (str2 == null) {
                    return l30.j0.f45804a;
                }
                Object obj5 = this.f65084c.k().get("country");
                String str3 = obj5 instanceof String ? (String) obj5 : null;
                if (str3 == null) {
                    return l30.j0.f45804a;
                }
                Address address2 = new Address(null, null, null, null, null, null, null, null, null, null, null, new Country(str3, null, 2, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, -268437505, 262127, null);
                this.f65082a = 1;
                addressSuggestion$default = AddressController.getAddressSuggestion$default(addressControllerS, address2, "current", null, this, 4, null);
                if (addressSuggestion$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                addressSuggestion$default = obj;
            }
            if (!((ResponseApi) addressSuggestion$default).isSuccessful()) {
                addressSuggestion$default = null;
            }
            ResponseApi responseApi = (ResponseApi) addressSuggestion$default;
            if (responseApi != null && (addressSuggestion = (AddressSuggestion) responseApi.getBody()) != null && (suggestedAddresses = addressSuggestion.getSuggestedAddresses()) != null && (address = (Address) kotlin.collections.u.u0(suggestedAddresses)) != null) {
                m1 m1Var = m1.this;
                List<Field> list = this.f65085d;
                String town = address.getTown();
                if (town != null) {
                    kc0.a1 accountFormStepUseCase = m1Var.getAccountFormStepUseCase();
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.s.e(((Field) next).getName(), "town")) {
                            break;
                        }
                    }
                    accountFormStepUseCase.y((Field) next, town);
                }
                String line1 = address.getLine1();
                if (line1 != null) {
                    kc0.a1 accountFormStepUseCase2 = m1Var.getAccountFormStepUseCase();
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (kotlin.jvm.internal.s.e(((Field) next2).getName(), "line1")) {
                            obj2 = next2;
                            break;
                        }
                    }
                    accountFormStepUseCase2.y((Field) obj2, line1);
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$getUserLocation$2", f = "AccountViewModel.kt", l = {483}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65086a;

        /* JADX INFO: compiled from: AccountViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$getUserLocation$2$1", f = "AccountViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "Lcom/google/android/gms/maps/model/LatLng;", "it", "Ll30/j0;", "<anonymous>", "(Ljava/util/Map;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<Map<String, ? extends LatLng>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65088a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f65089b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m1 f65090c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m1 m1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f65090c = m1Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Map<String, LatLng> map, Continuation<? super l30.j0> continuation) {
                return ((a) create(map, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f65090c, continuation);
                aVar.f65089b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                Set setEntrySet;
                Map map = (Map) this.f65089b;
                q30.b.f();
                if (this.f65088a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                Map.Entry entry = (map == null || (setEntrySet = map.entrySet()) == null) ? null : (Map.Entry) kotlin.collections.u.t0(setEntrySet);
                LatLng latLng = entry != null ? (LatLng) entry.getValue() : null;
                i70.b0 b0Var = this.f65090c._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, AccountUiState.b((AccountUiState) value, null, latLng == null, null, null, null, null, null, null, null, false, false, latLng, 2045, null)));
                return l30.j0.f45804a;
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f65086a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0<Map<String, LatLng>> b0VarC = m1.this.kvLocationUpdateReceiver.c();
                a aVar = new a(m1.this, null);
                this.f65086a = 1;
                if (i70.i.j(b0VarC, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$loadAccountForm$1", f = "AccountViewModel.kt", l = {278}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ User f65094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ m1 f65095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(User user, m1 m1Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f65094d = user;
            this.f65095e = m1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SnapshotStateMap l(List list, SnapshotStateMap snapshotStateMap) {
            Object next;
            String defaultValue;
            if (!snapshotStateMap.containsKey("postalCode") && !snapshotStateMap.containsKey("town") && !snapshotStateMap.containsKey("line1") && !snapshotStateMap.containsKey("line2") && !snapshotStateMap.containsKey("pobox")) {
                snapshotStateMap.remove("country");
                return snapshotStateMap;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(((Field) next).getName(), "country")) {
                    break;
                }
            }
            Field field = (Field) next;
            if (field != null && (defaultValue = field.getDefaultValue()) != null) {
                snapshotStateMap.put("country", defaultValue);
            }
            return snapshotStateMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f65094d, this.f65095e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:83:0x0133  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 359
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.m1.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$reloadUserData$1", f = "AccountViewModel.kt", l = {239}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65096a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f65096a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (OAuthManagerExtKt.isLoggedUser(m1.this.T())) {
                    UserController userControllerD0 = m1.this.d0();
                    this.f65096a = 1;
                    if (UserController.getUser$default(userControllerD0, null, null, null, this, 7, null) == objF) {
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
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel", f = "AccountViewModel.kt", l = {173, 176, 192}, m = "sendEmailDeactivateAccount", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f65101d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f65103f;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65101d = obj;
            this.f65103f |= Integer.MIN_VALUE;
            return m1.this.j0(this);
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$submitLoyaltyPoints$1", f = "AccountViewModel.kt", l = {466, 469}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/user/ClaimedPointsResponse;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends ClaimedPointsResponse, ? extends gk0.y<? extends ClaimedPointsResponse>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f65106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f65107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f65108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f65109f;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends ClaimedPointsResponse, ? extends gk0.y<? extends ClaimedPointsResponse>>> continuation) {
            return ((k) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            k kVar = m1.this.new k(continuation);
            kVar.f65109f = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Map<String, ? extends Object> mapMapDataToDto$default;
            Step step;
            Map<String, Object> map;
            ResponseApi responseApi;
            FormStepUIState formStepUIState = (FormStepUIState) this.f65109f;
            Object objF = q30.b.f();
            int i11 = this.f65108e;
            if (i11 == 0) {
                l30.v.b(obj);
                Step stepC = formStepUIState.c();
                if (stepC == null) {
                    return null;
                }
                Map<String, Object> mapJ = formStepUIState.j();
                mapMapDataToDto$default = Step.mapDataToDto$default(stepC, mapJ, null, false, 6, null);
                UserController userControllerD0 = m1.this.d0();
                this.f65109f = kotlin.coroutines.jvm.internal.l.a(formStepUIState);
                this.f65104a = kotlin.coroutines.jvm.internal.l.a(stepC);
                this.f65105b = kotlin.coroutines.jvm.internal.l.a(mapJ);
                this.f65106c = kotlin.coroutines.jvm.internal.l.a(mapMapDataToDto$default);
                this.f65108e = 1;
                obj = userControllerD0.claimPoints("current", mapMapDataToDto$default, this);
                if (obj != objF) {
                    step = stepC;
                    map = mapJ;
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi = (ResponseApi) this.f65107d;
                l30.v.b(obj);
                e90.a.f25306a.a(new i80.h());
                return responseApi;
            }
            mapMapDataToDto$default = (Map) this.f65106c;
            map = (Map) this.f65105b;
            step = (Step) this.f65104a;
            l30.v.b(obj);
            ResponseApi responseApi2 = (ResponseApi) obj;
            if (!responseApi2.isSuccessful()) {
                return responseApi2;
            }
            UserController userControllerD02 = m1.this.d0();
            this.f65109f = kotlin.coroutines.jvm.internal.l.a(formStepUIState);
            this.f65104a = kotlin.coroutines.jvm.internal.l.a(step);
            this.f65105b = kotlin.coroutines.jvm.internal.l.a(map);
            this.f65106c = kotlin.coroutines.jvm.internal.l.a(mapMapDataToDto$default);
            this.f65107d = responseApi2;
            this.f65108e = 2;
            if (UserController.getUser$default(userControllerD02, null, null, null, this, 7, null) != objF) {
                responseApi = responseApi2;
                e90.a.f25306a.a(new i80.h());
                return responseApi;
            }
            return objF;
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$trackPersonalDataAnalytics$1", f = "AccountViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f65112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f65113c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Map<String, Object> map, Map<String, Object> map2, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f65112b = map;
            this.f65113c = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f65112b, this.f65113c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z11;
            q30.b.f();
            if (this.f65111a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            Map<String, Object> map = this.f65112b;
            Map<String, Object> map2 = this.f65113c;
            boolean z12 = true;
            if (map.isEmpty()) {
                z11 = false;
            } else {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (m1.f65051x.contains(key)) {
                        if (!kotlin.jvm.internal.s.e(map2 != null ? map2.get(key) : null, value)) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
            }
            Map<String, Object> map3 = this.f65112b;
            Map<String, Object> map4 = this.f65113c;
            if (map3.isEmpty()) {
                z12 = false;
            } else {
                for (Map.Entry<String, Object> entry2 : map3.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (m1.f65052y.contains(key2)) {
                        if (!kotlin.jvm.internal.s.e(map4 != null ? map4.get(key2) : null, value2)) {
                            break;
                        }
                    }
                }
                z12 = false;
            }
            if (z11) {
                e90.a.f25306a.a(new i80.e());
            }
            if (z12) {
                e90.a.f25306a.a(new i80.i("my_account"));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$triggerDeleteAccountConfirmationDialog$1", f = "AccountViewModel.kt", l = {213}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65114a;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m1.this.new m(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f65114a;
            if (i11 == 0) {
                l30.v.b(obj);
                m1.this._uiState.setValue(AccountUiState.b((AccountUiState) m1.this._uiState.getValue(), null, false, null, null, null, null, null, null, null, true, false, null, 3583, null));
                this.f65114a = 1;
                if (f70.y0.b(3000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            m1.this._uiState.setValue(AccountUiState.b((AccountUiState) m1.this._uiState.getValue(), null, false, null, null, null, null, null, null, null, false, true, null, 2559, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$updateEmail$1$1", f = "AccountViewModel.kt", l = {394, 402, 409}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f65118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f65119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f65120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f65121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f65122g;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>> continuation) {
            return ((n) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            n nVar = m1.this.new n(continuation);
            nVar.f65122g = obj;
            return nVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0152, code lost:
        
            if (r0 == r8) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0158  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.m1.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$updatePassword$1$1", f = "AccountViewModel.kt", l = {432, 439, 446}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f65126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f65127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f65128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f65129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f65130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f65131h;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends Object, ? extends gk0.y<? extends Object>>> continuation) {
            return ((o) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            o oVar = m1.this.new o(continuation);
            oVar.f65131h = obj;
            return oVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x015f, code lost:
        
            if (r0 == r8) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0165  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 420
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.m1.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AccountViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountViewModel$updatePersonalData$1$1", f = "AccountViewModel.kt", l = {357}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkc0/y0;", "formState", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Ll30/j0;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lkc0/y0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends l30.j0, ? extends gk0.y<? extends l30.j0>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f65135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f65136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f65137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f65138f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f65139g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f65140h;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FormStepUIState formStepUIState, Continuation<? super ResponseApi<? extends l30.j0, ? extends gk0.y<? extends l30.j0>>> continuation) {
            return ((p) create(formStepUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            p pVar = m1.this.new p(continuation);
            pVar.f65140h = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            SnapshotStateMap<String, Object> snapshotStateMapK;
            Object objUpdateUser$default;
            SnapshotStateMap<String, Object> snapshotStateMap;
            FormStepUIState formStepUIState = (FormStepUIState) this.f65140h;
            Object objF = q30.b.f();
            int i11 = this.f65139g;
            if (i11 == 0) {
                l30.v.b(obj);
                Step stepC = formStepUIState.c();
                if (stepC == null) {
                    return null;
                }
                SnapshotStateMap<String, Object> snapshotStateMapI = formStepUIState.i();
                snapshotStateMapK = formStepUIState.k();
                if (snapshotStateMapK == null) {
                    return null;
                }
                int i12 = (m1.this.getAccountFormStepUseCase().getFormID() != da0.g.EDIT_PROFILE_WITHOUT_ADDRESS_FORM || snapshotStateMapK.containsKey("postalCode") || snapshotStateMapK.containsKey("town") || snapshotStateMapK.containsKey("line1") || snapshotStateMapK.containsKey("line2") || snapshotStateMapK.containsKey("pobox")) ? 0 : 1;
                Map<String, Object> mapJ = formStepUIState.j();
                Map mapMapDataToDto$default = Step.mapDataToDto$default(stepC, mapJ, null, false, 6, null);
                if (i12 != 0) {
                    mapMapDataToDto$default = kotlin.collections.r0.w(mapMapDataToDto$default);
                    mapMapDataToDto$default.remove("deliveryCountry");
                    Object obj2 = mapMapDataToDto$default.get("defaultAddress");
                    Map map = kotlin.jvm.internal.u0.o(obj2) ? (Map) obj2 : null;
                    if (map != null) {
                        kotlin.jvm.internal.u0.d(map).remove("country");
                    }
                }
                Map map2 = mapMapDataToDto$default;
                UserController userControllerD0 = m1.this.d0();
                this.f65140h = kotlin.coroutines.jvm.internal.l.a(formStepUIState);
                this.f65133a = kotlin.coroutines.jvm.internal.l.a(stepC);
                this.f65134b = snapshotStateMapI;
                this.f65135c = snapshotStateMapK;
                this.f65136d = kotlin.coroutines.jvm.internal.l.a(mapJ);
                this.f65137e = kotlin.coroutines.jvm.internal.l.a(map2);
                this.f65138f = i12;
                this.f65139g = 1;
                objUpdateUser$default = UserController.updateUser$default(userControllerD0, map2, null, this, 2, null);
                if (objUpdateUser$default == objF) {
                    return objF;
                }
                snapshotStateMap = snapshotStateMapI;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SnapshotStateMap<String, Object> snapshotStateMap2 = (SnapshotStateMap) this.f65135c;
                snapshotStateMap = (SnapshotStateMap) this.f65134b;
                l30.v.b(obj);
                snapshotStateMapK = snapshotStateMap2;
                objUpdateUser$default = obj;
            }
            ResponseApi responseApi = (ResponseApi) objUpdateUser$default;
            if (responseApi.isSuccessful()) {
                m1.this.m0(snapshotStateMap, snapshotStateMapK);
            }
            return responseApi;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Application app2, r1 userPrefUseCase, nl.kruidvat.customer.utils.e0 kvLocationUpdateReceiver, na0.k configurationsRepository) {
        AccountUiState value;
        y0 y0Var;
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(userPrefUseCase, "userPrefUseCase");
        kotlin.jvm.internal.s.i(kvLocationUpdateReceiver, "kvLocationUpdateReceiver");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        this.userPrefUseCase = userPrefUseCase;
        this.kvLocationUpdateReceiver = kvLocationUpdateReceiver;
        this.configurationsRepository = configurationsRepository;
        i70.b0<AccountUiState> b0VarA = i70.r0.a(new AccountUiState(null, false, null, null, null, null, null, null, null, false, false, null, 4095, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.preferencesState = userPrefUseCase.g();
        this.userController = l30.n.b(new z30.a() { // from class: ra0.j1
            @Override // z30.a
            public final Object invoke() {
                return m1.u0();
            }
        });
        this.addressController = l30.n.b(new z30.a() { // from class: ra0.k1
            @Override // z30.a
            public final Object invoke() {
                return m1.O();
            }
        });
        this.oauthManager = l30.n.b(new z30.a() { // from class: ra0.l1
            @Override // z30.a
            public final Object invoke() {
                return m1.h0();
            }
        });
        this.accountFormStepUseCase = new kc0.a1(0, false, null, 7, null);
        this.editEmailFormStepUseCase = new kc0.a1(0, false, null, 7, null);
        this.editPasswordFormStepUseCase = new kc0.a1(0, false, null, 7, null);
        this.pointsFormUseCase = new kc0.a1(0, false, null, 7, null);
        kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.f45130a;
        String string = app2.getString(nl.kruidvat.voordeelkaart.R.string.footer_app_version);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"6.7.0", "670039", KVApp.INSTANCE.get().H()}, 3));
        kotlin.jvm.internal.s.h(str, "format(...)");
        this.appVersionString = str;
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new a(app2, null), 2, null);
        do {
            value = b0VarA.getValue();
            y0Var = y0.f65322a;
        } while (!b0VarA.d(value, AccountUiState.b(value, null, false, null, null, null, y0Var.a(), null, y0Var.e(), y0Var.f(), false, false, null, 3679, null)));
        a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddressController O() {
        return KVApp.INSTANCE.getApis().getAddressController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(kotlin.coroutines.Continuation<? super l30.j0> r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            boolean r2 = r1 instanceof ra0.m1.d
            if (r2 == 0) goto L17
            r2 = r1
            ra0.m1$d r2 = (ra0.m1.d) r2
            int r3 = r2.f65079c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f65079c = r3
            goto L1c
        L17:
            ra0.m1$d r2 = new ra0.m1$d
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f65077a
            java.lang.Object r3 = q30.b.f()
            int r4 = r2.f65079c
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L36
            if (r4 != r6) goto L2e
            l30.v.b(r1)
            goto L46
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L36:
            l30.v.b(r1)
            com.ovolab.asw.consumer2.network.network.controller.UserController r1 = r0.d0()
            r2.f65079c = r6
            java.lang.Object r1 = com.ovolab.asw.consumer2.network.network.controller.UserController.deleteUser$default(r1, r5, r2, r6, r5)
            if (r1 != r3) goto L46
            return r3
        L46:
            com.ovolab.asw.consumer2.network.network.ResponseApi r1 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r1
            boolean r2 = r1.isSuccessful()
            if (r2 == 0) goto L5d
            com.ovolab.asw.consumer2.network.network.controller.UserController r1 = r0.d0()
            android.app.Application r2 = r0.T()
            r1.logout(r2)
            r0.n0()
            goto L93
        L5d:
            i70.b0<ra0.e1> r2 = r0._uiState
        L5f:
            java.lang.Object r3 = r2.getValue()
            r6 = r3
            ra0.e1 r6 = (ra0.AccountUiState) r6
            java.lang.Throwable r11 = new java.lang.Throwable
            com.ovolab.asw.consumer2.network.model.error.ApiError r4 = r1.getError()
            if (r4 == 0) goto L73
            java.lang.String r4 = r4.getError()
            goto L74
        L73:
            r4 = r5
        L74:
            r11.<init>(r4)
            r19 = 4079(0xfef, float:5.716E-42)
            r20 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            ra0.e1 r4 = ra0.AccountUiState.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r3 = r2.d(r3, r4)
            if (r3 == 0) goto L5f
        L93:
            l30.j0 r1 = l30.j0.f45804a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.m1.Q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AddressController S() {
        return (AddressController) this.addressController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application T() {
        return t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OAuthManager X() {
        return (OAuthManager) this.oauthManager.getValue();
    }

    private final void a0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new e(null), 2, null);
        kc0.a1.s(this.pointsFormUseCase, ((KVApp) t()).getFormManager().getFormById(da0.g.ADD_POINTS.getFormID()), null, false, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController d0() {
        return (UserController) this.userController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        this.userPrefUseCase.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthManager h0() {
        return KVApp.INSTANCE.getOauth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j0(kotlin.coroutines.Continuation<? super ra0.q1> r8) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.m1.j0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b2 m0(Map<String, Object> originalData, Map<String, Object> updatedData) {
        return f70.k.d(androidx.view.e1.a(this), null, null, new l(updatedData, originalData, null), 3, null);
    }

    private final void n0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new m(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p0(m1 m1Var, boolean z11) {
        if (z11) {
            m1Var.editEmailFormStepUseCase.x(androidx.view.e1.a(m1Var), m1Var.new n(null));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r0(m1 m1Var, boolean z11) {
        if (z11) {
            m1Var.editPasswordFormStepUseCase.x(androidx.view.e1.a(m1Var), m1Var.new o(null));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t0(m1 m1Var, boolean z11) {
        if (z11) {
            m1Var.accountFormStepUseCase.x(androidx.view.e1.a(m1Var), m1Var.new p(null));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserController u0() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    public final void P() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new c(null), 2, null);
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final kc0.a1 getAccountFormStepUseCase() {
        return this.accountFormStepUseCase;
    }

    public final Credentials U() {
        return OAuthManagerExtKt.getCredentials(KVApp.INSTANCE.getOauth());
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final kc0.a1 getEditEmailFormStepUseCase() {
        return this.editEmailFormStepUseCase;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final kc0.a1 getEditPasswordFormStepUseCase() {
        return this.editPasswordFormStepUseCase;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final kc0.a1 getPointsFormUseCase() {
        return this.pointsFormUseCase;
    }

    public final i70.p0<AccountPreferencesState> Z() {
        return this.preferencesState;
    }

    public final void b0() {
        FormStepUIState value = this.accountFormStepUseCase.o().getValue();
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new f(value, value.d(), null), 2, null);
    }

    public final i70.p0<AccountUiState> c0() {
        return this.uiState;
    }

    public final void e0() {
        AccountUiState value;
        if (this.kvLocationUpdateReceiver.d()) {
            i70.b0<AccountUiState> b0Var = this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, AccountUiState.b(value, null, true, null, null, null, null, null, null, null, false, false, null, 4093, null)));
            this.kvLocationUpdateReceiver.f();
            f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new g(null), 2, null);
        }
    }

    public final b2 g0(User user) {
        return f70.k.d(androidx.view.e1.a(this), null, null, new h(user, this, null), 3, null);
    }

    public final void i0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new i(null), 2, null);
    }

    public final void k0() {
        this.pointsFormUseCase.x(androidx.view.e1.a(this), new k(null));
    }

    public final void l0(ConsentTemplate consent) {
        kotlin.jvm.internal.s.i(consent, "consent");
        this.userPrefUseCase.j(consent);
    }

    public final void o0(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.editEmailFormStepUseCase.D(new z30.l() { // from class: ra0.h1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m1.p0(this.f65035a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void q0() {
        this.editPasswordFormStepUseCase.D(new z30.l() { // from class: ra0.g1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m1.r0(this.f65032a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void s0() {
        this.accountFormStepUseCase.D(new z30.l() { // from class: ra0.i1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m1.t0(this.f65038a, ((Boolean) obj).booleanValue());
            }
        });
    }
}
