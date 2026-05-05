package da0;

import com.adyen.threeds2.R;
import da0.OrderWarning;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: OrderWarning.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lda0/k;", "", "a", "(Lda0/k;Lz3/q;I)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: OrderWarning.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23737a;

        static {
            int[] iArr = new int[OrderWarning.a.values().length];
            try {
                iArr[OrderWarning.a.MINIMALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderWarning.a.MAXIMALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderWarning.a.STOCK_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderWarning.a.POINTS_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderWarning.a.CANNOT_ADD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23737a = iArr;
        }
    }

    public static final String a(OrderWarning orderWarning, InterfaceC3901q interfaceC3901q, int i11) {
        String strC;
        kotlin.jvm.internal.s.i(orderWarning, "<this>");
        if (C3804c0.m()) {
            C3804c0.q(-2085284208, i11, -1, "nl.kruidvat.customer.app.model.getText (OrderWarning.kt:21)");
        }
        int i12 = a.f23737a[orderWarning.getType().ordinal()];
        if (i12 == 1) {
            interfaceC3901q.Y(1791606947);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.entry_min_quantity_constraint_violated, new Object[]{Integer.valueOf(orderWarning.getQuantity())}, interfaceC3901q, 6);
            interfaceC3901q.R();
        } else if (i12 == 2) {
            interfaceC3901q.Y(1791611267);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.entry_max_quantity_constraint_violated, new Object[]{Integer.valueOf(orderWarning.getQuantity())}, interfaceC3901q, 6);
            interfaceC3901q.R();
        } else if (i12 == 3) {
            interfaceC3901q.Y(1791615674);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.entry_stock_quantity_violated, new Object[]{Integer.valueOf(orderWarning.getQuantity())}, interfaceC3901q, 6);
            interfaceC3901q.R();
        } else if (i12 == 4) {
            interfaceC3901q.Y(1791619819);
            strC = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_loyalty_points_violated, interfaceC3901q, 6);
            interfaceC3901q.R();
        } else {
            if (i12 != 5) {
                interfaceC3901q.Y(1791605237);
                interfaceC3901q.R();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3901q.Y(-294262034);
            interfaceC3901q.R();
            strC = "";
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return strC;
    }
}
