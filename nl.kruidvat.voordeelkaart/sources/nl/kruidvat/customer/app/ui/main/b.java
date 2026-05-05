package nl.kruidvat.customer.app.ui.main;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import da0.j;
import f70.e1;
import f70.k;
import f70.o0;
import f70.w2;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import na0.f;
import nl.kruidvat.customer.app.core.KVApp;
import z30.p;

/* JADX INFO: compiled from: LoginUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u0011\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0018\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001b\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\u001eJ\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u000204088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/b;", "", "Landroid/content/Context;", "context", "Lna0/f;", "cartRepository", "<init>", "(Landroid/content/Context;Lna0/f;)V", "", "email", "password", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "Ll30/j0;", "onSuccess", "Lkotlin/Function0;", "onError", "l", "(Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz30/a;)V", "", "couldShowClubPromoter", "Lda0/j;", "origin", "destination", "m", "(Ljava/lang/String;Ljava/lang/String;ZLda0/j;Lda0/j;)V", "user", "r", "(Lda0/j;Lda0/j;ZLcom/ovolab/asw/consumer2/network/model/user/User;)V", "t", "()V", "v", "url", "u", "(Ljava/lang/String;)V", "i", "q", "a", "Landroid/content/Context;", "b", "Lna0/f;", "Lf70/o0;", "c", "Lf70/o0;", "coroutineScope", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "d", "Ll30/m;", "k", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "Li70/b0;", "Lnl/kruidvat/customer/app/ui/main/a;", "e", "Li70/b0;", "_loginState", "Li70/p0;", "f", "Li70/p0;", "j", "()Li70/p0;", "loginState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f cartRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m userController;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b0<LoginState> _loginState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p0<LoginState> loginState;

    /* JADX INFO: compiled from: LoginUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.LoginUseCase$1", f = "LoginUseCase.kt", l = {R.styleable.AppCompatTheme_colorPrimaryDark}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54443a;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LoginUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.LoginUseCase$1$1", f = "LoginUseCase.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState;", "userState", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0853a extends kotlin.coroutines.jvm.internal.m implements p<UserState, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f54445a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f54446b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f54447c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f54448d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f54449e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f54450f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0853a(b bVar, Continuation<? super C0853a> continuation) {
                super(2, continuation);
                this.f54450f = bVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(UserState userState, Continuation<? super j0> continuation) {
                return ((C0853a) create(userState, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0853a c0853a = new C0853a(this.f54450f, continuation);
                c0853a.f54449e = obj;
                return c0853a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                LoginState loginState;
                String cardNumber;
                LoyaltyInformation loyaltyInformation;
                UserState userState = (UserState) this.f54449e;
                Object objF = q30.b.f();
                int i11 = this.f54448d;
                if (i11 == 0) {
                    v.b(obj);
                    UserState.Result result = userState instanceof UserState.Result ? (UserState.Result) userState : null;
                    if (result != null) {
                        b bVar = this.f54450f;
                        User user = result.getUser();
                        b0 b0Var = bVar._loginState;
                        do {
                            value = b0Var.getValue();
                            loginState = (LoginState) value;
                        } while (!b0Var.d(value, LoginState.b(loginState, false, null, null, user == null && loginState.getHasDoneWelcome() == null && loginState.getDestination() == null ? j.C0331j.f23731a : null, null, kotlin.coroutines.jvm.internal.b.a(user != null), null, 87, null)));
                        Context context = bVar.context;
                        if (user == null || (loyaltyInformation = user.getLoyaltyInformation()) == null || (cardNumber = loyaltyInformation.getCardNumber()) == null || !s.e(user.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true))) {
                            cardNumber = null;
                        }
                        this.f54449e = l.a(userState);
                        this.f54445a = l.a(result);
                        this.f54446b = l.a(user);
                        this.f54447c = 0;
                        this.f54448d = 1;
                        if (je0.d.b(context, cardNumber, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54443a;
            if (i11 == 0) {
                v.b(obj);
                p0<UserState> userState = UserRepository.INSTANCE.getUserState();
                C0853a c0853a = new C0853a(b.this, null);
                this.f54443a = 1;
                if (i.j(userState, c0853a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoginUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.LoginUseCase$login$3", f = "LoginUseCase.kt", l = {R.styleable.AppCompatTheme_selectableItemBackground, 102}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0854b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f54454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f54455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<User, j0> f54456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f54457g;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.b$b$a */
        /* JADX INFO: compiled from: LoginUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.LoginUseCase$login$3$1", f = "LoginUseCase.kt", l = {107}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54458a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f54459b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ User f54460c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, User user, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f54459b = bVar;
                this.f54460c = user;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f54459b, this.f54460c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                LoyaltyInformation loyaltyInformation;
                String cardNumber;
                Object objF = q30.b.f();
                int i11 = this.f54458a;
                if (i11 == 0) {
                    v.b(obj);
                    Context context = this.f54459b.context;
                    User user = this.f54460c;
                    String str = null;
                    if (user != null && (loyaltyInformation = user.getLoyaltyInformation()) != null && (cardNumber = loyaltyInformation.getCardNumber()) != null && s.e(this.f54460c.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true))) {
                        str = cardNumber;
                    }
                    this.f54458a = 1;
                    if (je0.d.b(context, str, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0854b(String str, String str2, b bVar, z30.l<? super User, j0> lVar, z30.a<j0> aVar, Continuation<? super C0854b> continuation) {
            super(2, continuation);
            this.f54453c = str;
            this.f54454d = str2;
            this.f54455e = bVar;
            this.f54456f = lVar;
            this.f54457g = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0854b(this.f54453c, this.f54454d, this.f54455e, this.f54456f, this.f54457g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0854b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
        
            if (r0 == r7) goto L17;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 532
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.main.b.C0854b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: LoginUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.LoginUseCase$onLoginSuccess$2", f = "LoginUseCase.kt", l = {220}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54461a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54461a;
            if (i11 == 0) {
                v.b(obj);
                f fVar = b.this.cartRepository;
                this.f54461a = 1;
                if (fVar.S(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public b(Context context, f cartRepository) {
        s.i(context, "context");
        s.i(cartRepository, "cartRepository");
        this.context = context;
        this.cartRepository = cartRepository;
        o0 o0VarA = f70.p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.userController = n.b(new z30.a() { // from class: pc0.b
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.ui.main.b.w();
            }
        });
        b0<LoginState> b0VarA = r0.a(new LoginState(false, null, null, null, null, null, null, 127, null));
        this._loginState = b0VarA;
        this.loginState = b0VarA;
        k.d(o0VarA, e1.b(), null, new a(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController k() {
        return (UserController) this.userController.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(b bVar, String str, String str2, z30.l lVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            aVar = new z30.a() { // from class: pc0.d
                @Override // z30.a
                public final Object invoke() {
                    return nl.kruidvat.customer.app.ui.main.b.o();
                }
            };
        }
        bVar.l(str, str2, lVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(b bVar, j jVar, j jVar2, boolean z11, User user) {
        s.i(user, "user");
        bVar.r(jVar, jVar2, z11, user);
        e90.a.f25306a.a(new p80.a());
        e80.a aVar = e80.a.f25052a;
        LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
        aVar.b(loyaltyInformation != null ? loyaltyInformation.getCardNumber() : null, s.e(user.getLoyalty(), Boolean.TRUE));
        return j0.f45804a;
    }

    public static /* synthetic */ void s(b bVar, j jVar, j jVar2, boolean z11, User user, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            user = KVApp.INSTANCE.getUser();
        }
        bVar.r(jVar, jVar2, z11, user);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserController w() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    public final void i() {
        LoginState value;
        b0<LoginState> b0Var = this._loginState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, LoginState.b(value, false, null, null, null, null, null, null, 63, null)));
    }

    public final p0<LoginState> j() {
        return this.loginState;
    }

    public final void l(String email, String password, z30.l<? super User, j0> onSuccess, z30.a<j0> onError) {
        b bVar = this;
        z30.l<? super User, j0> onSuccess2 = onSuccess;
        s.i(onSuccess2, "onSuccess");
        z30.a<j0> onError2 = onError;
        s.i(onError2, "onError");
        if (email == null || password == null) {
            return;
        }
        b0<LoginState> b0Var = bVar._loginState;
        while (true) {
            LoginState value = b0Var.getValue();
            if (value.getIsLoading()) {
                return;
            }
            if (b0Var.d(value, new LoginState(true, null, null, null, null, null, null, R.styleable.AppCompatTheme_windowNoTitle, null))) {
                k.d(bVar.coroutineScope, e1.b(), null, new C0854b(email, password, bVar, onSuccess2, onError2, null), 2, null);
                return;
            } else {
                bVar = this;
                onSuccess2 = onSuccess;
                onError2 = onError;
            }
        }
    }

    public final void m(String email, String password, final boolean couldShowClubPromoter, final j origin, final j destination) {
        n(this, email, password, new z30.l() { // from class: pc0.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return nl.kruidvat.customer.app.ui.main.b.p(this.f61222a, origin, destination, couldShowClubPromoter, (User) obj);
            }
        }, null, 8, null);
    }

    public final void q() {
        this._loginState.setValue(new LoginState(false, null, null, null, null, Boolean.TRUE, null, 95, null));
    }

    public final void r(j origin, j destination, boolean couldShowClubPromoter, User user) {
        LoginState value;
        LoginState value2;
        LoginState loginState;
        j jVar;
        j jVar2;
        Boolean bool;
        b0<LoginState> b0Var = this._loginState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, LoginState.b(value, false, Boolean.FALSE, null, null, null, null, null, 108, null)));
        if (!s.e(origin, j.c.f23717a)) {
            k.d(this.coroutineScope, e1.b(), null, new c(null), 2, null);
        }
        b0<LoginState> b0Var2 = this._loginState;
        do {
            value2 = b0Var2.getValue();
            loginState = value2;
            if (origin instanceof j.e) {
                jVar2 = j.e.f23721a;
            } else {
                if (couldShowClubPromoter) {
                    if (!(user != null ? s.e(user.getLoyalty(), Boolean.TRUE) : false)) {
                        jVar2 = j.d.f23719a;
                    }
                }
                jVar = destination;
                bool = Boolean.TRUE;
            }
            jVar = jVar2;
            bool = Boolean.TRUE;
        } while (!b0Var2.d(value2, LoginState.b(loginState, false, bool, origin, jVar, null, bool, null, 64, null)));
    }

    public final void t() {
        LoginState value;
        b0<LoginState> b0Var = this._loginState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, LoginState.b(value, false, null, null, null, null, Boolean.TRUE, null, 87, null)));
    }

    public final void u(String url) {
        s.i(url, "url");
        b0<LoginState> b0Var = this._loginState;
        while (true) {
            LoginState value = b0Var.getValue();
            String str = url;
            if (b0Var.d(value, LoginState.b(value, false, null, null, null, null, null, str, 63, null))) {
                return;
            } else {
                url = str;
            }
        }
    }

    public final void v() {
        LoginState value;
        b0<LoginState> b0Var = this._loginState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, LoginState.b(value, false, null, null, null, null, Boolean.TRUE, null, 95, null)));
    }
}
