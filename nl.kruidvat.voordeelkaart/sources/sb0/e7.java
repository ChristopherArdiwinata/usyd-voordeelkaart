package sb0;

import android.app.Application;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import f70.b2;
import fa0.UIError;
import g80.c;
import ib0.KVCartUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.C1993c6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.h;
import nl.kruidvat.customer.app.core.KVApp;
import sb0.e7;

/* JADX INFO: compiled from: MissingOffersViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020$0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Lsb0/e7;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "app", "Lfb0/c6;", "cartUseCase", "<init>", "(Landroid/app/Application;Lfb0/c6;)V", "", "shouldCheckStockLevel", "Ll30/j0;", m20.a.f49006c, "(Z)V", "E", "()V", "", "newQuantity", "Lib0/j;", "entryUiModel", "index", "F", "(ILib0/j;I)V", "entry", "isTalkbackEnabled", "A", "(Lib0/j;IZ)V", "C", "w", "z", "b", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "c", "Lfb0/c6;", "Li70/b0;", "Lsb0/c7;", "d", "Li70/b0;", "_uiState", "Li70/p0;", "e", "Li70/p0;", "B", "()Li70/p0;", "uiState", "Lf70/a0;", "f", "Lf70/a0;", "getCartJob", "()Lf70/a0;", "setCartJob", "(Lf70/a0;)V", "cartJob", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e7 extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1993c6 cartUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<MissingOffersUiState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<MissingOffersUiState> uiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f70.a0 cartJob;

    /* JADX INFO: compiled from: MissingOffersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$1", f = "MissingOffersViewModel.kt", l = {36}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67746a;

        /* JADX INFO: renamed from: sb0.e7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MissingOffersViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1046a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e7 f67748a;

            C1046a(e7 e7Var) {
                this.f67748a = e7Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                i70.b0 b0Var = this.f67748a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, false, false, false, null, 0L, null, null, user, 255, null)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e7.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67746a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C1046a c1046a = new C1046a(e7.this);
                this.f67746a = 1;
                if (gVarA.collect(c1046a, this) == objF) {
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

    /* JADX INFO: compiled from: MissingOffersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$deleteEntry$1", f = "MissingOffersViewModel.kt", l = {132}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67749a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f67751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f67752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f67753e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, boolean z11, int i11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f67751c = kVOnlineOrderEntryUiModel;
            this.f67752d = z11;
            this.f67753e = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 o(e7 e7Var) {
            Object value;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, true, false, false, false, null, 0L, null, null, null, 510, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 p(e7 e7Var) {
            Object value;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, false, false, true, null, 0L, null, null, null, 503, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 q(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, e7 e7Var, int i11) {
            Object value;
            Product product;
            OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
            if (entry != null && (product = entry.getProduct()) != null) {
                e90.a aVar = e90.a.f25306a;
                Integer quantity = kVOnlineOrderEntryUiModel.getEntry().getQuantity();
                aVar.a(new v80.e(product, quantity != null ? quantity.intValue() : 0, Integer.valueOf(i11), new c.Home(null, 1, null), null, null, 48, null));
            }
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, false, false, false, null, 0L, null, null, null, 503, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 r(e7 e7Var, UIError uIError) {
            i70.b0 b0Var = e7Var._uiState;
            while (true) {
                Object value = b0Var.getValue();
                UIError uIError2 = uIError;
                if (b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, false, false, false, null, 0L, null, uIError2, null, 382, null))) {
                    return l30.j0.f45804a;
                }
                uIError = uIError2;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e7.this.new b(this.f67751c, this.f67752d, this.f67753e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67749a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = e7.this.cartUseCase;
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = this.f67751c;
                final e7 e7Var = e7.this;
                z30.a<l30.j0> aVar = new z30.a() { // from class: sb0.f7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.b.o(e7Var);
                    }
                };
                final e7 e7Var2 = e7.this;
                z30.a<l30.j0> aVar2 = new z30.a() { // from class: sb0.g7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.b.p(e7Var2);
                    }
                };
                final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel2 = this.f67751c;
                final e7 e7Var3 = e7.this;
                final int i12 = this.f67753e;
                z30.a<l30.j0> aVar3 = new z30.a() { // from class: sb0.h7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.b.q(kVOnlineOrderEntryUiModel2, e7Var3, i12);
                    }
                };
                final e7 e7Var4 = e7.this;
                z30.l<? super UIError, l30.j0> lVar = new z30.l() { // from class: sb0.i7
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return e7.b.r(e7Var4, (UIError) obj2);
                    }
                };
                boolean z11 = this.f67752d;
                this.f67749a = 1;
                if (c1993c6.q(kVOnlineOrderEntryUiModel, aVar, aVar2, aVar3, lVar, z11, this) == objF) {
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

    /* JADX INFO: compiled from: MissingOffersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$restore$1", f = "MissingOffersViewModel.kt", l = {224}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67754a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(e7 e7Var) {
            Object value;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, true, false, false, false, null, 0L, null, null, null, 502, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 n() {
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e7.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f67754a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = e7.this.cartUseCase;
                final e7 e7Var = e7.this;
                z30.a<l30.j0> aVar = new z30.a() { // from class: sb0.j7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.c.m(e7Var);
                    }
                };
                z30.a<l30.j0> aVar2 = new z30.a() { // from class: sb0.k7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.c.n();
                    }
                };
                this.f67754a = 1;
                if (c1993c6.v(aVar, aVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            i70.b0 b0Var = e7.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, true, false, false, false, null, 0L, null, null, null, 502, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MissingOffersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$startCollect$1", f = "MissingOffersViewModel.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67756a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f67758c;

        /* JADX INFO: compiled from: MissingOffersViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$startCollect$1$2", f = "MissingOffersViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lib0/f;", "kvCartUiModel", "Lfa0/d;", "uiError", "Ll30/j0;", "<anonymous>", "(Lib0/f;Lfa0/d;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<KVCartUiModel, UIError, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67759a;

            a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(KVCartUiModel kVCartUiModel, UIError uIError, Continuation<? super l30.j0> continuation) {
                return new a(continuation).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f67759a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: MissingOffersViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$startCollect$1$5$2", f = "MissingOffersViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67760a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e7 f67761b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e7 e7Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f67761b = e7Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f67761b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                q30.b.f();
                if (this.f67760a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f67761b._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, false, false, false, null, 0L, kotlin.coroutines.jvm.internal.b.a(true), null, null, 447, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f67758c = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 o(e7 e7Var, boolean z11) {
            i70.b0 b0Var = e7Var._uiState;
            while (true) {
                Object value = b0Var.getValue();
                boolean z12 = z11;
                if (b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, z12, false, false, false, null, 0L, null, null, null, 510, null))) {
                    return l30.j0.f45804a;
                }
                z11 = z12;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 p() {
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 q(e7 e7Var, KVCartUiModel kVCartUiModel, na0.h hVar, List list) {
            Object value;
            MissingOffersUiState missingOffersUiState;
            KVCartUiModel kVCartUiModelF;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
                missingOffersUiState = (MissingOffersUiState) value;
                if (kVCartUiModel != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) obj;
                        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
                        List<MissedPromotion> missedOfferMessages = entry != null ? entry.getMissedOfferMessages() : null;
                        if (missedOfferMessages == null || missedOfferMessages.isEmpty()) {
                            OrderEntry entry2 = kVOnlineOrderEntryUiModel.getEntry();
                            List<CartPromotion> appliedPromotions = entry2 != null ? entry2.getAppliedPromotions() : null;
                            if (appliedPromotions == null || appliedPromotions.isEmpty()) {
                            }
                        }
                        arrayList.add(obj);
                    }
                    kVCartUiModelF = KVCartUiModel.f(kVCartUiModel, null, arrayList, null, 5, null);
                } else {
                    kVCartUiModelF = null;
                }
            } while (!b0Var.d(value, MissingOffersUiState.b(missingOffersUiState, false, false, false, false, kVCartUiModelF, System.currentTimeMillis(), null, hVar instanceof h.Error ? ((h.Error) hVar).getError() : null, null, 334, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 r(e7 e7Var, KVCartUiModel kVCartUiModel, na0.h hVar) {
            na0.h hVar2 = hVar;
            boolean z11 = false;
            if (kVCartUiModel != null && !kVCartUiModel.a()) {
                z11 = true;
            }
            i70.b0 b0Var = e7Var._uiState;
            while (true) {
                Object value = b0Var.getValue();
                if (b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, hVar2 instanceof h.InProgress, false, false, false, kVCartUiModel, System.currentTimeMillis(), null, hVar2 instanceof h.Error ? ((h.Error) hVar2).getError() : null, null, 334, null))) {
                    break;
                }
                hVar2 = hVar;
            }
            if (z11) {
                f70.k.d(androidx.view.e1.a(e7Var), null, null, new b(e7Var, null), 3, null);
            }
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e7.this.new d(this.f67758c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67756a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = e7.this.cartUseCase;
                boolean z11 = this.f67758c;
                final e7 e7Var = e7.this;
                z30.l lVar = new z30.l() { // from class: sb0.l7
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return e7.d.o(e7Var, ((Boolean) obj2).booleanValue());
                    }
                };
                a aVar = new a(null);
                z30.a aVar2 = new z30.a() { // from class: sb0.m7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.d.p();
                    }
                };
                final e7 e7Var2 = e7.this;
                z30.q qVar = new z30.q() { // from class: sb0.n7
                    @Override // z30.q
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return e7.d.q(e7Var2, (KVCartUiModel) obj2, (na0.h) obj3, (List) obj4);
                    }
                };
                final e7 e7Var3 = e7.this;
                z30.p pVar = new z30.p() { // from class: sb0.o7
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return e7.d.r(e7Var3, (KVCartUiModel) obj2, (na0.h) obj3);
                    }
                };
                this.f67756a = 1;
                if (C1993c6.x(c1993c6, true, false, z11, false, lVar, aVar, aVar2, qVar, pVar, this, 10, null) == objF) {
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

    /* JADX INFO: compiled from: MissingOffersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.MissingOffersViewModel$updateEntry$1", f = "MissingOffersViewModel.kt", l = {106}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67762a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f67764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f67765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f67766e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i11, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i12, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f67764c = i11;
            this.f67765d = kVOnlineOrderEntryUiModel;
            this.f67766e = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(e7 e7Var) {
            Object value;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, true, false, false, false, null, 0L, null, null, null, 510, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 n(e7 e7Var) {
            Object value;
            i70.b0 b0Var = e7Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, MissingOffersUiState.b((MissingOffersUiState) value, false, true, false, false, null, 0L, null, null, null, 505, null)));
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e7.this.new e(this.f67764c, this.f67765d, this.f67766e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67762a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = e7.this.cartUseCase;
                c.b bVar = c.b.f31496b;
                int i12 = this.f67764c;
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = this.f67765d;
                int i13 = this.f67766e;
                final e7 e7Var = e7.this;
                z30.a aVar = new z30.a() { // from class: sb0.p7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.e.m(e7Var);
                    }
                };
                final e7 e7Var2 = e7.this;
                z30.a aVar2 = new z30.a() { // from class: sb0.q7
                    @Override // z30.a
                    public final Object invoke() {
                        return e7.e.n(e7Var2);
                    }
                };
                this.f67762a = 1;
                if (C1993c6.B(c1993c6, i12, kVOnlineOrderEntryUiModel, i13, bVar, aVar, aVar2, null, this, 64, null) == objF) {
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

    public e7(Application app2, C1993c6 cartUseCase) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(cartUseCase, "cartUseCase");
        this.app = app2;
        this.cartUseCase = cartUseCase;
        i70.b0<MissingOffersUiState> b0VarA = i70.r0.a(new MissingOffersUiState(false, false, false, false, null, 0L, null, null, null, 511, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.cartJob = f70.e2.b(null, 1, null);
        f70.k.d(androidx.view.e1.a(this), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(e7 e7Var) {
        MissingOffersUiState value;
        i70.b0<MissingOffersUiState> b0Var = e7Var._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MissingOffersUiState.b(value, false, false, false, false, null, 0L, null, null, null, 367, null)));
        return l30.j0.f45804a;
    }

    public final void A(KVOnlineOrderEntryUiModel entry, int index, boolean isTalkbackEnabled) {
        kotlin.jvm.internal.s.i(entry, "entry");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new b(entry, isTalkbackEnabled, index, null), 2, null);
    }

    public final i70.p0<MissingOffersUiState> B() {
        return this.uiState;
    }

    public final void C() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new c(null), 2, null);
    }

    public final void D(boolean shouldCheckStockLevel) {
        b2.a.a(this.cartJob, null, 1, null);
        this.cartJob = f70.e2.b(null, 1, null);
        f70.k.d(androidx.view.e1.a(this), this.cartJob, null, new d(shouldCheckStockLevel, null), 2, null);
    }

    public final void E() {
        b2.a.a(this.cartJob, null, 1, null);
    }

    public final void F(int newQuantity, KVOnlineOrderEntryUiModel entryUiModel, int index) {
        kotlin.jvm.internal.s.i(entryUiModel, "entryUiModel");
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new e(newQuantity, entryUiModel, index, null), 2, null);
    }

    public final void w() {
        this.cartUseCase.o(new z30.a() { // from class: sb0.d7
            @Override // z30.a
            public final Object invoke() {
                return e7.y(this.f67730a);
            }
        });
    }

    public final void z() {
        this.cartUseCase.n();
        i70.b0<MissingOffersUiState> b0Var = this._uiState;
        while (!b0Var.d(b0Var.getValue(), new MissingOffersUiState(false, false, false, false, null, 0L, null, null, null, 511, null))) {
        }
    }
}
