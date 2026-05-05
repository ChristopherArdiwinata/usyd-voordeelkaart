package cc0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageFormat;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfAdditionalInformation;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.OrderWarning;
import da0.QuantityUpdate;
import ee0.l0;
import f70.o0;
import ie0.ProductMedicalInfo;
import ie0.ProductUiState;
import kotlin.C1435p;
import kotlin.C1437r;
import kotlin.C2396g1;
import kotlin.C3126q1;
import kotlin.C3210z3;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3197y;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l00.a;
import l30.j0;
import l30.v;
import l6.x;
import n5.g;
import o4.e;
import o4.m;
import t2.d1;
import t2.e3;
import t2.f0;
import t2.j;
import t2.p1;
import t2.q3;
import t2.u3;
import t2.x3;
import t2.y;
import x5.TextStyle;
import xc0.j1;

/* JADX INFO: compiled from: DigitalSavingsProductEntry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aU\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006 ²\u0006\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lie0/e0;", "productUiState", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "additionalInformation", "", "availableCards", "", "isScrolling", "Lkotlin/Function1;", "Lda0/p;", "Ll30/j0;", "onUpdateCart", "Lda0/k;", "onQuantityWarning", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductDetails", "j", "(Lo4/m;Lie0/e0;Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;IZLz30/l;Lz30/l;Lz30/l;Lz3/q;II)V", "", "image", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "fullPrice", "outOfStockLabel", "additionalInformationAttributes", "v", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;Lz3/q;II)V", "Ll6/s;", "cellSize", "pendingQuantityWarning", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: compiled from: DigitalSavingsProductEntry.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.redeem.DigitalSavingsProductEntryKt$DigitalSavingsProductEntry$1$1", f = "DigitalSavingsProductEntry.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<OrderWarning> f12792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ProductUiState f12793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<OrderWarning, j0> f12794d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC3848i2<OrderWarning> interfaceC3848i2, ProductUiState productUiState, z30.l<? super OrderWarning, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12792b = interfaceC3848i2;
            this.f12793c = productUiState;
            this.f12794d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12792b, this.f12793c, this.f12794d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12791a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            OrderWarning orderWarningO = j.o(this.f12792b);
            if (orderWarningO != null) {
                ProductUiState productUiState = this.f12793c;
                z30.l<OrderWarning, j0> lVar = this.f12794d;
                InterfaceC3848i2<OrderWarning> interfaceC3848i2 = this.f12792b;
                if (orderWarningO.getQuantity() == productUiState.getQuantity()) {
                    lVar.invoke(orderWarningO);
                    j.p(interfaceC3848i2, null);
                }
            }
            return j0.f45804a;
        }
    }

    public static final void j(o4.m mVar, final ProductUiState productUiState, final GandalfAdditionalInformation gandalfAdditionalInformation, final int i11, final boolean z11, final z30.l<? super QuantityUpdate, j0> onUpdateCart, final z30.l<? super OrderWarning, j0> onQuantityWarning, final z30.l<? super Product, j0> onProductDetails, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar;
        int i15;
        o4.m mVarI;
        s.i(productUiState, "productUiState");
        s.i(onUpdateCart, "onUpdateCart");
        s.i(onQuantityWarning, "onQuantityWarning");
        s.i(onProductDetails, "onProductDetails");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2067267653);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(productUiState) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(gandalfAdditionalInformation) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i14 |= interfaceC3901qJ.G(onUpdateCart) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i12 & 1572864) == 0) {
            i14 |= interfaceC3901qJ.G(onQuantityWarning) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i14 |= interfaceC3901qJ.G(onProductDetails) ? 8388608 : 4194304;
        }
        if (interfaceC3901qJ.q((i14 & 4793491) != 4793490, i14 & 1)) {
            o4.m mVar4 = i16 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(2067267653, i14, -1, "nl.kruidvat.customer.app.ui.digital_saving.redeem.DigitalSavingsProductEntry (DigitalSavingsProductEntry.kt:76)");
            }
            if (gandalfAdditionalInformation != null) {
                Integer numValueOf = Integer.valueOf(gandalfAdditionalInformation.getDigitalSavingsCardCost());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int quantity = productUiState.getQuantity() + (i11 / numValueOf.intValue());
                    final Product product = productUiState.getProduct();
                    Object objE = interfaceC3901qJ.E();
                    InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                    if (objE == companion.a()) {
                        i15 = 2;
                        objE = C3886n5.e(null, null, 2, null);
                        interfaceC3901qJ.w(objE);
                    } else {
                        i15 = 2;
                    }
                    final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
                    Object objE2 = interfaceC3901qJ.E();
                    if (objE2 == companion.a()) {
                        objE2 = C3886n5.e(null, null, i15, null);
                        interfaceC3901qJ.w(objE2);
                    }
                    final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE2;
                    Integer numValueOf2 = Integer.valueOf(productUiState.getQuantity());
                    OrderWarning orderWarningO = o(interfaceC3848i22);
                    boolean zG = interfaceC3901qJ.G(productUiState) | ((i14 & 3670016) == 1048576);
                    Object objE3 = interfaceC3901qJ.E();
                    if (zG || objE3 == companion.a()) {
                        objE3 = new a(interfaceC3848i22, productUiState, onQuantityWarning, null);
                        interfaceC3901qJ.w(objE3);
                    }
                    C3833g1.e(numValueOf2, orderWarningO, (z30.p) objE3, interfaceC3901qJ, 0);
                    o4.m mVarD = n2.j.d(mVar4, ce0.a.e0(), null, 2, null);
                    o4.m mVar5 = mVar4;
                    j.m mVarK = t2.j.f70622a.k();
                    e.Companion companion2 = o4.e.INSTANCE;
                    InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                    o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
                    g.Companion companion3 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB = companion3.b();
                    if (interfaceC3901qJ.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901qJ.J();
                    if (interfaceC3901qJ.getInserting()) {
                        interfaceC3901qJ.M(aVarB);
                    } else {
                        interfaceC3901qJ.u();
                    }
                    InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
                    C3970z5.g(interfaceC3901qC, companion3.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
                    t2.j0 j0Var = t2.j0.f70646a;
                    m.Companion companion4 = o4.m.INSTANCE;
                    InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
                    int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                    o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion4);
                    z30.a<n5.g> aVarB2 = companion3.b();
                    if (interfaceC3901qJ.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901qJ.J();
                    if (interfaceC3901qJ.getInserting()) {
                        interfaceC3901qJ.M(aVarB2);
                    } else {
                        interfaceC3901qJ.u();
                    }
                    InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
                    C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
                    C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                    C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                    C3970z5.g(interfaceC3901qC2, companion3.a());
                    C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                    y yVar = y.f70889a;
                    String strD = C1437r.d(product, ImageFormat.PRODUCT);
                    String name = product.getName();
                    String shortDescription = product.getShortDescription();
                    String outOfStockLabel = productUiState.getOutOfStockLabel();
                    String strF = C1435p.f(product.getPrice());
                    o4.m mVarH = x3.h(companion4, 0.0f, 1, null);
                    boolean zG2 = ((i14 & 29360128) == 8388608) | interfaceC3901qJ.G(product);
                    Object objE4 = interfaceC3901qJ.E();
                    if (zG2 || objE4 == companion.a()) {
                        objE4 = new z30.a() { // from class: cc0.d
                            @Override // z30.a
                            public final Object invoke() {
                                return j.q(onProductDetails, product);
                            }
                        };
                        interfaceC3901qJ.w(objE4);
                    }
                    o4.m mVarL = l0.l(mVarH, (z30.a) objE4);
                    Object objE5 = interfaceC3901qJ.E();
                    if (objE5 == companion.a()) {
                        objE5 = new z30.l() { // from class: cc0.e
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return j.r(interfaceC3848i2, (InterfaceC2371a0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE5);
                    }
                    o4.m mVarA = C2396g1.a(mVarL, (z30.l) objE5);
                    float f11 = 16;
                    int i17 = i14;
                    v(e3.n(mVarA, l6.i.j(f11)), strD, name, shortDescription, strF, outOfStockLabel, gandalfAdditionalInformation, interfaceC3901qJ, (i14 << 12) & 3670016, 0);
                    int quantity2 = productUiState.getQuantity();
                    int cartMinOrderQuantity = productUiState.getCartMinOrderQuantity();
                    Integer stockLevel = productUiState.getStockLevel();
                    boolean isOutOfStock = productUiState.getIsOutOfStock();
                    EnumC3197y cartProductType = productUiState.getCartProductType();
                    ProductMedicalInfo medicalInfo = productUiState.getMedicalInfo();
                    String name2 = productUiState.getProduct().getName();
                    float fD = k00.a.d(36, 0.0f, new a.Max(l6.i.j(48), null), interfaceC3901qJ, 6, 1);
                    float fJ = l6.i.j(f11);
                    float fJ2 = l6.i.j(32);
                    interfaceC3901qJ.Y(929158603);
                    o4.m mVarJ = yVar.j(companion4, companion2.f());
                    l6.s sVarM = m(interfaceC3848i2);
                    Integer numValueOf3 = sVarM != null ? Integer.valueOf((int) (sVarM.getPackedValue() & 4294967295L)) : null;
                    if (numValueOf3 == null) {
                        interfaceC3901qJ.Y(-1997245614);
                        interfaceC3901qJ.R();
                        mVarI = null;
                    } else {
                        interfaceC3901qJ.Y(-1997245613);
                        mVarI = x3.i(mVarJ, j1.n(numValueOf3.intValue(), interfaceC3901qJ, 0));
                        interfaceC3901qJ.R();
                    }
                    if (mVarI != null) {
                        mVarJ = mVarI;
                    }
                    interfaceC3901qJ.R();
                    Integer numValueOf4 = Integer.valueOf(quantity);
                    Object objE6 = interfaceC3901qJ.E();
                    if (objE6 == companion.a()) {
                        objE6 = new z30.l() { // from class: cc0.f
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return j.s(interfaceC3848i22, (OrderWarning) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE6);
                    }
                    z30.l lVar = (z30.l) objE6;
                    Object objE7 = interfaceC3901qJ.E();
                    o4.m mVar6 = mVarJ;
                    if (objE7 == companion.a()) {
                        objE7 = new z30.a() { // from class: cc0.g
                            @Override // z30.a
                            public final Object invoke() {
                                return j.t();
                            }
                        };
                        interfaceC3901qJ.w(objE7);
                    }
                    z30.a aVar = (z30.a) objE7;
                    Object objE8 = interfaceC3901qJ.E();
                    if (objE8 == companion.a()) {
                        objE8 = new z30.l() { // from class: cc0.h
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return j.u((String) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE8);
                    }
                    C3210z3.F(mVar6, quantity2, numValueOf4, cartMinOrderQuantity, stockLevel, isOutOfStock, false, medicalInfo, name2, z11, fD, fJ, fJ2, true, false, false, 0L, true, false, false, false, cartProductType, 0, 0, false, false, onUpdateCart, lVar, null, null, aVar, (z30.l) objE8, interfaceC3901qJ, ((i17 << 15) & 1879048192) | 1572864, 12807600, ((i17 << 3) & 3670016) | 12582912, 54, 870121472, 0);
                    interfaceC3901qJ.y();
                    C3353j2.h(x3.h(companion4, 0.0f, 1, null), k00.a.g(1, interfaceC3901qJ, 6), ce0.a.j(), interfaceC3901qJ, 390, 0);
                    interfaceC3901qJ = interfaceC3901qJ;
                    interfaceC3901qJ.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    mVar3 = mVar5;
                }
            }
            final o4.m mVar7 = mVar4;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3878m4M = interfaceC3901qJ.m();
            if (interfaceC3878m4M != null) {
                pVar = new z30.p() { // from class: cc0.c
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return j.k(mVar7, productUiState, gandalfAdditionalInformation, i11, z11, onUpdateCart, onQuantityWarning, onProductDetails, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3878m4M.a(pVar);
            }
            return;
        }
        interfaceC3901qJ.N();
        mVar3 = mVar2;
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: cc0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j.l(mVar3, productUiState, gandalfAdditionalInformation, i11, z11, onUpdateCart, onQuantityWarning, onProductDetails, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o4.m mVar, ProductUiState productUiState, GandalfAdditionalInformation gandalfAdditionalInformation, int i11, boolean z11, z30.l lVar, z30.l lVar2, z30.l lVar3, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        j(mVar, productUiState, gandalfAdditionalInformation, i11, z11, lVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, ProductUiState productUiState, GandalfAdditionalInformation gandalfAdditionalInformation, int i11, boolean z11, z30.l lVar, z30.l lVar2, z30.l lVar3, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        j(mVar, productUiState, gandalfAdditionalInformation, i11, z11, lVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    private static final l6.s m(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void n(InterfaceC3848i2<l6.s> interfaceC3848i2, l6.s sVar) {
        interfaceC3848i2.setValue(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderWarning o(InterfaceC3848i2<OrderWarning> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(InterfaceC3848i2<OrderWarning> interfaceC3848i2, OrderWarning orderWarning) {
        interfaceC3848i2.setValue(orderWarning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(z30.l lVar, Product product) {
        lVar.invoke(product);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        s.i(it, "it");
        if (m(interfaceC3848i2) == null) {
            n(interfaceC3848i2, l6.s.b(it.b()));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        s.i(it, "it");
        p(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    public static final void v(o4.m mVar, final String str, final String str2, final String str3, final String str4, final String str5, final GandalfAdditionalInformation gandalfAdditionalInformation, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2077541106);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(str4) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.X(str5) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(gandalfAdditionalInformation) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-2077541106, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.redeem.DigitalSavingsProductEntryInfo (DigitalSavingsProductEntry.kt:173)");
            }
            t2.j jVar = t2.j.f70622a;
            j.f fVarR = jVar.r(l6.i.j(16));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, companion.l(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVar5 = mVar4;
            C3126q1.b(str, x3.r(companion3, l6.i.j(80)), null, null, null, null, null, interfaceC3901qJ, ((i13 >> 3) & 14) | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            float f11 = 8;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.t(l6.i.j(f11), companion.l()), companion.k(), interfaceC3901qJ, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String str6 = str2 == null ? "" : str2;
            C3423nc.o(str6, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            String str7 = str3 == null ? "" : str3;
            C3423nc.o(str7, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            d1.h(null, null, jVar.d(), null, 0, 0, h4.m.e(1798995725, true, new z30.q() { // from class: cc0.a
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return j.w(gandalfAdditionalInformation, str4, (p1) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 1573248, 59);
            if (str5 == null) {
                interfaceC3901qJ.Y(-1145058262);
                interfaceC3901qJ.R();
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-1145058261);
                C3423nc.o(str5, e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.k(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
                interfaceC3901q2 = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: cc0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j.x(mVar3, str, str2, str3, str4, str5, gandalfAdditionalInformation, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 w(com.ovolab.aswgandalf.model.GandalfAdditionalInformation r52, java.lang.String r53, t2.p1 r54, kotlin.InterfaceC3901q r55, int r56) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cc0.j.w(com.ovolab.aswgandalf.model.GandalfAdditionalInformation, java.lang.String, t2.p1, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(o4.m mVar, String str, String str2, String str3, String str4, String str5, GandalfAdditionalInformation gandalfAdditionalInformation, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v(mVar, str, str2, str3, str4, str5, gandalfAdditionalInformation, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
