package ed0;

import android.content.Context;
import android.widget.Toast;
import com.adyen.threeds2.R;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.n6;

/* JADX INFO: compiled from: OrderDetailConsigmentSummaryComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "", "isPickup", "Lsb0/o6;", "deliveryOrderGroup", "Ll30/j0;", "d", "(Lo4/m;ZLsb0/o6;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: compiled from: OrderDetailConsigmentSummaryComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26155b;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.CANCELLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26154a = iArr;
            int[] iArr2 = new int[n6.values().length];
            try {
                iArr2[n6.FP.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[n6.TP.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n6.DIGITAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f26155b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r104, boolean r105, final sb0.DeliveryOrderEntryGroupUiModel r106, kotlin.InterfaceC3901q r107, final int r108, final int r109) {
        /*
            Method dump skipped, instruction units count: 2641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.z.d(o4.m, boolean, sb0.o6, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, boolean z11, DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, z11, deliveryOrderEntryGroupUiModel, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(androidx.compose.ui.platform.a1 a1Var, String str, Context context) {
        a1Var.a(new x5.e(str, null, 2, null));
        Toast.makeText(context, "Trackingnummer gekopieerd", 0).show();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, boolean z11, DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, z11, deliveryOrderEntryGroupUiModel, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
