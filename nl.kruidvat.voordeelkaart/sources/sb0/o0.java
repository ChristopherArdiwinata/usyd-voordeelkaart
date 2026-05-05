package sb0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.List;
import kc0.FieldErrorMessage;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Tooltip;
import kotlin.a9;
import n5.g;
import o4.m;
import sb0.b7;
import sb0.w7;
import t2.j;
import x5.TextStyle;
import yd0.DeliveryPromiseUiModel;

/* JADX INFO: compiled from: CheckoutFirstPartyItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a»\u0001\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lo4/m;", "modifier", "Lsb0/s5;", "uiState", "Lkotlin/Function1;", "Lsb0/m6;", "Ll30/j0;", "onCheckoutTypeSelected", "Lkotlin/Function0;", "onStoreSelect", "Ltb0/kh;", "onTooltip", "Lsb0/z6;", "onSlotSelect", "onAddressEdit", "Lyd0/t;", "onDeliveryPromiseSelect", "onMissingProductsClick", "onMissingProductsDismiss", "", "showDeliveryOnlyBanner", "n", "(Lo4/m;Lsb0/s5;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/a;ZLz3/q;III)V", "onOpenStoresList", "w", "(Lo4/m;Lz30/a;Lz3/q;II)V", "", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_DESCRIPTION, "l", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {

    /* JADX INFO: compiled from: CheckoutFirstPartyItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68042a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h5.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f68042a = iArr;
        }
    }

    private static final void l(o4.m mVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(226378042);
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
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(226378042, i13, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutFallbackDeliveryComposable (CheckoutFirstPartyItem.kt:370)");
            }
            float f11 = 8;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarN = t2.e3.n(n2.j.c(mVar4, ce0.a.Z(), b3.g.c(l6.i.j(f11))), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, (i13 >> 3) & 14, 0, 131070);
            C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, (i13 >> 6) & 14, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.e0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return o0.m(mVar3, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void n(o4.m mVar, CheckoutUiState uiState, final z30.l<? super DeliveryModeUiModel, l30.j0> onCheckoutTypeSelected, final z30.a<l30.j0> onStoreSelect, final z30.l<? super Tooltip, l30.j0> onTooltip, final z30.l<? super DeliverySlotUiModel, l30.j0> onSlotSelect, final z30.a<l30.j0> onAddressEdit, z30.l<? super DeliveryPromiseUiModel, l30.j0> lVar, final z30.l<? super DeliveryPromiseUiModel, l30.j0> lVar2, final z30.a<l30.j0> onMissingProductsDismiss, boolean z11, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        boolean z12;
        int i15;
        int i16;
        final CheckoutUiState checkoutUiState;
        final z30.l<? super DeliveryPromiseUiModel, l30.j0> lVar3;
        final o4.m mVar3;
        z30.l<? super DeliveryPromiseUiModel, l30.j0> lVar4;
        m.Companion companion;
        int i17;
        boolean z13;
        int i18;
        z30.l<? super DeliveryPromiseUiModel, l30.j0> onMissingProductsClick = lVar2;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onCheckoutTypeSelected, "onCheckoutTypeSelected");
        kotlin.jvm.internal.s.i(onStoreSelect, "onStoreSelect");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        kotlin.jvm.internal.s.i(onSlotSelect, "onSlotSelect");
        kotlin.jvm.internal.s.i(onAddressEdit, "onAddressEdit");
        kotlin.jvm.internal.s.i(onMissingProductsClick, "onMissingProductsClick");
        kotlin.jvm.internal.s.i(onMissingProductsDismiss, "onMissingProductsDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1178748460);
        int i19 = i13 & 1;
        if (i19 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i14 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(onCheckoutTypeSelected) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.G(onStoreSelect) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(onTooltip) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onSlotSelect) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onAddressEdit) ? 1048576 : 524288;
        }
        int i21 = i13 & 128;
        if (i21 != 0) {
            i14 |= 12582912;
        } else if ((i11 & 12582912) == 0) {
            i14 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= interfaceC3901qJ.G(onMissingProductsClick) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= interfaceC3901qJ.G(onMissingProductsDismiss) ? 536870912 : 268435456;
        }
        int i22 = i14;
        int i23 = i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i23 != 0) {
            i15 = i23;
            i16 = i12 | 6;
            z12 = z11;
        } else {
            z12 = z11;
            if ((i12 & 6) == 0) {
                i15 = i23;
                i16 = i12 | (interfaceC3901qJ.b(z12) ? 4 : 2);
            } else {
                i15 = i23;
                i16 = i12;
            }
        }
        if (interfaceC3901qJ.q(((i22 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true, i22 & 1)) {
            o4.m mVar4 = i19 != 0 ? o4.m.INSTANCE : mVar2;
            if (i21 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: sb0.d0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return o0.o((DeliveryPromiseUiModel) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                lVar4 = (z30.l) objE;
            } else {
                lVar4 = lVar;
            }
            if (i15 != 0) {
                z12 = false;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1178748460, i22, i16, "nl.kruidvat.customer.app.ui.checkout.CheckoutFirstPartyItem (CheckoutFirstPartyItem.kt:61)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion2 = n5.g.INSTANCE;
            o4.m mVar5 = mVar4;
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
            final z30.l<? super DeliveryPromiseUiModel, l30.j0> lVar5 = lVar4;
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = t2.e3.r(companion3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion4.a()) {
                objE2 = new z30.l() { // from class: sb0.f0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return o0.p((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE2, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_page_title, interfaceC3901qJ, 6);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion5.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            if (z12) {
                interfaceC3901qJ.Y(765517189);
                companion = companion3;
                w.b(t2.e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_only_delivery_banner_title, interfaceC3901qJ, 6), interfaceC3901qJ, 0, 0);
            } else {
                companion = companion3;
                interfaceC3901qJ.Y(762019428);
            }
            interfaceC3901qJ.R();
            o4.m mVarH = t2.x3.h(t2.e3.r(n2.j.d(companion, ce0.a.c(), null, 2, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion4.a()) {
                objE3 = new z30.l() { // from class: sb0.g0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return o0.q((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            q5.i(u5.w.d(mVarH, false, (z30.l) objE3, 1, null), uiState, onCheckoutTypeSelected, onTooltip, interfaceC3901qJ, (i22 & 1008) | ((i22 >> 3) & 7168), 0);
            int i24 = a.f68042a[uiState.getSelectedType().ordinal()];
            if (i24 != 1) {
                if (i24 != 2) {
                    interfaceC3901qJ.Y(774099074);
                    interfaceC3901qJ.R();
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    checkoutUiState = uiState;
                    i17 = i22;
                } else {
                    interfaceC3901qJ.Y(769523009);
                    o4.m mVarR2 = t2.e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
                    StringBuilder sb2 = new StringBuilder();
                    Address deliveryAddress = uiState.getDeliveryAddress();
                    String firstName = deliveryAddress != null ? deliveryAddress.getFirstName() : null;
                    if (firstName == null) {
                        firstName = "";
                    }
                    sb2.append(firstName);
                    sb2.append(" ");
                    Address deliveryAddress2 = uiState.getDeliveryAddress();
                    String lastName = deliveryAddress2 != null ? deliveryAddress2.getLastName() : null;
                    if (lastName == null) {
                        lastName = "";
                    }
                    sb2.append(lastName);
                    checkoutUiState = uiState;
                    e.d(mVarR2, sb2.toString(), uiState.getDeliveryAddress(), onAddressEdit, interfaceC3901qJ, (i22 >> 9) & 7168, 0);
                    m.Companion companion6 = companion;
                    C3353j2.h(t2.x3.h(t2.e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null), l6.i.j(1), ce0.a.j(), interfaceC3901qJ, 438, 0);
                    if (checkoutUiState.getShowWrongAddressPopup()) {
                        interfaceC3901qJ.Y(770333845);
                        Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
                        Object objE4 = interfaceC3901qJ.E();
                        if (objE4 == companion4.a()) {
                            objE4 = kc0.a.SUGGESTED_ADDRESS;
                            interfaceC3901qJ.w(objE4);
                        }
                        kc0.a aVar = (kc0.a) objE4;
                        Object objE5 = interfaceC3901qJ.E();
                        if (objE5 == companion4.a()) {
                            String string = context.getString(aVar.getTitleRes());
                            kotlin.jvm.internal.s.h(string, "getString(...)");
                            Integer subtitleRes = aVar.getSubtitleRes();
                            FieldErrorMessage fieldErrorMessage = new FieldErrorMessage(string, subtitleRes != null ? context.getString(subtitleRes.intValue()) : null);
                            interfaceC3901qJ.w(fieldErrorMessage);
                            objE5 = fieldErrorMessage;
                        }
                        kc0.f.d(t2.x3.h(t2.e3.r(companion6, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null), (FieldErrorMessage) objE5, interfaceC3901qJ, 48, 0);
                        interfaceC3901qJ.R();
                        i18 = i22;
                    } else {
                        interfaceC3901qJ.Y(771354644);
                        b7 homeDeliverySlotsState = checkoutUiState.getHomeDeliverySlotsState();
                        if (homeDeliverySlotsState instanceof b7.Available) {
                            interfaceC3901qJ.Y(771432578);
                            o4.m mVarH2 = t2.x3.h(t2.e3.r(companion6, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                            Object objE6 = interfaceC3901qJ.E();
                            if (objE6 == companion4.a()) {
                                objE6 = new z30.l() { // from class: sb0.i0
                                    @Override // z30.l
                                    public final Object invoke(Object obj) {
                                        return o0.s((u5.i0) obj);
                                    }
                                };
                                interfaceC3901qJ.w(objE6);
                            }
                            o4.m mVarD2 = u5.w.d(mVarH2, false, (z30.l) objE6, 1, null);
                            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.delivery_slots_composable, interfaceC3901qJ, 6), mVarD2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                            i18 = i22;
                            y6.k(t2.e3.r(companion6, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), ((b7.Available) homeDeliverySlotsState).a(), checkoutUiState.getSelectedSlot(), onSlotSelect, interfaceC3901qJ, ((i22 >> 6) & 7168) | 6, 0);
                            interfaceC3901qJ.R();
                        } else {
                            i18 = i22;
                            if (homeDeliverySlotsState instanceof b7.Fallback) {
                                interfaceC3901qJ.Y(772678003);
                                o4.m mVarH3 = t2.x3.h(t2.e3.r(companion6, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_delivery_promise_title, interfaceC3901qJ, 6), mVarH3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), companion5.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                                b7.Fallback fallback = (b7.Fallback) homeDeliverySlotsState;
                                String minDays = fallback.getMinDays();
                                if (minDays == null) {
                                    minDays = "";
                                }
                                String maxDays = fallback.getMaxDays();
                                if (maxDays == null) {
                                    maxDays = "";
                                }
                                l(t2.e3.n(companion6, l6.i.j(f11)), s5.f.c(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_hd_slot_title, new Object[]{minDays, maxDays}, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_hd_delivery_promise_label, interfaceC3901qJ, 6), interfaceC3901qJ, 6, 0);
                                interfaceC3901qJ.R();
                            } else {
                                if (homeDeliverySlotsState != null) {
                                    interfaceC3901qJ.Y(-1914780242);
                                    interfaceC3901qJ.R();
                                    throw new NoWhenBranchMatchedException();
                                }
                                interfaceC3901qJ.Y(-1914694270);
                                interfaceC3901qJ.R();
                            }
                        }
                        interfaceC3901qJ.R();
                    }
                    interfaceC3901qJ.R();
                    l30.j0 j0Var3 = l30.j0.f45804a;
                    i17 = i18;
                }
                z13 = false;
            } else {
                checkoutUiState = uiState;
                interfaceC3901qJ.Y(766436153);
                i17 = i22;
                b5.g(t2.e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), checkoutUiState.getPickupOrder(), !(checkoutUiState.getPickupDeliveryPromiseState() instanceof w7.b), onStoreSelect, interfaceC3901qJ, i22 & 7168, 0);
                m.Companion companion7 = companion;
                o4.m mVarH4 = t2.x3.h(t2.e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_delivery_promise_title, interfaceC3901qJ, 6), mVarH4, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), companion5.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 24960, 110588);
                w7 pickupDeliveryPromiseState = checkoutUiState.getPickupDeliveryPromiseState();
                if (pickupDeliveryPromiseState instanceof w7.Fallback) {
                    interfaceC3901qJ.Y(767663412);
                    w7.Fallback fallback2 = (w7.Fallback) pickupDeliveryPromiseState;
                    String minDays2 = fallback2.getMinDays();
                    if (minDays2 == null) {
                        minDays2 = "";
                    }
                    String maxDays2 = fallback2.getMaxDays();
                    if (maxDays2 == null) {
                        maxDays2 = "";
                    }
                    l(t2.e3.n(companion7, l6.i.j(f11)), s5.f.c(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_cc_pickup_promise_title, new Object[]{minDays2, maxDays2}, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_cc_pickup_promise_label, interfaceC3901qJ, 6), interfaceC3901qJ, 6, 0);
                    interfaceC3901qJ.R();
                    z13 = false;
                } else if (kotlin.jvm.internal.s.e(pickupDeliveryPromiseState, w7.b.f68718a)) {
                    interfaceC3901qJ.Y(768292681);
                    z13 = false;
                    w(t2.e3.n(companion7, l6.i.j(f11)), onStoreSelect, interfaceC3901qJ, ((i17 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                    interfaceC3901qJ.R();
                } else {
                    z13 = false;
                    if (pickupDeliveryPromiseState instanceof w7.Promised) {
                        interfaceC3901qJ.Y(768580020);
                        for (final DeliveryPromiseUiModel deliveryPromiseUiModel : ((w7.Promised) pickupDeliveryPromiseState).c()) {
                            o4.m mVarR3 = t2.e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
                            boolean zG = ((i17 & 29360128) == 8388608) | interfaceC3901qJ.G(deliveryPromiseUiModel);
                            Object objE7 = interfaceC3901qJ.E();
                            if (zG || objE7 == InterfaceC3901q.INSTANCE.a()) {
                                objE7 = new z30.a() { // from class: sb0.h0
                                    @Override // z30.a
                                    public final Object invoke() {
                                        return o0.r(lVar5, deliveryPromiseUiModel);
                                    }
                                };
                                interfaceC3901qJ.w(objE7);
                            }
                            yd0.s.g(mVarR3, deliveryPromiseUiModel, (z30.a) objE7, onMissingProductsClick, interfaceC3901qJ, (i17 >> 15) & 7168, 0);
                            onMissingProductsClick = lVar2;
                        }
                        interfaceC3901qJ.R();
                    } else {
                        if (pickupDeliveryPromiseState != null) {
                            interfaceC3901qJ.Y(-1914902833);
                            interfaceC3901qJ.R();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3901qJ.Y(-1914846462);
                        interfaceC3901qJ.R();
                    }
                }
                interfaceC3901qJ.R();
                l30.j0 j0Var4 = l30.j0.f45804a;
            }
            interfaceC3901qJ.y();
            if (checkoutUiState.getShowMissingProducts()) {
                interfaceC3901qJ.Y(-432946123);
                long jC = ce0.a.c();
                if ((i17 & 1879048192) == 536870912) {
                    z13 = true;
                }
                Object objE8 = interfaceC3901qJ.E();
                if (z13 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                    objE8 = new z30.a() { // from class: sb0.j0
                        @Override // z30.a
                        public final Object invoke() {
                            return o0.t(onMissingProductsDismiss);
                        }
                    };
                    interfaceC3901qJ.w(objE8);
                }
                a9.p(null, null, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE8, null, null, null, null, h4.m.e(1624977569, true, new z30.r() { // from class: sb0.k0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return o0.u(checkoutUiState, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 24576, 0, 6, 1015791);
            } else {
                interfaceC3901qJ.Y(-445106834);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            lVar3 = lVar5;
            mVar3 = mVar5;
        } else {
            checkoutUiState = uiState;
            interfaceC3901qJ.N();
            lVar3 = lVar;
            mVar3 = mVar2;
        }
        final boolean z14 = z12;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final CheckoutUiState checkoutUiState2 = checkoutUiState;
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.l0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return o0.v(mVar3, checkoutUiState2, onCheckoutTypeSelected, onStoreSelect, onTooltip, onSlotSelect, onAddressEdit, lVar3, lVar2, onMissingProductsDismiss, z14, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(DeliveryPromiseUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.l lVar, DeliveryPromiseUiModel deliveryPromiseUiModel) {
        lVar.invoke(deliveryPromiseUiModel);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(CheckoutUiState checkoutUiState, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        DeliveryPromiseUiModel deliveryPromise;
        DeliveryPromiseUiModel deliveryPromise2;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1624977569, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutFirstPartyItem.<anonymous> (CheckoutFirstPartyItem.kt:298)");
            }
            DeliveryPromiseProducts deliveryPromiseProducts = checkoutUiState.getDeliveryPromiseProducts();
            String strC = null;
            List<KVOnlineOrderEntryUiModel> listA = deliveryPromiseProducts != null ? deliveryPromiseProducts.a() : null;
            if (listA == null) {
                listA = kotlin.collections.u.n();
            }
            List<KVOnlineOrderEntryUiModel> list = listA;
            DeliveryPromiseProducts deliveryPromiseProducts2 = checkoutUiState.getDeliveryPromiseProducts();
            List<KVOnlineOrderEntryUiModel> listC = deliveryPromiseProducts2 != null ? deliveryPromiseProducts2.c() : null;
            if (listC == null) {
                listC = kotlin.collections.u.n();
            }
            List<KVOnlineOrderEntryUiModel> list2 = listC;
            DeliveryPromiseProducts deliveryPromiseProducts3 = checkoutUiState.getDeliveryPromiseProducts();
            String strD = (deliveryPromiseProducts3 == null || (deliveryPromise2 = deliveryPromiseProducts3.getDeliveryPromise()) == null) ? null : deliveryPromise2.d();
            DeliveryPromiseProducts deliveryPromiseProducts4 = checkoutUiState.getDeliveryPromiseProducts();
            if (deliveryPromiseProducts4 != null && (deliveryPromise = deliveryPromiseProducts4.getDeliveryPromise()) != null) {
                strC = deliveryPromise.c();
            }
            nd0.f0.t(modifier, strD, strC, list, list2, interfaceC3901q, i11 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(o4.m mVar, CheckoutUiState checkoutUiState, z30.l lVar, z30.a aVar, z30.l lVar2, z30.l lVar3, z30.a aVar2, z30.l lVar4, z30.l lVar5, z30.a aVar3, boolean z11, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, checkoutUiState, lVar, aVar, lVar2, lVar3, aVar2, lVar4, lVar5, aVar3, z11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    private static final void w(o4.m mVar, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-849363242);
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
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-849363242, i13, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutMaxLyingPackagesComposable (CheckoutFirstPartyItem.kt:317)");
            }
            float f11 = 8;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarN = t2.e3.n(n2.j.c(mVar3, ce0.a.Z(), b3.g.c(l6.i.j(f11))), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_click_and_collect_max_lying_packages_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_click_and_collect_max_lying_packages_description, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.s(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_click_and_collect_max_lying_packages_action, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.26d), null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16641880, null);
            m.Companion companion2 = o4.m.INSTANCE;
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sb0.m0
                    @Override // z30.a
                    public final Object invoke() {
                        return o0.x(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(strB, ee0.l0.l(companion2, (z30.a) objE), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 0, 0, 131068);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.n0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return o0.y(mVar2, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
