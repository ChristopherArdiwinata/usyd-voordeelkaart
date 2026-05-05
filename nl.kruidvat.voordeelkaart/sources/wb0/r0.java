package wb0;

import android.app.Application;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestion;
import com.ovolab.asw.consumer2.network.model.address.Country;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.AddressController;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import com.ovolab.asw.consumer2.utils.Credentials;
import f70.y0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kc0.d1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateMap;
import nl.kruidvat.customer.app.core.KVApp;
import wb0.r0;

/* JADX INFO: compiled from: RegistrationViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lwb0/r0;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lnl/kruidvat/customer/app/ui/main/b;", "loginUseCase", "<init>", "(Landroid/app/Application;Lnl/kruidvat/customer/app/ui/main/b;)V", "", "isNewsletterSubscriber", "isMemberNewsletter", "isPhysicalLoyaltyCard", "isDigitalLoyalty", "isFromCheckout", "", "cardNumber", "Ll30/j0;", "O", "(ZZZZZLjava/lang/String;)V", "M", "(Z)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()V", "Lkc0/a1;", "formStepUseCase", "J", "(Lkc0/a1;)V", "N", "g", "Lnl/kruidvat/customer/app/ui/main/b;", "Li70/b0;", "Lwb0/p0;", "h", "Li70/b0;", "_uiState", "Li70/p0;", "i", "Li70/p0;", "K", "()Li70/p0;", "uiState", "Lkc0/d1;", "j", "Lkc0/d1;", "I", "()Lkc0/d1;", "formUseCase", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "k", "Ll30/m;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.ui.main.b loginUseCase;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<RegistrationUiState> _uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<RegistrationUiState> uiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final d1 formUseCase;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m userController;

    /* JADX INFO: compiled from: RegistrationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationViewModel$getSuggestedAddress$1", f = "RegistrationViewModel.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FormStepUIState f83821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AddressController f83822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a1 f83823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<Field> f83824e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FormStepUIState formStepUIState, AddressController addressController, a1 a1Var, List<Field> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83821b = formStepUIState;
            this.f83822c = addressController;
            this.f83823d = a1Var;
            this.f83824e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f83821b, this.f83822c, this.f83823d, this.f83824e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object addressSuggestion$default;
            AddressSuggestion addressSuggestion;
            List<Address> suggestedAddresses;
            Address address;
            Object next;
            Object objF = q30.b.f();
            int i11 = this.f83820a;
            Object obj2 = null;
            if (i11 == 0) {
                l30.v.b(obj);
                SnapshotStateMap<String, Object> snapshotStateMapK = this.f83821b.k();
                Object obj3 = snapshotStateMapK != null ? snapshotStateMapK.get("postalCode") : null;
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    return l30.j0.f45804a;
                }
                Object obj4 = this.f83821b.k().get("line2");
                String str2 = obj4 instanceof String ? (String) obj4 : null;
                if (str2 == null) {
                    return l30.j0.f45804a;
                }
                Object obj5 = this.f83821b.k().get("country");
                String str3 = obj5 instanceof String ? (String) obj5 : null;
                if (str3 == null) {
                    return l30.j0.f45804a;
                }
                Address address2 = new Address(null, null, null, null, null, null, null, null, null, null, null, new Country(str3, null, 2, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, -268437505, 262127, null);
                AddressController addressController = this.f83822c;
                this.f83820a = 1;
                addressSuggestion$default = AddressController.getAddressSuggestion$default(addressController, address2, User.ANONYMOUS_USER, null, this, 4, null);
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
                a1 a1Var = this.f83823d;
                List<Field> list = this.f83824e;
                String town = address.getTown();
                if (town != null) {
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
                    a1Var.y((Field) next, town);
                }
                String line1 = address.getLine1();
                if (line1 != null) {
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
                    a1Var.y((Field) obj2, line1);
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: RegistrationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationViewModel$loadForm$1", f = "RegistrationViewModel.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83826b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f83828d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83828d = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r0.this.new b(this.f83828d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83826b;
            if (i11 == 0) {
                l30.v.b(obj);
                if (r0.this.getFormUseCase().l().getValue().getForm() != null) {
                    return l30.j0.f45804a;
                }
                da0.g gVar = this.f83828d ? da0.g.MOBILE_CHECKOUT_REGISTRATION : da0.g.MOBILE_REGISTRATION;
                d1 formUseCase = r0.this.getFormUseCase();
                this.f83825a = kotlin.coroutines.jvm.internal.l.a(gVar);
                this.f83826b = 1;
                if (d1.p(formUseCase, gVar, null, null, this, 6, null) == objF) {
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

    /* JADX INFO: compiled from: RegistrationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationViewModel$signUp$2", f = "RegistrationViewModel.kt", l = {135}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f83831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f83832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f83833e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f83834f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f83835g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f83836h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f83838j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f83838j = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(r0 r0Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, ResponseApi responseApi, User user) {
            Object value;
            LoyaltyInformation loyaltyInformation;
            i70.b0 b0Var = r0Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, RegistrationUiState.b((RegistrationUiState) value, false, false, true, null, 1, null)));
            User user2 = (User) responseApi.getBody();
            String cardNumber = (user2 == null || (loyaltyInformation = user2.getLoyaltyInformation()) == null) ? null : loyaltyInformation.getCardNumber();
            if (cardNumber == null) {
                cardNumber = "";
            }
            r0Var.O(z11, z12, z13, z14, z15, cardNumber);
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 n(r0 r0Var) {
            Object value;
            i70.b0 b0Var = r0Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, RegistrationUiState.b((RegistrationUiState) value, false, false, false, null, 9, null)));
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r0.this.new c(this.f83838j, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v2, types: [int] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6 */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            String str;
            String str2;
            boolean zE;
            final boolean z11;
            int i11;
            ?? r62;
            Object value;
            RegistrationUiState registrationUiState;
            String formattedErrorBody;
            Object objF = q30.b.f();
            int i12 = this.f83836h;
            if (i12 == 0) {
                l30.v.b(obj);
                Map<String, ? extends Object> mapG = r0.this.getFormUseCase().g();
                Object objH = r0.this.getFormUseCase().h("uid");
                str = objH instanceof String ? (String) objH : null;
                if (str == null) {
                    return l30.j0.f45804a;
                }
                Object objH2 = r0.this.getFormUseCase().h("password");
                str2 = objH2 instanceof String ? (String) objH2 : null;
                if (str2 == null) {
                    return l30.j0.f45804a;
                }
                Object obj2 = mapG.get("preferencesInformation");
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                ?? E = map != null ? kotlin.jvm.internal.s.e(map.get("newsletter"), kotlin.coroutines.jvm.internal.b.a(true)) : 0;
                Object obj3 = mapG.get("preferencesInformation");
                Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
                zE = kotlin.jvm.internal.s.e(map2 != null ? map2.get("receiveOffers") : null, "FLEXIBLE");
                Object obj4 = mapG.get("loyaltyInformation");
                Map map3 = obj4 instanceof Map ? (Map) obj4 : null;
                int i13 = !kotlin.jvm.internal.s.e(map3 != null ? map3.get("loyaltyOptions") : null, "NO_LOYALTY") ? 1 : 0;
                Object obj5 = mapG.get("loyaltyInformation");
                Map map4 = obj5 instanceof Map ? (Map) obj5 : null;
                boolean zE2 = kotlin.jvm.internal.s.e(map4 != null ? map4.get("loyaltyOptions") : null, "DIGITAL_LOYALTY");
                UserController userControllerL = r0.this.L();
                Credentials credentials = new Credentials(str, str2);
                this.f83829a = kotlin.coroutines.jvm.internal.l.a(mapG);
                this.f83830b = str;
                this.f83831c = str2;
                this.f83832d = E;
                this.f83834f = zE;
                this.f83833e = i13;
                this.f83835g = zE2;
                this.f83836h = 1;
                obj = userControllerL.registerUser(mapG, credentials, this);
                if (obj == objF) {
                    return objF;
                }
                z11 = zE2;
                i11 = i13;
                r62 = E;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z12 = this.f83835g;
                i11 = this.f83833e;
                zE = this.f83834f;
                int i14 = this.f83832d;
                str2 = (String) this.f83831c;
                str = (String) this.f83830b;
                l30.v.b(obj);
                z11 = z12;
                r62 = i14;
            }
            String str3 = str2;
            String str4 = str;
            final boolean z13 = zE;
            final ResponseApi responseApi = (ResponseApi) obj;
            if (responseApi.isSuccessful()) {
                nl.kruidvat.customer.app.ui.main.b bVar = r0.this.loginUseCase;
                ?? r42 = r62;
                final r0 r0Var = r0.this;
                final boolean z14 = r42 != 0;
                final boolean z15 = i11 != 0;
                final boolean z16 = this.f83838j;
                z30.l<? super User, l30.j0> lVar = new z30.l() { // from class: wb0.s0
                    @Override // z30.l
                    public final Object invoke(Object obj6) {
                        return r0.c.m(r0Var, z14, z13, z15, z11, z16, responseApi, (User) obj6);
                    }
                };
                final r0 r0Var2 = r0.this;
                bVar.l(str4, str3, lVar, new z30.a() { // from class: wb0.t0
                    @Override // z30.a
                    public final Object invoke() {
                        return r0.c.n(r0Var2);
                    }
                });
            } else {
                i70.b0 b0Var = r0.this._uiState;
                do {
                    value = b0Var.getValue();
                    registrationUiState = (RegistrationUiState) value;
                    formattedErrorBody = responseApi.getFormattedErrorBody();
                } while (!b0Var.d(value, RegistrationUiState.b(registrationUiState, false, false, false, (formattedErrorBody == null || responseApi.isSuccessful()) ? null : formattedErrorBody, 1, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: RegistrationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationViewModel$trackRegistration$1", f = "RegistrationViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f83840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f83841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f83842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f83843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f83844f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f83845g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z11, String str, boolean z12, boolean z13, boolean z14, boolean z15, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f83840b = z11;
            this.f83841c = str;
            this.f83842d = z12;
            this.f83843e = z13;
            this.f83844f = z14;
            this.f83845g = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f83840b, this.f83841c, this.f83842d, this.f83843e, this.f83844f, this.f83845g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83839a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e90.a aVar = e90.a.f25306a;
            aVar.a(new b90.a(this.f83840b ? "checkout" : "form_page"));
            e80.a aVar2 = e80.a.f25052a;
            aVar2.d(this.f83841c, this.f83842d);
            if (this.f83843e) {
                aVar2.a(this.f83841c);
                aVar.a(new q80.a());
            }
            if (this.f83844f) {
                aVar.a(new t80.b("regular", "registration"));
            }
            if (this.f83845g) {
                aVar.a(new t80.b("kruidvat_club", "registration"));
            }
            if (this.f83842d) {
                aVar.a(new t80.a("registration"));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: RegistrationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationViewModel$triggerPasswordResetConfirmation$1", f = "RegistrationViewModel.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83846a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r0.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83846a;
            if (i11 == 0) {
                l30.v.b(obj);
                r0.this._uiState.setValue(RegistrationUiState.b((RegistrationUiState) r0.this._uiState.getValue(), true, false, false, null, 14, null));
                this.f83846a = 1;
                if (y0.b(5000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            r0.this._uiState.setValue(RegistrationUiState.b((RegistrationUiState) r0.this._uiState.getValue(), false, false, false, null, 14, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Application app2, nl.kruidvat.customer.app.ui.main.b loginUseCase) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(loginUseCase, "loginUseCase");
        this.loginUseCase = loginUseCase;
        i70.b0<RegistrationUiState> b0VarA = i70.r0.a(new RegistrationUiState(false, false, false, null, 15, null));
        this._uiState = b0VarA;
        this.uiState = b0VarA;
        this.formUseCase = new d1(null, false, 3, null);
        this.userController = l30.n.b(new z30.a() { // from class: wb0.q0
            @Override // z30.a
            public final Object invoke() {
                return r0.Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController L() {
        return (UserController) this.userController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(boolean isNewsletterSubscriber, boolean isMemberNewsletter, boolean isPhysicalLoyaltyCard, boolean isDigitalLoyalty, boolean isFromCheckout, String cardNumber) {
        f70.k.d(e1.a(this), f70.e1.b(), null, new d(isFromCheckout, cardNumber, isPhysicalLoyaltyCard, isDigitalLoyalty, isNewsletterSubscriber, isMemberNewsletter, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserController Q() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final d1 getFormUseCase() {
        return this.formUseCase;
    }

    public final void J(a1 formStepUseCase) {
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        AddressController addressController = KVApp.INSTANCE.getApis().getAddressController();
        FormStepUIState value = formStepUseCase.o().getValue();
        f70.k.d(e1.a(this), f70.e1.b(), null, new a(value, addressController, formStepUseCase, value.d(), null), 2, null);
    }

    public final i70.p0<RegistrationUiState> K() {
        return this.uiState;
    }

    public final void M(boolean isFromCheckout) {
        f70.k.d(e1.a(this), f70.e1.b(), null, new b(isFromCheckout, null), 2, null);
    }

    public final void N(boolean isFromCheckout) {
        RegistrationUiState value;
        i70.b0<RegistrationUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, RegistrationUiState.b(value, false, true, false, null, 9, null)));
        f70.k.d(e1.a(this), f70.e1.b(), null, new c(isFromCheckout, null), 2, null);
    }

    public final void P() {
        f70.k.d(e1.a(this), f70.e1.a(), null, new e(null), 2, null);
    }
}
