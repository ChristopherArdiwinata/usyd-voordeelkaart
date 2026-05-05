package bm;

import android.content.Context;
import android.view.View;
import cm.VoucherOutputData;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import i70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import nf.a;
import nf.f;
import nf.i;
import ol.d0;

/* JADX INFO: compiled from: VoucherDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00052\u00020\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lbm/c;", "Lnf/a;", "Lnf/i;", "Lcm/b;", "Lol/d0;", "Lnf/f;", "Lvf/d;", "Landroid/content/Context;", "context", "Ll30/j0;", "N", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "R", "(Landroid/content/Context;Landroid/view/View;)V", "Li70/g;", "Lcm/f;", "m", "()Li70/g;", "eventFlow", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends nf.a, i<VoucherOutputData>, d0, f, vf.d {

    /* JADX INFO: compiled from: VoucherDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static void a(c cVar, CheckoutException e11) {
            s.i(e11, "e");
            a.C0813a.a(cVar, e11);
        }
    }

    void N(Context context);

    void R(Context context, View view);

    g<cm.f> m();
}
