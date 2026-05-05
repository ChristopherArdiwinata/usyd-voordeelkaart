package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import f70.e1;
import f70.o0;
import f70.p0;
import f70.w2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: OffersRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\t\u001a\u001c\u0012\u0006\b\u0001\u0012\u00020\u0007\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\b\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R<\u0010\u001b\u001a\u001c\u0012\u0006\b\u0001\u0012\u00020\u0007\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\b\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lna0/v;", "", "Lna0/j;", "componentsRepository", "<init>", "(Lna0/j;)V", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "Lgk0/y;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "component", "", "Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lna0/j;", "Lf70/o0;", "Lf70/o0;", "coroutineScope", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "e", "()Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "f", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)V", "userOffersResponse", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "d", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j componentsRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> userOffersResponse;

    /* JADX INFO: compiled from: OffersRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.OffersRepository$1", f = "OffersRepository.kt", l = {29}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52074a;

        /* JADX INFO: renamed from: na0.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OffersRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.OffersRepository$1$1", f = "OffersRepository.kt", l = {31}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0797a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f52076a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f52077b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f52078c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ v f52079d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0797a(v vVar, Continuation<? super C0797a> continuation) {
                super(2, continuation);
                this.f52079d = vVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C0797a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0797a c0797a = new C0797a(this.f52079d, continuation);
                c0797a.f52078c = obj;
                return c0797a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                v vVar;
                ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> responseApi;
                v vVar2;
                User user = (User) this.f52078c;
                Object objF = q30.b.f();
                int i11 = this.f52077b;
                if (i11 == 0) {
                    l30.v.b(obj);
                    vVar = this.f52079d;
                    responseApi = null;
                    if (user != null ? kotlin.jvm.internal.s.e(user.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true)) : false) {
                        UserController userControllerD = this.f52079d.d();
                        this.f52078c = kotlin.coroutines.jvm.internal.l.a(user);
                        this.f52076a = vVar;
                        this.f52077b = 1;
                        Object userOffers$default = UserController.getUserOffers$default(userControllerD, null, this, 1, null);
                        if (userOffers$default == objF) {
                            return objF;
                        }
                        vVar2 = vVar;
                        obj = userOffers$default;
                    }
                    vVar.f(responseApi);
                    return l30.j0.f45804a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vVar2 = (v) this.f52076a;
                l30.v.b(obj);
                responseApi = (ResponseApi) obj;
                vVar = vVar2;
                vVar.f(responseApi);
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return v.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52074a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g<User> userFlow = UserRepository.INSTANCE.getUserFlow();
                C0797a c0797a = new C0797a(v.this, null);
                this.f52074a = 1;
                if (i70.i.j(userFlow, c0797a, this) == objF) {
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

    /* JADX INFO: compiled from: OffersRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.OffersRepository", f = "OffersRepository.kt", l = {50}, m = "fetchPersonalOffersComponent", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f52082c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f52084e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52082c = obj;
            this.f52084e |= Integer.MIN_VALUE;
            return v.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: OffersRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.OffersRepository", f = "OffersRepository.kt", l = {40}, m = "forceUpdateUserOffers", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f52085a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f52087c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52085a = obj;
            this.f52087c |= Integer.MIN_VALUE;
            return v.this.c(this);
        }
    }

    public v(j componentsRepository) {
        kotlin.jvm.internal.s.i(componentsRepository, "componentsRepository");
        this.componentsRepository = componentsRepository;
        o0 o0VarA = p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController d() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent r5, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof na0.v.b
            if (r0 == 0) goto L13
            r0 = r6
            na0.v$b r0 = (na0.v.b) r0
            int r1 = r0.f52084e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52084e = r1
            goto L18
        L13:
            na0.v$b r0 = new na0.v$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f52082c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52084e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f52081b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.f52080a
            com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent r5 = (com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent) r5
            l30.v.b(r6)
            goto L5e
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r6)
            java.lang.String r6 = r5.getGandalfCategoryOffersComponentId()
            if (r6 != 0) goto L47
            java.util.List r5 = kotlin.collections.u.n()
            return r5
        L47:
            na0.j r2 = r4.componentsRepository
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f52080a = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f52081b = r5
            r0.f52084e = r3
            java.lang.Object r6 = r2.a(r6, r0)
            if (r6 != r1) goto L5e
            return r1
        L5e:
            com.ovolab.asw.consumer2.network.model.page.Component r6 = (com.ovolab.asw.consumer2.network.model.page.Component) r6
            boolean r5 = r6 instanceof com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent
            if (r5 == 0) goto L67
            com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent r6 = (com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent) r6
            goto L68
        L67:
            r6 = 0
        L68:
            if (r6 == 0) goto L71
            java.util.List r5 = kotlin.collections.u.e(r6)
            if (r5 == 0) goto L71
            return r5
        L71:
            java.util.List r5 = kotlin.collections.u.n()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.v.b(com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<? extends com.ovolab.asw.consumer2.network.model.user.UserOffer, ? extends gk0.y<? extends com.ovolab.asw.consumer2.network.model.user.UserOffer>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof na0.v.c
            if (r0 == 0) goto L13
            r0 = r5
            na0.v$c r0 = (na0.v.c) r0
            int r1 = r0.f52087c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52087c = r1
            goto L18
        L13:
            na0.v$c r0 = new na0.v$c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f52085a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52087c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            l30.v.b(r5)
            nl.kruidvat.customer.app.core.KVApp$a r5 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.model.user.User r5 = r5.getUser()
            if (r5 == 0) goto L49
            java.lang.Boolean r5 = r5.getLoyalty()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r3)
            boolean r5 = kotlin.jvm.internal.s.e(r5, r2)
            goto L4a
        L49:
            r5 = 0
        L4a:
            r2 = 0
            if (r5 != 0) goto L4e
            return r2
        L4e:
            com.ovolab.asw.consumer2.network.network.controller.UserController r5 = r4.d()
            r0.f52087c = r3
            java.lang.Object r5 = com.ovolab.asw.consumer2.network.network.controller.UserController.getUserOffers$default(r5, r2, r0, r3, r2)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r5
            r4.userOffersResponse = r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.v.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> e() {
        return this.userOffersResponse;
    }

    public final void f(ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> responseApi) {
        this.userOffersResponse = responseApi;
    }
}
