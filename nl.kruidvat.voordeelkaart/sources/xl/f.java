package xl;

import android.view.View;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.p;
import sf.b;
import wl.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: UPIIntentPaymentAppViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lxl/f;", "Lxl/d;", "Ltl/a;", "binding", "", "paymentMethod", "<init>", "(Ltl/a;Ljava/lang/String;)V", "Lwl/b$b;", "paymentApp", "", "isChecked", "Ll30/j0;", "R", "(Ljava/lang/String;Lwl/b$b;Z)V", "Lwl/b;", "item", "Lkotlin/Function1;", "onClickListener", "O", "(Lwl/b;Lz30/l;)V", "u", "Ltl/a;", "v", "Ljava/lang/String;", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends d {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final tl.a binding;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String paymentMethod;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(tl.a binding, String paymentMethod) {
        super(binding);
        s.i(binding, "binding");
        s.i(paymentMethod, "paymentMethod");
        this.binding = binding;
        this.paymentMethod = paymentMethod;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(l onClickListener, wl.b item, View view) {
        s.i(onClickListener, "$onClickListener");
        s.i(item, "$item");
        onClickListener.invoke(item);
    }

    private final void R(String paymentMethod, b.PaymentApp paymentApp, boolean isChecked) {
        tl.a aVar = this.binding;
        aVar.f73875f.setChecked(isChecked);
        aVar.f73876g.setText(paymentApp.getName());
        RoundCornerImageView imageViewUpiLogo = aVar.f73873d;
        s.h(imageViewUpiLogo, "imageViewUpiLogo");
        p.i(imageViewUpiLogo, paymentApp.getEnvironment(), paymentMethod, paymentApp.getId(), null, null, 0, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
    }

    @Override // xl.d
    public void O(final wl.b item, final l<? super wl.b, j0> onClickListener) {
        s.i(item, "item");
        s.i(onClickListener, "onClickListener");
        b.PaymentApp paymentApp = item instanceof b.PaymentApp ? (b.PaymentApp) item : null;
        if (paymentApp != null) {
            this.f8100a.setOnClickListener(new View.OnClickListener() { // from class: xl.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.Q(onClickListener, item, view);
                }
            });
            R(this.paymentMethod, paymentApp, item.getIsSelected());
            return;
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Item type is not recognized, thus the item can not be bound", null);
        }
    }
}
