package te0;

import android.widget.TextView;
import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import x60.r;

/* JADX INFO: compiled from: PriceUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\u0003*\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lme0/o;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "item", "Ll30/j0;", "b", "(Lme0/o;Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "", "Landroid/widget/TextView;", "integerPriceTextView", "decimalPricaTextView", "a", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final void a(String str, TextView textView, TextView textView2) {
        String strP;
        String strP2;
        List listP0 = (str == null || (strP = r.P(str, "€", "", false, 4, null)) == null || (strP2 = r.P(strP, " ", "", false, 4, null)) == null) ? null : r.P0(strP2, new String[]{","}, false, 0, 6, null);
        if (listP0 == null || listP0.size() != 2) {
            textView.setText("");
            textView2.setText("");
            return;
        }
        t0 t0Var = t0.f45130a;
        String str2 = String.format("%s.", Arrays.copyOf(new Object[]{listP0.get(0)}, 1));
        s.h(str2, "format(...)");
        textView.setText(str2);
        textView2.setText((CharSequence) listP0.get(1));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(me0.o r14, com.ovolab.asw.consumer2.network.model.product.Product r15) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: te0.j.b(me0.o, com.ovolab.asw.consumer2.network.model.product.Product):void");
    }
}
