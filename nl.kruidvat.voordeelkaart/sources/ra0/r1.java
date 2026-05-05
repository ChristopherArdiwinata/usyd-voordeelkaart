package ra0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.ovolab.asw.consumer2.network.model.consent.Consent;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.network.controller.ConsentController;
import f70.w2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: UserPrefUseCase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lra0/r1;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentGrouped;", "consentsGroups", "Ll30/j0;", "i", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "()V", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", OTVendorUtils.CONSENT_TYPE, "j", "(Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;)V", "a", "Landroid/content/Context;", "Lf70/o0;", "b", "Lf70/o0;", "coroutineScope", "Li70/b0;", "Lra0/b1;", "c", "Li70/b0;", "_preferencesState", "Li70/p0;", "d", "Li70/p0;", "g", "()Li70/p0;", "preferencesState", "", "e", "Ljava/util/List;", "oldUserConsents", "Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "f", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "consentController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<AccountPreferencesState> _preferencesState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<AccountPreferencesState> preferencesState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<ConsentTemplate> oldUserConsents;

    /* JADX INFO: compiled from: UserPrefUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase$1", f = "UserPrefUseCase.kt", l = {50}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65204a;

        /* JADX INFO: renamed from: ra0.r1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserPrefUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase$1$1", f = "UserPrefUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lra0/b1;", "it", "", "<anonymous>", "(Lra0/b1;)Z"}, k = 3, mv = {2, 2, 0})
        static final class C1022a extends kotlin.coroutines.jvm.internal.m implements z30.p<AccountPreferencesState, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f65207b;

            C1022a(Continuation<? super C1022a> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AccountPreferencesState accountPreferencesState, Continuation<? super Boolean> continuation) {
                return ((C1022a) create(accountPreferencesState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C1022a c1022a = new C1022a(continuation);
                c1022a.f65207b = obj;
                return c1022a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                AccountPreferencesState accountPreferencesState = (AccountPreferencesState) this.f65207b;
                q30.b.f();
                if (this.f65206a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(accountPreferencesState.getIsLoading() || accountPreferencesState.c().isEmpty());
            }
        }

        /* JADX INFO: compiled from: UserPrefUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase$1$2", f = "UserPrefUseCase.kt", l = {49}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lra0/b1;", "it", "Ll30/j0;", "<anonymous>", "(Lra0/b1;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<AccountPreferencesState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65208a;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AccountPreferencesState accountPreferencesState, Continuation<? super l30.j0> continuation) {
                return ((b) create(accountPreferencesState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f65208a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f65208a = 1;
                    if (f70.y0.b(2000L, this) == objF) {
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

        /* JADX INFO: compiled from: UserPrefUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase$1$3", f = "UserPrefUseCase.kt", l = {50}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lra0/b1;", "it", "Ll30/j0;", "<anonymous>", "(Lra0/b1;)V"}, k = 3, mv = {2, 2, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<AccountPreferencesState, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65209a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f65210b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r1 f65211c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(r1 r1Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f65211c = r1Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AccountPreferencesState accountPreferencesState, Continuation<? super l30.j0> continuation) {
                return ((c) create(accountPreferencesState, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f65211c, continuation);
                cVar.f65210b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                AccountPreferencesState accountPreferencesState = (AccountPreferencesState) this.f65210b;
                Object objF = q30.b.f();
                int i11 = this.f65209a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    r1 r1Var = this.f65211c;
                    List<ConsentGrouped> listC = accountPreferencesState.c();
                    this.f65210b = kotlin.coroutines.jvm.internal.l.a(accountPreferencesState);
                    this.f65209a = 1;
                    if (r1Var.i(listC, this) == objF) {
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

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r1.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f65204a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarP = i70.i.P(i70.i.t(i70.i.u(r1.this.g(), new C1022a(null)), 1), new b(null));
                c cVar = new c(r1.this, null);
                this.f65204a = 1;
                if (i70.i.j(gVarP, cVar, this) == objF) {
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

    /* JADX INFO: compiled from: UserPrefUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase$getUserPreferences$2", f = "UserPrefUseCase.kt", l = {64, 70}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65214c;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r1.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01a9  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 491
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ra0.r1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: UserPrefUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.UserPrefUseCase", f = "UserPrefUseCase.kt", l = {199}, m = "savePreferences", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f65218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f65219d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f65221f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65219d = obj;
            this.f65221f |= Integer.MIN_VALUE;
            return r1.this.i(null, this);
        }
    }

    public r1(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
        f70.o0 o0VarA = f70.p0.a(f70.e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        i70.b0<AccountPreferencesState> b0VarA = i70.r0.a(new AccountPreferencesState(false, null, null, 7, null));
        this._preferencesState = b0VarA;
        this.preferencesState = i70.i.b(b0VarA);
        this.oldUserConsents = new ArrayList();
        f70.k.d(o0VarA, f70.e1.b(), null, new a(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConsentController f() {
        return KVApp.INSTANCE.getApis().getConsentController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.util.List<com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped> r12, kotlin.coroutines.Continuation<? super l30.j0> r13) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.r1.i(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i70.p0<AccountPreferencesState> g() {
        return this.preferencesState;
    }

    public final void h() {
        i70.b0<AccountPreferencesState> b0Var = this._preferencesState;
        while (!b0Var.d(b0Var.getValue(), new AccountPreferencesState(true, null, null, 6, null))) {
        }
        f70.k.d(this.coroutineScope, f70.e1.b(), null, new b(null), 2, null);
    }

    public final void j(ConsentTemplate consent) {
        AccountPreferencesState value;
        AccountPreferencesState accountPreferencesStateB;
        Consent currentConsent;
        Consent currentConsent2;
        ArrayList arrayList;
        Consent consentCopy$default;
        Boolean active;
        Boolean bool;
        Boolean active2;
        kotlin.jvm.internal.s.i(consent, "consent");
        i70.b0<AccountPreferencesState> b0Var = this._preferencesState;
        do {
            value = b0Var.getValue();
            AccountPreferencesState accountPreferencesState = value;
            List<ConsentGrouped> listC = accountPreferencesState.c();
            int i11 = 10;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listC, 10));
            List<String> switchOn = null;
            List<String> switchOff = null;
            for (ConsentGrouped consentGrouped : listC) {
                List<ConsentTemplate> consentTemplate = consentGrouped.getConsentTemplate();
                if (consentTemplate != null) {
                    arrayList = new ArrayList(kotlin.collections.u.y(consentTemplate, i11));
                    for (ConsentTemplate consentTemplate2 : consentTemplate) {
                        Consent currentConsent3 = consentTemplate2.getCurrentConsent();
                        if (currentConsent3 != null) {
                            if (kotlin.jvm.internal.s.e(consentTemplate2.getId(), consent.getId())) {
                                switchOn = consentTemplate2.getSwitchOn();
                                switchOff = consentTemplate2.getSwitchOff();
                                Consent currentConsent4 = consentTemplate2.getCurrentConsent();
                                if (currentConsent4 != null && (active2 = currentConsent4.getActive()) != null) {
                                    active = Boolean.valueOf(!active2.booleanValue());
                                    bool = active;
                                }
                                bool = null;
                            } else {
                                Consent currentConsent5 = consentTemplate2.getCurrentConsent();
                                if (currentConsent5 != null) {
                                    active = currentConsent5.getActive();
                                    bool = active;
                                }
                                bool = null;
                            }
                            consentCopy$default = Consent.copy$default(currentConsent3, bool, null, null, null, null, 30, null);
                        } else {
                            consentCopy$default = null;
                        }
                        arrayList.add(ConsentTemplate.copy$default(consentTemplate2, consentCopy$default, null, null, null, null, null, null, null, null, null, null, null, 4094, null));
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(ConsentGrouped.copy$default(consentGrouped, null, arrayList, 1, null));
                i11 = 10;
            }
            if (switchOn == null && switchOff == null) {
                accountPreferencesStateB = AccountPreferencesState.b(accountPreferencesState, false, null, arrayList2, 3, null);
            } else {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    List<ConsentTemplate> consentTemplate3 = ((ConsentGrouped) it.next()).getConsentTemplate();
                    if (consentTemplate3 != null) {
                        for (ConsentTemplate consentTemplate4 : consentTemplate3) {
                            String id2 = consentTemplate4.getId();
                            if (id2 != null) {
                                if (switchOn != null && switchOn.contains(id2) && (currentConsent2 = consentTemplate4.getCurrentConsent()) != null) {
                                    currentConsent2.setActive(Boolean.TRUE);
                                }
                                if (switchOff != null && switchOff.contains(id2) && (currentConsent = consentTemplate4.getCurrentConsent()) != null) {
                                    currentConsent.setActive(Boolean.FALSE);
                                }
                            }
                        }
                    }
                }
                accountPreferencesStateB = AccountPreferencesState.b(accountPreferencesState, false, null, arrayList2, 3, null);
            }
        } while (!b0Var.d(value, accountPreferencesStateB));
    }
}
