package fd0;

import com.adyen.threeds2.R;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.h5;
import sb0.n6;
import x5.TextStyle;

/* JADX INFO: compiled from: SummaryAddressComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aw\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lo4/m;", "modifier", "Lsb0/o6;", "deliveryOrderGroup", "Lfd0/s2;", "uiState", "", "showTopBanner", "", "alternativeAddress", "Lx5/e;", "digitalText", "Lx5/b4;", "titleStyle", "subtitleStyle", "Lkotlin/Function1;", "Ll30/j0;", "onSellerInfo", "d", "(Lo4/m;Lsb0/o6;Lfd0/s2;ZLjava/lang/String;Lx5/e;Lx5/b4;Lx5/b4;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z2 {

    /* JADX INFO: compiled from: SummaryAddressComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30248b;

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
            try {
                iArr[h5.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30247a = iArr;
            int[] iArr2 = new int[n6.values().length];
            try {
                iArr2[n6.FP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[n6.TP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[n6.DIGITAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f30248b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0abc  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r83, final sb0.DeliveryOrderEntryGroupUiModel r84, final fd0.PaymentUiState r85, boolean r86, java.lang.String r87, x5.e r88, x5.TextStyle r89, x5.TextStyle r90, z30.l<? super java.lang.String, l30.j0> r91, kotlin.InterfaceC3901q r92, final int r93, final int r94) {
        /*
            Method dump skipped, instruction units count: 2795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.z2.d(o4.m, sb0.o6, fd0.s2, boolean, java.lang.String, x5.e, x5.b4, x5.b4, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, z30.l lVar) {
        String shopId = deliveryOrderEntryGroupUiModel.getDeliveryOrderEntryGroup().getShopId();
        if (shopId != null) {
            lVar.invoke(shopId);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, PaymentUiState paymentUiState, boolean z11, String str, x5.e eVar, TextStyle textStyle, TextStyle textStyle2, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, deliveryOrderEntryGroupUiModel, paymentUiState, z11, str, eVar, textStyle, textStyle2, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
