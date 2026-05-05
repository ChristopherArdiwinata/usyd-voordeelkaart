package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.a0;
import f70.b2;
import f70.e1;
import f70.e2;
import f70.o0;
import f70.p0;
import f70.w2;
import f70.y0;
import fa0.UIError;
import g80.c;
import ib0.KVCartUiModel;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1431l;
import kotlin.C1437r;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import na0.f;
import na0.h;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: fb0.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartUseCase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JØ\u0001\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2,\u0010\u0014\u001a(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152,\b\u0002\u0010\u001a\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00102 \b\u0002\u0010\u001c\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJf\u0010(\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b(\u0010)J`\u0010.\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010-\u001a\u00020\bH\u0086@¢\u0006\u0004\b.\u0010/J,\u00101\u001a\u00020\u000e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0086@¢\u0006\u0004\b1\u00102J>\u00107\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u00020\b2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b7\u00108J\r\u0010:\u001a\u000209¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u000e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u000e¢\u0006\u0004\b?\u0010@Jt\u0010A\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\f\u001a\u00020\b2,\u0010\u0014\u001a(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0082@¢\u0006\u0004\bA\u0010BJj\u0010C\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2,\u0010\u0014\u001a(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0082@¢\u0006\u0004\bC\u0010DJ~\u0010E\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2,\b\u0002\u0010\u001a\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00102 \b\u0002\u0010\u001c\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001bH\u0082@¢\u0006\u0004\bE\u0010FJ:\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00120K2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010I\u001a\u0004\u0018\u00010\u001f2\u0006\u0010J\u001a\u00020\u001fH\u0082@¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010@J\u0017\u0010P\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020GH\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020G0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00190V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010XR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lfb0/c6;", "", "Lna0/f;", "cartRepository", "Lqb0/b;", "cartSharedPreferences", "<init>", "(Lna0/f;Lqb0/b;)V", "", "isMiniCart", "isUserOffline", "shouldCheckStockLevel", "triggerCartMerge", "Lkotlin/Function1;", "Ll30/j0;", "onLoadStateChange", "Lkotlin/Function3;", "Lib0/f;", "Lfa0/d;", "Lkotlin/coroutines/Continuation;", "onCartLoad", "Lkotlin/Function0;", "onAuxiliaryApiCall", "Lna0/h;", "", "Lib0/j;", "onEditedCartUpdate", "Lkotlin/Function2;", "onUneditedCartUpdate", "w", "(ZZZZLz30/l;Lz30/q;Lz30/a;Lz30/q;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newQuantity", "entryUiModel", "index", "Lg80/c;", "listId", "onLoadStart", "onEdit", "onError", "A", "(ILib0/j;ILg80/c;Lz30/a;Lz30/a;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kvEntry", "onShowRestorePopup", "onHideRestorePopup", "isTalkbackEnabled", "q", "(Lib0/j;Lz30/a;Lz30/a;Lz30/a;Lz30/l;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRestoreOfflineEntries", "v", "(Lz30/a;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "productCode", "quantity", "isImmediate", "m", "(Ljava/lang/String;Ljava/lang/String;ZLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/b2;", "t", "()Lf70/b2;", "onClear", "o", "(Lz30/a;)V", "n", "()V", "r", "(ZLz30/l;ZLz30/q;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "(ZLz30/l;Lz30/q;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "(ZLz30/l;Lz30/q;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "orderEntry", "promoNumber", "approvedQuantity", "Ll30/s;", "p", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "entry", "y", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)V", "a", "Lna0/f;", "b", "Lqb0/b;", "", "c", "Ljava/util/List;", "onlineRestorableEntries", "Lf70/a0;", "d", "Lf70/a0;", "popupJob", "e", "Z", "isEdited", "f", "entriesBeforeEdit", "Lf70/o0;", "g", "Lf70/o0;", "coroutineScope", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1993c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final qb0.b cartSharedPreferences;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<OrderEntry> onlineRestorableEntries;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a0 popupJob;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isEdited;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<KVOnlineOrderEntryUiModel> entriesBeforeEdit;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: fb0.c6$a */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28693a;

        static {
            int[] iArr = new int[EnumC2024g5.values().length];
            try {
                iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f28693a = iArr;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$b */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$addSuperdealProductToCart$2", f = "CartUseCase.kt", l = {382}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28694a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f28696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f28697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f28698e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, boolean z11, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f28696c = str;
            this.f28697d = str2;
            this.f28698e = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return C1993c6.this.new b(this.f28696c, this.f28697d, this.f28698e, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Object> continuation) {
            return invoke2((Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws fa0.a {
            Object objV;
            Object objF = q30.b.f();
            int i11 = this.f28694a;
            if (i11 == 0) {
                v.b(obj);
                na0.f fVar = C1993c6.this.cartRepository;
                Product product = new Product(null, null, null, null, null, null, null, null, null, null, null, null, this.f28696c, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null);
                int i12 = Integer.parseInt(this.f28697d);
                boolean z11 = this.f28698e;
                this.f28694a = 1;
                objV = na0.f.v(fVar, product, i12, null, false, z11, this, 12, null);
                if (objV == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objV = obj;
            }
            ((f.c) objV).a();
            d80.a.f23479a.h(new Product(null, null, null, null, null, null, null, null, null, null, null, null, this.f28696c, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null), 0, Integer.parseInt(this.f28697d), null, new c.Upsell(null, 1, null));
            return na0.f.X(C1993c6.this.cartRepository, false, 1, null);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<Object> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$c */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$addSuperdealProductToCart$3", f = "CartUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "exception", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<Throwable, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f28700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<UIError, j0> f28701c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super UIError, j0> lVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f28701c = lVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
            return ((c) create(th2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f28701c, continuation);
            cVar.f28700b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Throwable th2 = (Throwable) this.f28700b;
            q30.b.f();
            if (this.f28699a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f28701c.invoke(fa0.e.g(th2, null, null, 3, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$d */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {328, 336}, m = "deleteApprovablePromo", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f28706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f28707f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f28708g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f28709h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f28710i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f28712k;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28710i = obj;
            this.f28712k |= Integer.MIN_VALUE;
            return C1993c6.this.p(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$e */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {236, 249, 259, 272}, m = "deleteEntry", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f28717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f28718f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f28719g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f28720h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f28721i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f28722j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f28723k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f28724l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f28726n;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28724l = obj;
            this.f28726n |= Integer.MIN_VALUE;
            return C1993c6.this.q(null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$f */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$deleteEntry$2$1", f = "CartUseCase.kt", l = {293}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C1993c6 f28731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderEntry f28732f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z30.a<j0> aVar, boolean z11, z30.a<j0> aVar2, C1993c6 c1993c6, OrderEntry orderEntry, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f28728b = aVar;
            this.f28729c = z11;
            this.f28730d = aVar2;
            this.f28731e = c1993c6;
            this.f28732f = orderEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f28728b, this.f28729c, this.f28730d, this.f28731e, this.f28732f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String strB;
            Object objF = q30.b.f();
            int i11 = this.f28727a;
            if (i11 == 0) {
                v.b(obj);
                this.f28728b.invoke();
                long j11 = this.f28729c ? 6000L : 3000L;
                this.f28727a = 1;
                if (y0.b(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f28730d.invoke();
            this.f28731e.onlineRestorableEntries.clear();
            Product product = this.f28732f.getProduct();
            if (product != null && (strB = C1437r.b(product)) != null) {
                this.f28731e.cartSharedPreferences.m(strB, false);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$g */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$getCartJob$2", f = "CartUseCase.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingEnd}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28733a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f28736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<KVCartUiModel, UIError, Continuation<? super j0>, Object> f28737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28738f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(boolean z11, z30.l<? super Boolean, j0> lVar, q<? super KVCartUiModel, ? super UIError, ? super Continuation<? super j0>, ? extends Object> qVar, z30.a<j0> aVar, Continuation<? super g> continuation) {
            super(1, continuation);
            this.f28735c = z11;
            this.f28736d = lVar;
            this.f28737e = qVar;
            this.f28738f = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return C1993c6.this.new g(this.f28735c, this.f28736d, this.f28737e, this.f28738f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28733a;
            if (i11 == 0) {
                v.b(obj);
                C1993c6 c1993c6 = C1993c6.this;
                boolean z11 = this.f28735c;
                z30.l<Boolean, j0> lVar = this.f28736d;
                q<KVCartUiModel, UIError, Continuation<? super j0>, Object> qVar = this.f28737e;
                z30.a<j0> aVar = this.f28738f;
                this.f28733a = 1;
                if (c1993c6.z(z11, lVar, qVar, aVar, this) == objF) {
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
            return ((g) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$h */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {127, 128}, m = "getMiniCartJob", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f28739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f28743e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f28745g;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28743e = obj;
            this.f28745g |= Integer.MIN_VALUE;
            return C1993c6.this.s(false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$i */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$getMiniCartJob$2", f = "CartUseCase.kt", l = {152}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/h;", "cartState", "Ll30/j0;", "<anonymous>", "(Lna0/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements p<na0.h, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f28749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f28750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f28751f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C1993c6 f28752g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ q<KVCartUiModel, na0.h, List<KVOnlineOrderEntryUiModel>, j0> f28753h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ p<KVCartUiModel, na0.h, j0> f28754i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(z30.l<? super Boolean, j0> lVar, C1993c6 c1993c6, q<? super KVCartUiModel, ? super na0.h, ? super List<KVOnlineOrderEntryUiModel>, j0> qVar, p<? super KVCartUiModel, ? super na0.h, j0> pVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f28751f = lVar;
            this.f28752g = c1993c6;
            this.f28753h = qVar;
            this.f28754i = pVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(na0.h hVar, Continuation<? super j0> continuation) {
            return ((i) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f28751f, this.f28752g, this.f28753h, this.f28754i, continuation);
            iVar.f28750e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            OrderEntry orderEntry;
            Object next;
            Product product;
            Product product2;
            List<KVOnlineOrderEntryUiModel> listQ;
            Product product3;
            Product product4;
            na0.h hVar = (na0.h) this.f28750e;
            Object objF = q30.b.f();
            int i11 = this.f28749d;
            if (i11 == 0) {
                v.b(obj);
                this.f28751f.invoke(kotlin.coroutines.jvm.internal.b.a(hVar instanceof h.InProgress));
                if (!this.f28752g.isEdited) {
                    Cart cart = hVar.getCart();
                    KVCartUiModel kVCartUiModelA = cart != null ? ib0.g.a(cart, null, this.f28752g.cartSharedPreferences.h(), true) : null;
                    this.f28752g.entriesBeforeEdit.clear();
                    List list = this.f28752g.entriesBeforeEdit;
                    List<KVOnlineOrderEntryUiModel> listQ2 = kVCartUiModelA != null ? kVCartUiModelA.q() : null;
                    if (listQ2 == null) {
                        listQ2 = u.n();
                    }
                    list.addAll(listQ2);
                    p<KVCartUiModel, na0.h, j0> pVar = this.f28754i;
                    if (pVar != null) {
                        pVar.invoke(kVCartUiModelA, hVar);
                    }
                    return j0.f45804a;
                }
                Cart cart2 = hVar.getCart();
                KVCartUiModel kVCartUiModelB = cart2 != null ? ib0.g.b(cart2, null, this.f28752g.cartSharedPreferences.h(), false, 4, null) : null;
                if (kVCartUiModelB == null || (listQ = kVCartUiModelB.q()) == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(u.y(listQ, 10));
                    Iterator<T> it = listQ.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((KVOnlineOrderEntryUiModel) it.next()).getEntry());
                    }
                    C1993c6 c1993c6 = this.f28752g;
                    arrayList = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        OrderEntry orderEntry2 = (OrderEntry) obj2;
                        List list2 = c1993c6.entriesBeforeEdit;
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                OrderEntry entry = ((KVOnlineOrderEntryUiModel) it2.next()).getEntry();
                                if (s.e((entry == null || (product4 = entry.getProduct()) == null) ? null : C1437r.b(product4), (orderEntry2 == null || (product3 = orderEntry2.getProduct()) == null) ? null : C1437r.b(product3))) {
                                    arrayList.add(obj2);
                                    break;
                                }
                            }
                        }
                    }
                }
                List<KVOnlineOrderEntryUiModel> list3 = this.f28752g.entriesBeforeEdit;
                ArrayList arrayList3 = new ArrayList(u.y(list3, 10));
                for (KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel : list3) {
                    if (arrayList != null) {
                        Iterator it3 = arrayList.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            OrderEntry orderEntry3 = (OrderEntry) next;
                            String strB = (orderEntry3 == null || (product2 = orderEntry3.getProduct()) == null) ? null : C1437r.b(product2);
                            OrderEntry entry2 = kVOnlineOrderEntryUiModel.getEntry();
                            if (s.e(strB, (entry2 == null || (product = entry2.getProduct()) == null) ? null : C1437r.b(product))) {
                                break;
                            }
                        }
                        orderEntry = (OrderEntry) next;
                    } else {
                        orderEntry = null;
                    }
                    arrayList3.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModel, orderEntry, false, null, false, false, false, 62, null));
                }
                q<KVCartUiModel, na0.h, List<KVOnlineOrderEntryUiModel>, j0> qVar = this.f28753h;
                if (qVar != null) {
                    qVar.invoke(kVCartUiModelB, hVar, arrayList3);
                }
                this.f28750e = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f28746a = kotlin.coroutines.jvm.internal.l.a(kVCartUiModelB);
                this.f28747b = kotlin.coroutines.jvm.internal.l.a(arrayList);
                this.f28748c = kotlin.coroutines.jvm.internal.l.a(arrayList3);
                this.f28749d = 1;
                if (y0.b(3000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f28752g.isEdited = false;
            na0.f.X(this.f28752g.cartRepository, false, 1, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$j */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {360}, m = "restoreEntry", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28758d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f28759e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f28761g;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28759e = obj;
            this.f28761g |= Integer.MIN_VALUE;
            return C1993c6.this.v(null, null, this);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$k */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {105, R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "updateCart", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f28762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f28766e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f28768g;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28766e = obj;
            this.f28768g |= Integer.MIN_VALUE;
            return C1993c6.this.z(false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: fb0.c6$l */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$updateCart$2", f = "CartUseCase.kt", l = {111}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lna0/h;", "cartState", "", "Lib0/i;", "offlineNotessState", "Ll30/j0;", "<anonymous>", "(Lna0/h;Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements q<na0.h, List<KVOfflineOrderEntryUiModel>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f28770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f28771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f28772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<KVCartUiModel, UIError, Continuation<? super j0>, Object> f28773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C1993c6 f28774f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28775g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(z30.l<? super Boolean, j0> lVar, q<? super KVCartUiModel, ? super UIError, ? super Continuation<? super j0>, ? extends Object> qVar, C1993c6 c1993c6, z30.a<j0> aVar, Continuation<? super l> continuation) {
            super(3, continuation);
            this.f28772d = lVar;
            this.f28773e = qVar;
            this.f28774f = c1993c6;
            this.f28775g = aVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(na0.h hVar, List<KVOfflineOrderEntryUiModel> list, Continuation<? super j0> continuation) {
            l lVar = new l(this.f28772d, this.f28773e, this.f28774f, this.f28775g, continuation);
            lVar.f28770b = hVar;
            lVar.f28771c = list;
            return lVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            na0.h hVar = (na0.h) this.f28770b;
            List list = (List) this.f28771c;
            Object objF = q30.b.f();
            int i11 = this.f28769a;
            if (i11 == 0) {
                v.b(obj);
                this.f28772d.invoke(kotlin.coroutines.jvm.internal.b.a(hVar instanceof h.InProgress));
                q<KVCartUiModel, UIError, Continuation<? super j0>, Object> qVar = this.f28773e;
                Cart cart = hVar.getCart();
                KVCartUiModel kVCartUiModelB = cart != null ? ib0.g.b(cart, list, this.f28774f.cartSharedPreferences.h(), false, 4, null) : null;
                h.Error error = hVar instanceof h.Error ? (h.Error) hVar : null;
                UIError error2 = error != null ? error.getError() : null;
                this.f28770b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f28771c = kotlin.coroutines.jvm.internal.l.a(list);
                this.f28769a = 1;
                if (qVar.invoke(kVCartUiModelB, error2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f28775g.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$m */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase$updateCart$3", f = "CartUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements p<j0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28776a;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0 j0Var, Continuation<? super j0> continuation) {
            return ((m) create(j0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new m(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f28776a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.c6$n */
    /* JADX INFO: compiled from: CartUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartUseCase", f = "CartUseCase.kt", l = {188}, m = "updateEntry", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f28778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f28781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f28782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f28783g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f28784h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f28785i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f28787k;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f28785i = obj;
            this.f28787k |= Integer.MIN_VALUE;
            return C1993c6.this.A(0, null, 0, null, null, null, null, this);
        }
    }

    public C1993c6(na0.f cartRepository, qb0.b cartSharedPreferences) {
        s.i(cartRepository, "cartRepository");
        s.i(cartSharedPreferences, "cartSharedPreferences");
        this.cartRepository = cartRepository;
        this.cartSharedPreferences = cartSharedPreferences;
        this.onlineRestorableEntries = new ArrayList();
        this.popupJob = e2.b(null, 1, null);
        this.entriesBeforeEdit = new ArrayList();
        this.coroutineScope = p0.a(e1.b().plus(w2.b(null, 1, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object B(C1993c6 c1993c6, int i11, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, int i12, g80.c cVar, z30.a aVar, z30.a aVar2, z30.l lVar, Continuation continuation, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            aVar = new z30.a() { // from class: fb0.z5
                @Override // z30.a
                public final Object invoke() {
                    return C1993c6.C();
                }
            };
        }
        return c1993c6.A(i11, kVOnlineOrderEntryUiModel, i12, cVar, aVar, (i13 & 32) != 0 ? new z30.a() { // from class: fb0.a6
            @Override // z30.a
            public final Object invoke() {
                return C1993c6.D();
            }
        } : aVar2, (i13 & 64) != 0 ? new z30.l() { // from class: fb0.b6
            @Override // z30.l
            public final Object invoke(Object obj2) {
                return C1993c6.E((UIError) obj2);
            }
        } : lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(UIError it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(com.ovolab.asw.consumer2.network.model.order.OrderEntry r17, java.lang.Integer r18, int r19, kotlin.coroutines.Continuation<? super l30.s<java.lang.Boolean, fa0.UIError>> r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.p(com.ovolab.asw.consumer2.network.model.order.OrderEntry, java.lang.Integer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object r(boolean z11, z30.l<? super Boolean, j0> lVar, boolean z12, q<? super KVCartUiModel, ? super UIError, ? super Continuation<? super j0>, ? extends Object> qVar, z30.a<j0> aVar, Continuation<? super j0> continuation) {
        lVar.invoke(kotlin.coroutines.jvm.internal.b.a(true));
        if (z12) {
            Object objT = this.cartRepository.T(new g(z11, lVar, qVar, aVar, null), continuation);
            return objT == q30.b.f() ? objT : j0.f45804a;
        }
        Object objZ = z(z11, lVar, qVar, aVar, continuation);
        return objZ == q30.b.f() ? objZ : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        if (i70.i.j(r12, r4, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(boolean r11, z30.l<? super java.lang.Boolean, l30.j0> r12, z30.q<? super ib0.KVCartUiModel, ? super na0.h, ? super java.util.List<ib0.KVOnlineOrderEntryUiModel>, l30.j0> r13, z30.p<? super ib0.KVCartUiModel, ? super na0.h, l30.j0> r14, kotlin.coroutines.Continuation<? super l30.j0> r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof kotlin.C1993c6.h
            if (r0 == 0) goto L13
            r0 = r15
            fb0.c6$h r0 = (kotlin.C1993c6.h) r0
            int r1 = r0.f28745g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f28745g = r1
            goto L18
        L13:
            fb0.c6$h r0 = new fb0.c6$h
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f28743e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f28745g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r11 = r0.f28742d
            z30.p r11 = (z30.p) r11
            java.lang.Object r11 = r0.f28741c
            z30.q r11 = (z30.q) r11
            java.lang.Object r11 = r0.f28740b
            z30.l r11 = (z30.l) r11
            l30.v.b(r15)
            goto L99
        L38:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L40:
            boolean r11 = r0.f28739a
            java.lang.Object r12 = r0.f28742d
            r14 = r12
            z30.p r14 = (z30.p) r14
            java.lang.Object r12 = r0.f28741c
            r13 = r12
            z30.q r13 = (z30.q) r13
            java.lang.Object r12 = r0.f28740b
            z30.l r12 = (z30.l) r12
            l30.v.b(r15)
        L53:
            r5 = r12
            r7 = r13
            r8 = r14
            goto L6f
        L57:
            l30.v.b(r15)
            na0.f r15 = r10.cartRepository
            ba0.a$c r2 = ba0.a.c.f9891a
            r0.f28740b = r12
            r0.f28741c = r13
            r0.f28742d = r14
            r0.f28739a = r11
            r0.f28745g = r4
            java.lang.Object r15 = r15.I(r2, r11, r0)
            if (r15 != r1) goto L53
            goto L98
        L6f:
            na0.f r12 = r10.cartRepository
            i70.p0 r12 = r12.M()
            fb0.c6$i r4 = new fb0.c6$i
            r9 = 0
            r6 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f28740b = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f28741c = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r8)
            r0.f28742d = r13
            r0.f28739a = r11
            r0.f28745g = r3
            java.lang.Object r11 = i70.i.j(r12, r4, r0)
            if (r11 != r1) goto L99
        L98:
            return r1
        L99:
            l30.j0 r11 = l30.j0.f45804a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.s(boolean, z30.l, z30.q, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void u() {
        b2.a.a(this.popupJob, null, 1, null);
        this.popupJob = e2.b(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object x(C1993c6 c1993c6, boolean z11, boolean z12, boolean z13, boolean z14, z30.l lVar, q qVar, z30.a aVar, q qVar2, p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            z13 = false;
        }
        if ((i11 & 8) != 0) {
            z14 = false;
        }
        if ((i11 & 128) != 0) {
            qVar2 = null;
        }
        if ((i11 & 256) != 0) {
            pVar = null;
        }
        return c1993c6.w(z11, z12, z13, z14, lVar, qVar, aVar, qVar2, pVar, continuation);
    }

    private final void y(OrderEntry entry) {
        this.onlineRestorableEntries.add(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bf, code lost:
    
        if (i70.i.j(r0, r3, r7) == r10) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(boolean r15, z30.l<? super java.lang.Boolean, l30.j0> r16, z30.q<? super ib0.KVCartUiModel, ? super fa0.UIError, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r17, z30.a<l30.j0> r18, kotlin.coroutines.Continuation<? super l30.j0> r19) {
        /*
            r14 = this;
            r1 = r19
            boolean r2 = r1 instanceof kotlin.C1993c6.k
            if (r2 == 0) goto L16
            r2 = r1
            fb0.c6$k r2 = (kotlin.C1993c6.k) r2
            int r4 = r2.f28768g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L16
            int r4 = r4 - r5
            r2.f28768g = r4
        L14:
            r7 = r2
            goto L1c
        L16:
            fb0.c6$k r2 = new fb0.c6$k
            r2.<init>(r1)
            goto L14
        L1c:
            java.lang.Object r1 = r7.f28766e
            java.lang.Object r10 = q30.b.f()
            int r2 = r7.f28768g
            r11 = 2
            r4 = 1
            if (r2 == 0) goto L5c
            if (r2 == r4) goto L45
            if (r2 != r11) goto L3d
            java.lang.Object r0 = r7.f28765d
            z30.a r0 = (z30.a) r0
            java.lang.Object r0 = r7.f28764c
            z30.q r0 = (z30.q) r0
            java.lang.Object r0 = r7.f28763b
            z30.l r0 = (z30.l) r0
            l30.v.b(r1)
            goto Lc2
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            boolean r0 = r7.f28762a
            java.lang.Object r2 = r7.f28765d
            z30.a r2 = (z30.a) r2
            java.lang.Object r4 = r7.f28764c
            z30.q r4 = (z30.q) r4
            java.lang.Object r5 = r7.f28763b
            z30.l r5 = (z30.l) r5
            l30.v.b(r1)
            r1 = r4
            r4 = r2
            r2 = r1
            r6 = r0
            r1 = r5
            goto L89
        L5c:
            l30.v.b(r1)
            na0.f r1 = r14.cartRepository
            if (r15 == 0) goto L69
            ba0.a$b r2 = ba0.a.b.f9890a
        L65:
            r5 = r2
            r2 = r16
            goto L6c
        L69:
            ba0.a$c r2 = ba0.a.c.f9891a
            goto L65
        L6c:
            r7.f28763b = r2
            r12 = r17
            r7.f28764c = r12
            r13 = r18
            r7.f28765d = r13
            r7.f28762a = r15
            r7.f28768g = r4
            r6 = 0
            r8 = 2
            r9 = 0
            r4 = r1
            java.lang.Object r1 = na0.f.J(r4, r5, r6, r7, r8, r9)
            if (r1 != r10) goto L85
            goto Lc1
        L85:
            r6 = r15
            r1 = r2
            r2 = r12
            r4 = r13
        L89:
            na0.f r0 = r14.cartRepository
            i70.p0 r8 = r0.M()
            qb0.b r0 = r14.cartSharedPreferences
            i70.g r9 = r0.g()
            fb0.c6$l r0 = new fb0.c6$l
            r5 = 0
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            i70.g r0 = i70.i.m(r8, r9, r0)
            fb0.c6$m r3 = new fb0.c6$m
            r3.<init>(r5)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r1)
            r7.f28763b = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r2)
            r7.f28764c = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r4)
            r7.f28765d = r1
            r7.f28762a = r6
            r7.f28768g = r11
            java.lang.Object r0 = i70.i.j(r0, r3, r7)
            if (r0 != r10) goto Lc2
        Lc1:
            return r10
        Lc2:
            l30.j0 r0 = l30.j0.f45804a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.z(boolean, z30.l, z30.q, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(int r6, ib0.KVOnlineOrderEntryUiModel r7, int r8, g80.c r9, z30.a<l30.j0> r10, z30.a<l30.j0> r11, z30.l<? super fa0.UIError, l30.j0> r12, kotlin.coroutines.Continuation<? super l30.j0> r13) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.A(int, ib0.j, int, g80.c, z30.a, z30.a, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object m(String str, String str2, boolean z11, z30.l<? super UIError, j0> lVar, Continuation<? super j0> continuation) {
        Object objB = C1431l.b(new b(str, str2, z11, null), new c(lVar, null), continuation);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }

    public final void n() {
        this.onlineRestorableEntries.clear();
        b2.a.a(this.popupJob, null, 1, null);
        this.isEdited = false;
        this.entriesBeforeEdit.clear();
    }

    public final void o(z30.a<j0> onClear) {
        s.i(onClear, "onClear");
        onClear.invoke();
        na0.f.X(this.cartRepository, false, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0165, code lost:
    
        if (r6 == r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01fc, code lost:
    
        if (r6 == r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x024e, code lost:
    
        if (r6 == r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0291, code lost:
    
        if (r6 == r7) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02fa  */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(ib0.KVOnlineOrderEntryUiModel r27, z30.a<l30.j0> r28, z30.a<l30.j0> r29, z30.a<l30.j0> r30, z30.l<? super fa0.UIError, l30.j0> r31, boolean r32, kotlin.coroutines.Continuation<? super l30.j0> r33) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.q(ib0.j, z30.a, z30.a, z30.a, z30.l, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b2 t() {
        return na0.f.X(this.cartRepository, false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(z30.a<l30.j0> r187, z30.a<l30.j0> r188, kotlin.coroutines.Continuation<? super l30.j0> r189) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1993c6.v(z30.a, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object w(boolean z11, boolean z12, boolean z13, boolean z14, z30.l<? super Boolean, j0> lVar, q<? super KVCartUiModel, ? super UIError, ? super Continuation<? super j0>, ? extends Object> qVar, z30.a<j0> aVar, q<? super KVCartUiModel, ? super na0.h, ? super List<KVOnlineOrderEntryUiModel>, j0> qVar2, p<? super KVCartUiModel, ? super na0.h, j0> pVar, Continuation<? super j0> continuation) {
        if (z11) {
            Object objS = s(z13, lVar, qVar2, pVar, continuation);
            return objS == q30.b.f() ? objS : j0.f45804a;
        }
        Object objR = r(z12, lVar, z14, qVar, aVar, continuation);
        return objR == q30.b.f() ? objR : j0.f45804a;
    }
}
