package nd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ee0.l0;
import f70.o0;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.List;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import lb0.KVOrderEntriesUiModel;
import nl.kruidvat.customer.model.PLPType;
import t2.e3;
import t2.x3;
import u5.i0;
import v2.r0;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductsOverviewComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a«\u0001\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\t2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aM\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aI\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ac\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0007¢\u0006\u0004\b%\u0010&\u001a5\u0010)\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0007¢\u0006\u0004\b)\u0010*¨\u0006,²\u0006\u000e\u0010+\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "seller", "subtitle", "", "Lib0/j;", "entries", "Lkotlin/Function1;", "Ll30/j0;", "onTooltip", "Lkotlin/Function2;", "", "onProductClick", "", "showReOrderButton", "Lkotlin/Function0;", "onReOrderButtonClick", "isReOrderButtonEnabled", "isInStore", "K", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lz30/l;Lz30/p;ZLz30/a;ZZLz3/q;III)V", "availableProducts", "missingProducts", "t", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lz3/q;II)V", "Llb0/f;", "G", "(Lo4/m;Ljava/lang/String;Ljava/util/List;Lz30/l;Lz3/q;II)V", "Lx5/b4;", "titleStyle", "hasMultipleSeller", "showTitle", "showSellerTooltip", "Ll6/i;", "sellerPadding", "B", "(Lo4/m;Llb0/f;Lx5/b4;ZZZFLz30/a;Lz3/q;II)V", "orderEntry", "showMissingProductLabel", "y", "(Lo4/m;Lib0/j;ZZLz3/q;II)V", "isVisibleForTheFirstTime", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f52385a = new a();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f52386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f52387b;

        public b(z30.l lVar, List list) {
            this.f52386a = lVar;
            this.f52387b = list;
        }

        public final Object a(int i11) {
            return this.f52386a.invoke(this.f52387b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52388a;

        public c(List list) {
            this.f52388a = list;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) this.f52388a.get(i11);
            interfaceC3901q.Y(-1544707003);
            f0.y(x3.h(o4.m.INSTANCE, 0.0f, 1, null), kVOnlineOrderEntryUiModel, false, false, interfaceC3901q, 6, 12);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f52389a = new d();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f52390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f52391b;

        public e(z30.l lVar, List list) {
            this.f52390a = lVar;
            this.f52391b = list;
        }

        public final Object a(int i11) {
            return this.f52390a.invoke(this.f52391b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52392a;

        public f(List list) {
            this.f52392a = list;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) this.f52392a.get(i11);
            interfaceC3901q.Y(-2095574274);
            f0.y(x3.h(o4.m.INSTANCE, 0.0f, 1, null), kVOnlineOrderEntryUiModel, true, false, interfaceC3901q, 390, 8);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f52393a = new g();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f52394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f52395b;

        public h(z30.l lVar, List list) {
            this.f52394a = lVar;
            this.f52395b = list;
        }

        public final Object a(int i11) {
            return this.f52394a.invoke(this.f52395b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52396a;

        public i(List list) {
            this.f52396a = list;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) this.f52396a.get(i11);
            interfaceC3901q.Y(1242363756);
            f0.y(x3.h(o4.m.INSTANCE, 0.0f, 1, null), kVOnlineOrderEntryUiModel, false, false, interfaceC3901q, 6, 12);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsOverviewComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.utils.ProductsOverviewComposableKt$ProductsReordableOverviewComposable$4$4$1$1$1$1", f = "ProductsOverviewComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f52398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f52399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f52400d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, InterfaceC3848i2<Boolean> interfaceC3848i2, int i11, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f52398b = kVOnlineOrderEntryUiModel;
            this.f52399c = interfaceC3848i2;
            this.f52400d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f52398b, this.f52399c, this.f52400d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            OrderEntry entry;
            Product product;
            q30.b.f();
            if (this.f52397a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (f0.P(this.f52399c) && (entry = this.f52398b.getEntry()) != null && (product = entry.getProduct()) != null) {
                e90.a.f25306a.a(new v80.d(product, kotlin.coroutines.jvm.internal.b.d(this.f52400d), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS), kotlin.coroutines.jvm.internal.b.a(false), jd0.g.SINGLE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsOverviewComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, j0> f52401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KVOnlineOrderEntryUiModel f52402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f52403c;

        /* JADX WARN: Multi-variable type inference failed */
        k(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, j0> pVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11) {
            this.f52401a = pVar;
            this.f52402b = kVOnlineOrderEntryUiModel;
            this.f52403c = i11;
        }

        public final void a() {
            this.f52401a.invoke(this.f52402b, Integer.valueOf(this.f52403c));
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsOverviewComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.l<Boolean, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f52404a;

        l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f52404a = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            if (!f0.P(this.f52404a) || z11) {
                return;
            }
            f0.Q(this.f52404a, false);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsOverviewComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.a<InterfaceC3848i2<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f52405a = new m();

        m() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3848i2<Boolean> invoke() {
            return C3886n5.e(Boolean.TRUE, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52406a;

        public n(List list) {
            this.f52406a = list;
        }

        public final Object a(int i11) {
            this.f52406a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f52408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f52409c;

        public o(List list, z30.p pVar, boolean z11) {
            this.f52407a = list;
            this.f52408b = pVar;
            this.f52409c = z11;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            boolean z11 = true;
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) this.f52407a.get(i11);
            interfaceC3901q.Y(810529383);
            Object[] objArr = {Integer.valueOf(i11)};
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = m.f52405a;
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) k4.d.f(objArr, (z30.a) objE, interfaceC3901q, 48);
            Boolean boolValueOf = Boolean.valueOf(f0.P(interfaceC3848i2));
            Integer numValueOf = Integer.valueOf(i11);
            boolean zX = interfaceC3901q.X(interfaceC3848i2) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            int i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i15 = i14 ^ 48;
            boolean z12 = ((i15 > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32) | zX;
            Object objE2 = interfaceC3901q.E();
            if (z12 || objE2 == companion.a()) {
                objE2 = new j(kVOnlineOrderEntryUiModel, interfaceC3848i2, i11, null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.e(boolValueOf, numValueOf, (z30.p) objE2, interfaceC3901q, i14);
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zX2 = interfaceC3901q.X(this.f52408b) | interfaceC3901q.G(kVOnlineOrderEntryUiModel);
            if ((i15 <= 32 || !interfaceC3901q.d(i11)) && (i13 & 48) != 32) {
                z11 = false;
            }
            boolean z13 = zX2 | z11;
            Object objE3 = interfaceC3901q.E();
            if (z13 || objE3 == companion.a()) {
                objE3 = new k(this.f52408b, kVOnlineOrderEntryUiModel, i11);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarL = l0.l(mVarH, (z30.a) objE3);
            boolean zX3 = interfaceC3901q.X(interfaceC3848i2);
            Object objE4 = interfaceC3901q.E();
            if (zX3 || objE4 == companion.a()) {
                objE4 = new l(interfaceC3848i2);
                interfaceC3901q.w(objE4);
            }
            f0.y(l0.v(mVarL, 50, null, (z30.l) objE4, 2, null), kVOnlineOrderEntryUiModel, false, this.f52409c, interfaceC3901q, 0, 4);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(o4.m mVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        y(mVar, kVOnlineOrderEntryUiModel, z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v20, types: [t2.t3, t2.u3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(o4.m r76, final lb0.KVOrderEntriesUiModel r77, x5.TextStyle r78, boolean r79, boolean r80, boolean r81, float r82, z30.a<l30.j0> r83, kotlin.InterfaceC3901q r84, final int r85, final int r86) {
        /*
            Method dump skipped, instruction units count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.f0.B(o4.m, lb0.f, x5.b4, boolean, boolean, boolean, float, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(KVOrderEntriesUiModel kVOrderEntriesUiModel, r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        List<KVOnlineOrderEntryUiModel> listC = kVOrderEntriesUiModel.c();
        LazyColumn.c(listC.size(), null, new h(g.f52393a, listC), h4.m.c(802480018, true, new i(listC)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(o4.m mVar, KVOrderEntriesUiModel kVOrderEntriesUiModel, TextStyle textStyle, boolean z11, boolean z12, boolean z13, float f11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        B(mVar, kVOrderEntriesUiModel, textStyle, z11, z12, z13, f11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void G(o4.m r67, java.lang.String r68, final java.util.List<lb0.KVOrderEntriesUiModel> r69, z30.l<? super java.lang.String, l30.j0> r70, kotlin.InterfaceC3901q r71, final int r72, final int r73) {
        /*
            Method dump skipped, instruction units count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.f0.G(o4.m, java.lang.String, java.util.List, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(z30.l lVar, KVOrderEntriesUiModel kVOrderEntriesUiModel) {
        String shopId = kVOrderEntriesUiModel.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        lVar.invoke(shopId);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(o4.m mVar, String str, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        G(mVar, str, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void K(o4.m r88, java.lang.String r89, java.lang.String r90, java.lang.String r91, final java.util.List<ib0.KVOnlineOrderEntryUiModel> r92, z30.l<? super java.lang.String, l30.j0> r93, z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r94, boolean r95, z30.a<l30.j0> r96, boolean r97, boolean r98, kotlin.InterfaceC3901q r99, final int r100, final int r101, final int r102) {
        /*
            Method dump skipped, instruction units count: 1851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.f0.K(o4.m, java.lang.String, java.lang.String, java.lang.String, java.util.List, z30.l, z30.p, boolean, z30.a, boolean, boolean, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i11) {
        kotlin.jvm.internal.s.i(kVOnlineOrderEntryUiModel, "<unused var>");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(List list, z30.p pVar, boolean z11, r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        LazyColumn.c(list.size(), null, new n(list), h4.m.c(2039820996, true, new o(list, pVar, z11)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(String str, z30.a aVar) {
        e90.a.f25306a.a(new n80.a(str, null, "eerder_gekocht", 2, null));
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(o4.m mVar, String str, String str2, String str3, List list, z30.l lVar, z30.p pVar, boolean z11, z30.a aVar, boolean z12, boolean z13, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        K(mVar, str, str2, str3, list, lVar, pVar, z11, aVar, z12, z13, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(o4.m r67, java.lang.String r68, java.lang.String r69, final java.util.List<ib0.KVOnlineOrderEntryUiModel> r70, final java.util.List<ib0.KVOnlineOrderEntryUiModel> r71, kotlin.InterfaceC3901q r72, final int r73, final int r74) {
        /*
            Method dump skipped, instruction units count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.f0.t(o4.m, java.lang.String, java.lang.String, java.util.List, java.util.List, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(final List list, final List list2, r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (!list.isEmpty()) {
            r0.g(LazyColumn, null, null, h4.m.c(-773330174, true, new z30.q() { // from class: nd0.e0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f0.v(list, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyColumn.c(list.size(), null, new b(a.f52385a, list), h4.m.c(802480018, true, new c(list)));
        }
        if (!list2.isEmpty()) {
            r0.g(LazyColumn, null, null, h4.m.c(305704875, true, new z30.q() { // from class: nd0.n
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f0.w(list2, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyColumn.c(list2.size(), null, new e(d.f52389a, list2), h4.m.c(802480018, true, new f(list2)));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(List list, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-773330174, i11, -1, "nl.kruidvat.customer.app.ui.plp.utils.MissingProductsComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductsOverviewComposable.kt:290)");
            }
            o4.m mVarN = e3.n(o4.m.INSTANCE, l6.i.j(16));
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.checkout_available_products_title, new Object[]{Integer.valueOf(list.size())}, interfaceC3901q, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 3, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 24960, 110588);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(List list, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(305704875, i11, -1, "nl.kruidvat.customer.app.ui.plp.utils.MissingProductsComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductsOverviewComposable.kt:313)");
            }
            o4.m mVarN = e3.n(o4.m.INSTANCE, l6.i.j(16));
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.checkout_missing_products_title, new Object[]{Integer.valueOf(list.size())}, interfaceC3901q, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 3, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 24960, 110588);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(o4.m mVar, String str, String str2, List list, List list2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(mVar, str, str2, list, list2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void y(o4.m r101, final ib0.KVOnlineOrderEntryUiModel r102, boolean r103, boolean r104, kotlin.InterfaceC3901q r105, final int r106, final int r107) {
        /*
            Method dump skipped, instruction units count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.f0.y(o4.m, ib0.j, boolean, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }
}
