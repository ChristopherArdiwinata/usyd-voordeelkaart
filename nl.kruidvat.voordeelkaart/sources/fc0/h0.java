package fc0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.LoyaltyController;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: BecomeMemberViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\rJ\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\rR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lfc0/h0;", "Lpa0/c;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function1;", "Lfc0/e0;", "stateUpdater", "Ll30/j0;", "N", "(Lz30/l;)V", "O", "()V", "Q", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "", "cardNumber", "G", "(Ljava/lang/String;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "I", "Lfc0/y0;", "requestState", "M", "(Lfc0/y0;)V", "J", "Li70/b0;", "g", "Li70/b0;", "_uiState", "Li70/p0;", "h", "Li70/p0;", "K", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<BecomeMemberState> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<BecomeMemberState> uiState;

    /* JADX INFO: compiled from: BecomeMemberViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberViewModel$2", f = "BecomeMemberViewModel.kt", l = {33, 39}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f29670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f29671b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return h0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fc0.h0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: BecomeMemberViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberViewModel$attachCard$1", f = "BecomeMemberViewModel.kt", l = {175}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f29673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f29674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f29675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f29676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f29677e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f29679g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29679g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return h0.this.new b(this.f29679g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objAttachLoyaltyCard;
            y0 y0Var;
            Object value2;
            BecomeMemberState becomeMemberState;
            y0 y0Var2;
            ResponseApi responseApi;
            Object objF = q30.b.f();
            int i11 = this.f29677e;
            if (i11 == 0) {
                l30.v.b(obj);
                y0 request = ((BecomeMemberState) h0.this._uiState.getValue()).getRequest();
                i70.b0 b0Var = h0.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BecomeMemberState.b((BecomeMemberState) value, false, false, false, false, y0.ACTIVATING, null, null, null, null, 463, null)));
                Form requestCardForm = ((BecomeMemberState) h0.this._uiState.getValue()).getRequestCardForm();
                if (requestCardForm == null) {
                    return l30.j0.f45804a;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Step> steps = requestCardForm.getSteps();
                h0 h0Var = h0.this;
                for (Step step : steps) {
                    linkedHashMap.putAll(Step.mapDataToDto$default(step, ((BecomeMemberState) h0Var._uiState.getValue()).g(step), kotlin.collections.u.n(), false, 4, null));
                }
                linkedHashMap.put("cardNumber", this.f29679g);
                Object obj2 = linkedHashMap.get("loyaltyInformation");
                kotlin.jvm.internal.s.g(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Map mapW = kotlin.collections.r0.w((Map) obj2);
                mapW.put("cardNumber", this.f29679g);
                linkedHashMap.put("loyaltyInformation", mapW);
                UserController userController = KVApp.INSTANCE.getApis().getUserController();
                this.f29673a = request;
                this.f29674b = kotlin.coroutines.jvm.internal.l.a(requestCardForm);
                this.f29675c = kotlin.coroutines.jvm.internal.l.a(linkedHashMap);
                this.f29676d = kotlin.coroutines.jvm.internal.l.a(mapW);
                this.f29677e = 1;
                objAttachLoyaltyCard = userController.attachLoyaltyCard(linkedHashMap, "current", this);
                if (objAttachLoyaltyCard == objF) {
                    return objF;
                }
                y0Var = request;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y0 y0Var3 = (y0) this.f29673a;
                l30.v.b(obj);
                objAttachLoyaltyCard = obj;
                y0Var = y0Var3;
            }
            ResponseApi responseApi2 = (ResponseApi) objAttachLoyaltyCard;
            i70.b0 b0Var2 = h0.this._uiState;
            String str = this.f29679g;
            do {
                value2 = b0Var2.getValue();
                becomeMemberState = (BecomeMemberState) value2;
                y0Var2 = responseApi2.isSuccessful() ? y0.ACTIVATED : y0Var;
                responseApi = !responseApi2.isSuccessful() ? responseApi2 : null;
            } while (!b0Var2.d(value2, BecomeMemberState.b(becomeMemberState, false, false, false, false, y0Var2, responseApi != null ? responseApi.getFormattedErrorBody() : null, str, null, null, 399, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BecomeMemberViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberViewModel$attachPhysicalCard$1", f = "BecomeMemberViewModel.kt", l = {225, 230}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f29680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f29681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f29682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f29683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f29684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f29685f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f29687h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f29687h = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return h0.this.new c(this.f29687h, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            y0 request;
            Object value;
            Object objUpdatePhysicalLoyalty;
            User user;
            Object objAttachLoyaltyCard;
            ResponseApi responseApi;
            Object value2;
            BecomeMemberState becomeMemberState;
            y0 y0Var;
            ResponseApi responseApi2;
            Object objF = q30.b.f();
            int i11 = this.f29685f;
            if (i11 == 0) {
                l30.v.b(obj);
                request = ((BecomeMemberState) h0.this._uiState.getValue()).getRequest();
                User user2 = KVApp.INSTANCE.getUser();
                i70.b0 b0Var = h0.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BecomeMemberState.b((BecomeMemberState) value, false, false, false, false, y0.ACTIVATING, null, null, null, null, 463, null)));
                if (user2 != null ? kotlin.jvm.internal.s.e(user2.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(false)) : false) {
                    Form requestCardForm = ((BecomeMemberState) h0.this._uiState.getValue()).getRequestCardForm();
                    if (requestCardForm == null) {
                        return l30.j0.f45804a;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<Step> steps = requestCardForm.getSteps();
                    h0 h0Var = h0.this;
                    for (Step step : steps) {
                        linkedHashMap.putAll(Step.mapDataToDto$default(step, ((BecomeMemberState) h0Var._uiState.getValue()).g(step), kotlin.collections.u.n(), false, 4, null));
                    }
                    linkedHashMap.put("cardNumber", this.f29687h);
                    Object obj2 = linkedHashMap.get("loyaltyInformation");
                    kotlin.jvm.internal.s.g(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    Map mapW = kotlin.collections.r0.w((Map) obj2);
                    mapW.put("cardNumber", this.f29687h);
                    linkedHashMap.put("loyaltyInformation", mapW);
                    UserController userController = KVApp.INSTANCE.getApis().getUserController();
                    this.f29680a = request;
                    this.f29681b = user2;
                    this.f29682c = kotlin.coroutines.jvm.internal.l.a(requestCardForm);
                    this.f29683d = kotlin.coroutines.jvm.internal.l.a(linkedHashMap);
                    this.f29684e = kotlin.coroutines.jvm.internal.l.a(mapW);
                    this.f29685f = 1;
                    objAttachLoyaltyCard = userController.attachLoyaltyCard(linkedHashMap, "current", this);
                    if (objAttachLoyaltyCard != objF) {
                        user = user2;
                        responseApi = (ResponseApi) objAttachLoyaltyCard;
                    }
                } else {
                    LoyaltyController loyaltyController = KVApp.INSTANCE.getApis().getLoyaltyController();
                    Map<String, ? extends Object> mapL = kotlin.collections.r0.l(l30.z.a("cardNumber", this.f29687h), l30.z.a("loyaltyInformation", new LoyaltyInformation(null, this.f29687h, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262141, null)), l30.z.a("loyaltyOptions", "PHYSICAL_LOYALTY"));
                    this.f29680a = request;
                    this.f29681b = user2;
                    this.f29685f = 2;
                    objUpdatePhysicalLoyalty = loyaltyController.updatePhysicalLoyalty("current", mapL, this);
                    if (objUpdatePhysicalLoyalty != objF) {
                        user = user2;
                        responseApi = (ResponseApi) objUpdatePhysicalLoyalty;
                    }
                }
                return objF;
            }
            if (i11 == 1) {
                user = (User) this.f29681b;
                request = (y0) this.f29680a;
                l30.v.b(obj);
                objAttachLoyaltyCard = obj;
                responseApi = (ResponseApi) objAttachLoyaltyCard;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                user = (User) this.f29681b;
                request = (y0) this.f29680a;
                l30.v.b(obj);
                objUpdatePhysicalLoyalty = obj;
                responseApi = (ResponseApi) objUpdatePhysicalLoyalty;
            }
            y0 y0Var2 = request;
            ResponseApi responseApi3 = responseApi;
            if (responseApi3.isSuccessful()) {
                e90.a aVar = e90.a.f25306a;
                aVar.a(new t80.a("form_page"));
                aVar.c(user);
            }
            i70.b0 b0Var2 = h0.this._uiState;
            do {
                value2 = b0Var2.getValue();
                becomeMemberState = (BecomeMemberState) value2;
                y0Var = responseApi3.isSuccessful() ? y0.ACTIVATED : y0Var2;
                responseApi2 = !responseApi3.isSuccessful() ? responseApi3 : null;
            } while (!b0Var2.d(value2, BecomeMemberState.b(becomeMemberState, false, false, false, false, y0Var, responseApi2 != null ? responseApi2.getFormattedErrorBody() : null, null, null, null, 463, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BecomeMemberViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberViewModel$requestCard$1", f = "BecomeMemberViewModel.kt", l = {107, R.styleable.AppCompatTheme_windowActionBarOverlay, 143}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f29688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f29689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f29690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f29691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f29692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f29693f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f29694g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f29695h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f29696i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f29697j;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return h0.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:71:0x02d2, code lost:
        
            if (com.ovolab.asw.consumer2.network.network.controller.UserController.getUser$default(r0, null, null, null, r4, 7, null) != r7) goto L73;
         */
        /* JADX WARN: Removed duplicated region for block: B:57:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x023c  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0241  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) {
            /*
                Method dump skipped, instruction units count: 731
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fc0.h0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Application app2) {
        BecomeMemberState value;
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        i70.b0<BecomeMemberState> b0VarA = i70.r0.a(new BecomeMemberState(false, false, false, false, null, null, null, null, null, 511, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        do {
            value = b0VarA.getValue();
        } while (!b0VarA.d(value, BecomeMemberState.b(value, false, false, false, true, null, null, null, null, null, 503, null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(null), 2, null);
    }

    private final void N(z30.l<? super BecomeMemberState, BecomeMemberState> stateUpdater) {
        BecomeMemberState value;
        BecomeMemberState becomeMemberStateInvoke;
        i70.b0<BecomeMemberState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            becomeMemberStateInvoke = stateUpdater.invoke(value);
        } while (!b0Var.d(value, BecomeMemberState.b(becomeMemberStateInvoke, false, false, becomeMemberStateInvoke.q(), false, null, null, null, null, null, 475, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BecomeMemberState P(BecomeMemberState current) {
        kotlin.jvm.internal.s.i(current, "current");
        return BecomeMemberState.b(current, false, !current.getIsOffersChecked(), false, false, null, null, null, null, null, 509, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BecomeMemberState R(BecomeMemberState current) {
        kotlin.jvm.internal.s.i(current, "current");
        return BecomeMemberState.b(current, !current.getIsTermsChecked(), false, false, false, null, null, null, null, null, 510, null);
    }

    public final void G(String cardNumber) {
        kotlin.jvm.internal.s.i(cardNumber, "cardNumber");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new b(cardNumber, null), 2, null);
    }

    public final void H(String cardNumber) {
        kotlin.jvm.internal.s.i(cardNumber, "cardNumber");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new c(cardNumber, null), 2, null);
    }

    public final void I() {
        BecomeMemberState value;
        i70.b0<BecomeMemberState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, BecomeMemberState.b(value, false, false, false, false, null, null, null, null, null, 479, null)));
    }

    public final void J() {
        BecomeMemberState value;
        i70.b0<BecomeMemberState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, BecomeMemberState.b(value, false, false, false, false, null, null, null, null, null, 479, null)));
    }

    public final i70.p0<BecomeMemberState> K() {
        return this.uiState;
    }

    public final void L() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new d(null), 2, null);
    }

    public final void M(y0 requestState) {
        kotlin.jvm.internal.s.i(requestState, "requestState");
        i70.b0<BecomeMemberState> b0Var = this._uiState;
        while (true) {
            BecomeMemberState value = b0Var.getValue();
            y0 y0Var = requestState;
            if (b0Var.d(value, BecomeMemberState.b(value, false, false, false, false, y0Var, null, null, null, null, 495, null))) {
                return;
            } else {
                requestState = y0Var;
            }
        }
    }

    public final void O() {
        N(new z30.l() { // from class: fc0.f0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h0.P((BecomeMemberState) obj);
            }
        });
    }

    public final void Q() {
        N(new z30.l() { // from class: fc0.g0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h0.R((BecomeMemberState) obj);
            }
        });
    }
}
