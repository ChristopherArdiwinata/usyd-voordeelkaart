package nf;

import android.app.Activity;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: ActionDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnf/a;", "Lnf/b;", "Lcom/adyen/checkout/components/core/action/Action;", "action", "Landroid/app/Activity;", "activity", "Ll30/j0;", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", "Z", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lf70/o0;", "coroutineScope", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Li70/g;", "w", "()Li70/g;", "exceptionFlow", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a extends b {

    /* JADX INFO: renamed from: nf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0813a {
        public static void a(a aVar, CheckoutException e11) {
            s.i(e11, "e");
        }
    }

    void K(Action action, Activity activity);

    void Z(CheckoutException e11);

    void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.b, j0> callback);

    i70.g<CheckoutException> w();
}
