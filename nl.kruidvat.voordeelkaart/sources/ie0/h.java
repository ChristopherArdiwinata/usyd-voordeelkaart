package ie0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.network.controller.PromotionsController;
import f70.b2;
import f70.e1;
import f70.w2;
import i70.r0;
import ie0.h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.C1427h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: CatalogUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f*\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JI\u0010 \u001a\u00020\u000f*\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b`\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020=0@8\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lie0/h;", "", "Landroid/app/Application;", "app", "Lna0/i;", "categoriesRepository", "<init>", "(Landroid/app/Application;Lna0/i;)V", "Lf70/b2;", "g", "()Lf70/b2;", "f", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "category", "Ll30/j0;", "p", "(Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;)V", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "categoryPromotions", "o", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;)V", "promotions", "Ljava/util/HashMap;", "", "Lie0/i;", "Lkotlin/collections/HashMap;", "hashMap", "", "level", "h", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;Ljava/util/HashMap;I)V", "categoryId", "k", "(ILjava/lang/String;)Ljava/lang/String;", "m", "a", "Lna0/i;", "Lf70/a0;", "b", "Lf70/a0;", "getJob", "()Lf70/a0;", "job", "Lf70/o0;", "c", "Lf70/o0;", "getScope", "()Lf70/o0;", "scope", "Lnl/kruidvat/customer/app/core/KVApp;", "d", "Lnl/kruidvat/customer/app/core/KVApp;", "kvApp", "", "e", "Ljava/util/List;", "medicalCategories", "Li70/b0;", "Lie0/e;", "Li70/b0;", "_state", "Li70/p0;", "Li70/p0;", "l", "()Li70/p0;", "state", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "Ll30/m;", "j", "()Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "promotionsController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.i categoriesRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f70.a0 job;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final KVApp kvApp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<String> medicalCategories;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CatalogState> _state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CatalogState> state;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m promotionsController;

    /* JADX INFO: compiled from: CatalogUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$collectNavigation$1", f = "CatalogUseCase.kt", l = {R.styleable.AppCompatTheme_dialogTheme}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38089a;

        /* JADX INFO: renamed from: ie0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CatalogUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0537a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f38091a;

            /* JADX INFO: renamed from: ie0.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CatalogUseCase.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$collectNavigation$1$3", f = "CatalogUseCase.kt", l = {64}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0538a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f38092a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f38093b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C0537a<T> f38094c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f38095d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0538a(C0537a<? super T> c0537a, Continuation<? super C0538a> continuation) {
                    super(continuation);
                    this.f38094c = c0537a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f38093b = obj;
                    this.f38095d |= Integer.MIN_VALUE;
                    return this.f38094c.emit(null, this);
                }
            }

            C0537a(h hVar) {
                this.f38091a = hVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof ie0.h.a.C0537a.C0538a
                    if (r0 == 0) goto L13
                    r0 = r8
                    ie0.h$a$a$a r0 = (ie0.h.a.C0537a.C0538a) r0
                    int r1 = r0.f38095d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f38095d = r1
                    goto L18
                L13:
                    ie0.h$a$a$a r0 = new ie0.h$a$a$a
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f38093b
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f38095d
                    r3 = 1
                    if (r2 == 0) goto L35
                    if (r2 != r3) goto L2d
                    java.lang.Object r7 = r0.f38092a
                    com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r7 = (com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy) r7
                    l30.v.b(r8)
                    goto L45
                L2d:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L35:
                    l30.v.b(r8)
                    ie0.h r8 = r6.f38091a
                    r0.f38092a = r7
                    r0.f38095d = r3
                    java.lang.Object r8 = ie0.h.d(r8, r0)
                    if (r8 != r1) goto L45
                    return r1
                L45:
                    com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse r8 = (com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse) r8
                    java.util.HashMap r1 = new java.util.HashMap
                    r1.<init>()
                    ie0.h r0 = r6.f38091a
                    r2 = 0
                    ie0.h.b(r0, r7, r8, r1, r2)
                    ie0.h r7 = r6.f38091a
                    i70.b0 r7 = ie0.h.e(r7)
                L58:
                    java.lang.Object r8 = r7.getValue()
                    r0 = r8
                    ie0.e r0 = (ie0.CatalogState) r0
                    r4 = 6
                    r5 = 0
                    r2 = 0
                    r3 = 0
                    ie0.e r0 = ie0.CatalogState.b(r0, r1, r2, r3, r4, r5)
                    boolean r8 = r7.d(r8, r0)
                    if (r8 == 0) goto L58
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ie0.h.a.C0537a.emit(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements i70.g<NavigationCategoryHierarchy> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f38096a;

            /* JADX INFO: renamed from: ie0.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0539a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f38097a;

                /* JADX INFO: renamed from: ie0.h$a$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$collectNavigation$1$invokeSuspend$$inlined$map$1$2", f = "CatalogUseCase.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0540a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f38098a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f38099b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f38100c;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f38102e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f38103f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f38104g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f38105h;

                    public C0540a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f38098a = obj;
                        this.f38099b |= Integer.MIN_VALUE;
                        return C0539a.this.emit(null, this);
                    }
                }

                public C0539a(i70.h hVar) {
                    this.f38097a = hVar;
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
                        boolean r0 = r7 instanceof ie0.h.a.b.C0539a.C0540a
                        if (r0 == 0) goto L13
                        r0 = r7
                        ie0.h$a$b$a$a r0 = (ie0.h.a.b.C0539a.C0540a) r0
                        int r1 = r0.f38099b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f38099b = r1
                        goto L18
                    L13:
                        ie0.h$a$b$a$a r0 = new ie0.h$a$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f38098a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f38099b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f38104g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f38102e
                        ie0.h$a$b$a$a r6 = (ie0.h.a.b.C0539a.C0540a) r6
                        l30.v.b(r7)
                        goto L69
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f38097a
                        r2 = r6
                        na0.t r2 = (na0.NavigationState) r2
                        com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r2 = r2.getNavigation()
                        java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f38100c = r4
                        java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f38102e = r4
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f38103f = r6
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f38104g = r6
                        r6 = 0
                        r0.f38105h = r6
                        r0.f38099b = r3
                        java.lang.Object r6 = r7.emit(r2, r0)
                        if (r6 != r1) goto L69
                        return r1
                    L69:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ie0.h.a.b.C0539a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(i70.g gVar) {
                this.f38096a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super NavigationCategoryHierarchy> hVar, Continuation continuation) {
                Object objCollect = this.f38096a.collect(new C0539a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String l(NavigationCategoryHierarchy navigationCategoryHierarchy) {
            return navigationCategoryHierarchy.getId();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return h.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38089a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarS = i70.i.s(i70.i.A(new b(h.this.categoriesRepository.b())), new z30.l() { // from class: ie0.g
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return h.a.l((NavigationCategoryHierarchy) obj2);
                    }
                });
                C0537a c0537a = new C0537a(h.this);
                this.f38089a = 1;
                if (gVarS.collect(c0537a, this) == objF) {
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
            return ((a) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: CatalogUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$collectProgress$1", f = "CatalogUseCase.kt", l = {R.styleable.AppCompatTheme_colorError}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38106a;

        /* JADX INFO: compiled from: CatalogUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f38108a;

            a(h hVar) {
                this.f38108a = hVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object c(boolean z11, Continuation<? super l30.j0> continuation) {
                i70.b0 b0Var = this.f38108a._state;
                while (true) {
                    Object value = b0Var.getValue();
                    boolean z12 = z11;
                    if (b0Var.d(value, CatalogState.b((CatalogState) value, null, null, z12, 3, null))) {
                        return l30.j0.f45804a;
                    }
                    z11 = z12;
                }
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: ie0.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0541b implements i70.g<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f38109a;

            /* JADX INFO: renamed from: ie0.h$b$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f38110a;

                /* JADX INFO: renamed from: ie0.h$b$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$collectProgress$1$invokeSuspend$$inlined$map$1$2", f = "CatalogUseCase.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0542a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f38111a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f38112b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f38113c;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f38115e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f38116f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f38117g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f38118h;

                    public C0542a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f38111a = obj;
                        this.f38112b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(i70.h hVar) {
                    this.f38110a = hVar;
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
                        boolean r0 = r7 instanceof ie0.h.b.C0541b.a.C0542a
                        if (r0 == 0) goto L13
                        r0 = r7
                        ie0.h$b$b$a$a r0 = (ie0.h.b.C0541b.a.C0542a) r0
                        int r1 = r0.f38112b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f38112b = r1
                        goto L18
                    L13:
                        ie0.h$b$b$a$a r0 = new ie0.h$b$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f38111a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f38112b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f38117g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f38115e
                        ie0.h$b$b$a$a r6 = (ie0.h.b.C0541b.a.C0542a) r6
                        l30.v.b(r7)
                        goto L6d
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f38110a
                        r2 = r6
                        na0.t r2 = (na0.NavigationState) r2
                        boolean r2 = r2.getIsInProgress()
                        java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r2)
                        java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f38113c = r4
                        java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f38115e = r4
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f38116f = r6
                        java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f38117g = r6
                        r6 = 0
                        r0.f38118h = r6
                        r0.f38112b = r3
                        java.lang.Object r6 = r7.emit(r2, r0)
                        if (r6 != r1) goto L6d
                        return r1
                    L6d:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ie0.h.b.C0541b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0541b(i70.g gVar) {
                this.f38109a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super Boolean> hVar, Continuation continuation) {
                Object objCollect = this.f38109a.collect(new a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return h.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38106a;
            if (i11 == 0) {
                l30.v.b(obj);
                C0541b c0541b = new C0541b(h.this.categoriesRepository.b());
                a aVar = new a(h.this);
                this.f38106a = 1;
                if (c0541b.collect(aVar, this) == objF) {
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

    /* JADX INFO: compiled from: CatalogUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase", f = "CatalogUseCase.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "getPromotionsByCategory", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f38119a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38121c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38119a = obj;
            this.f38121c |= Integer.MIN_VALUE;
            return h.this.i(this);
        }
    }

    /* JADX INFO: compiled from: CatalogUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CatalogUseCase$load$1", f = "CatalogUseCase.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38122a;

        d(Continuation<? super d> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return h.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38122a;
            if (i11 == 0) {
                l30.v.b(obj);
                na0.i iVar = h.this.categoriesRepository;
                this.f38122a = 1;
                if (iVar.c(false, this) == objF) {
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
            return ((d) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public h(Application app2, na0.i categoriesRepository) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(categoriesRepository, "categoriesRepository");
        this.categoriesRepository = categoriesRepository;
        f70.a0 a0VarB = w2.b(null, 1, null);
        this.job = a0VarB;
        this.scope = f70.p0.a(e1.b().plus(a0VarB));
        KVApp kVApp = (KVApp) app2;
        this.kvApp = kVApp;
        this.medicalCategories = (List) kVApp.E(aa0.a.MedGuideCategoryCodes);
        i70.b0<CatalogState> b0VarA = r0.a(new CatalogState(null, null, false, 7, null));
        this._state = b0VarA;
        this.state = i70.i.b(b0VarA);
        m();
        g();
        f();
        this.promotionsController = l30.n.b(new z30.a() { // from class: ie0.f
            @Override // z30.a
            public final Object invoke() {
                return h.n();
            }
        });
    }

    private final b2 f() {
        return C1427h.a(this.scope, e1.b(), new a(null));
    }

    private final b2 g() {
        return C1427h.a(this.scope, e1.b(), new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r24, com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse r25, java.util.HashMap<java.lang.String, ie0.CategoryLayer> r26, int r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r4 = r27
            java.lang.String r3 = r24.getId()
            r10 = 1
            if (r3 == 0) goto L84
            java.util.List<java.lang.String> r5 = r0.medicalCategories
            r6 = 0
            if (r5 == 0) goto L1f
            java.lang.String r7 = r24.getCategoryCode()
            boolean r5 = kotlin.collections.u.h0(r5, r7)
            if (r5 != r10) goto L1f
            r6 = r10
        L1f:
            java.lang.String r11 = r0.k(r4, r3)
            ie0.i r3 = new ie0.i
            if (r6 == 0) goto L33
            if (r4 != r10) goto L2e
            long r7 = ce0.a.L()
            goto L37
        L2e:
            long r7 = ce0.a.c()
            goto L37
        L33:
            long r7 = ce0.a.c()
        L37:
            r5 = 0
            if (r6 == 0) goto L71
            if (r4 == r10) goto L59
            r6 = 2
            if (r4 == r6) goto L40
            goto L71
        L40:
            long r13 = ce0.a.u0()
            long r15 = ce0.a.u0()
            long r19 = ce0.a.L()
            long r17 = ce0.a.c()
            ie0.j r12 = new ie0.j
            r21 = 0
            r12.<init>(r13, r15, r17, r19, r21)
            r5 = r12
            goto L71
        L59:
            long r14 = ce0.a.u0()
            long r16 = ce0.a.u0()
            long r20 = ce0.a.c()
            long r18 = ce0.a.L()
            ie0.j r13 = new ie0.j
            r22 = 0
            r13.<init>(r14, r16, r18, r20, r22)
            r5 = r13
        L71:
            r9 = 0
            r6 = r7
            r8 = r5
            r5 = r24
            r3.<init>(r4, r5, r6, r8, r9)
            r2.put(r11, r3)
            if (r4 != r10) goto L84
            r5 = r24
            r0.p(r1, r5)
            goto L86
        L84:
            r5 = r24
        L86:
            int r3 = r4 + 1
            java.util.List r4 = r5.getSubcategories()
            if (r4 == 0) goto La2
            java.util.Iterator r4 = r4.iterator()
        L92:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto La2
            java.lang.Object r6 = r4.next()
            com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r6 = (com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy) r6
            r0.h(r6, r1, r2, r3)
            goto L92
        La2:
            java.util.List r4 = r5.getSubsections()
            if (r4 == 0) goto Lbc
            java.util.Iterator r4 = r4.iterator()
        Lac:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lbc
            java.lang.Object r5 = r4.next()
            com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r5 = (com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy) r5
            r0.h(r5, r1, r2, r3)
            goto Lac
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.h.h(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse, java.util.HashMap, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ie0.h.c
            if (r0 == 0) goto L14
            r0 = r10
            ie0.h$c r0 = (ie0.h.c) r0
            int r1 = r0.f38121c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f38121c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ie0.h$c r0 = new ie0.h$c
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f38119a
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f38121c
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            l30.v.b(r10)
            goto L4d
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L33:
            l30.v.b(r10)
            com.ovolab.asw.consumer2.network.network.controller.PromotionsController r1 = r9.j()
            r6.f38121c = r2
            java.lang.String r2 = "tabComponentContainer"
            java.lang.String r3 = "dezeweek"
            java.lang.String r4 = "categoryComponentContainer"
            r5 = 0
            r7 = 8
            r8 = 0
            java.lang.Object r10 = com.ovolab.asw.consumer2.network.network.controller.PromotionsController.getCategoriesPromotions$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L4d
            return r0
        L4d:
            r0 = r10
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            boolean r0 = r0.isSuccessful()
            r1 = 0
            if (r0 == 0) goto L58
            goto L59
        L58:
            r10 = r1
        L59:
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            if (r10 == 0) goto L64
            java.lang.Object r10 = r10.getBody()
            com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse r10 = (com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse) r10
            return r10
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.h.i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PromotionsController j() {
        return (PromotionsController) this.promotionsController.getValue();
    }

    private final String k(int level, String categoryId) {
        return level + "-" + categoryId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PromotionsController n() {
        return KVApp.INSTANCE.getApis().getPromotionsController();
    }

    private final void o(NavigationCategoryHierarchy category, CategoryPromotions categoryPromotions) {
        CatalogState value;
        CatalogState catalogState;
        HashMap<String, CategoryPromotions> mapD;
        i70.b0<CatalogState> b0Var = this._state;
        do {
            value = b0Var.getValue();
            catalogState = value;
            mapD = catalogState.d();
            String id2 = category.getId();
            if (id2 != null) {
                mapD.put(id2, categoryPromotions);
            }
        } while (!b0Var.d(value, CatalogState.b(catalogState, null, mapD, false, 5, null)));
    }

    private final void p(CategoriesPromotionsResponse categoriesPromotionsResponse, NavigationCategoryHierarchy navigationCategoryHierarchy) {
        List<CategoriesPromotionsTab> tabs;
        CategoriesPromotionsTab categoriesPromotionsTab;
        List<CategoryPromotions> categories;
        Object next;
        if (categoriesPromotionsResponse == null || (tabs = categoriesPromotionsResponse.getTabs()) == null || (categoriesPromotionsTab = (CategoriesPromotionsTab) kotlin.collections.u.u0(tabs)) == null || (categories = categoriesPromotionsTab.getCategories()) == null) {
            return;
        }
        Iterator<T> it = categories.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (x60.r.H(((CategoryPromotions) next).getTitle(), navigationCategoryHierarchy.getName(), true)) {
                    break;
                }
            }
        }
        CategoryPromotions categoryPromotions = (CategoryPromotions) next;
        if (categoryPromotions != null) {
            o(navigationCategoryHierarchy, categoryPromotions);
        }
    }

    public final i70.p0<CatalogState> l() {
        return this.state;
    }

    public final b2 m() {
        return C1427h.a(this.scope, e1.b(), new d(null));
    }
}
