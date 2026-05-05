package kotlin;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.C1851m0;
import kotlin.C1886v1;
import kotlin.InterfaceC1848l1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: renamed from: ca0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavigationExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000e\u001a\u00020\t*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\t*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0005*\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0005*\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0005*\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Le9/m0;", "", "destinationOrAction", "Landroid/os/Bundle;", "args", "Le9/v1$a;", "navOptionsBuilder", "", "isModal", "Ll30/j0;", "a", "(Le9/m0;ILandroid/os/Bundle;Le9/v1$a;Z)V", "Le9/l1;", "directions", "b", "(Le9/m0;Le9/l1;Le9/v1$a;)V", "e", "(Le9/m0;I)V", "h", "(Le9/v1$a;)Le9/v1$a;", "g", "f", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1434o {
    public static final void a(C1851m0 c1851m0, int i11, Bundle bundle, C1886v1.a navOptionsBuilder, boolean z11) {
        s.i(c1851m0, "<this>");
        s.i(navOptionsBuilder, "navOptionsBuilder");
        if (z11) {
            g(navOptionsBuilder);
        } else {
            h(navOptionsBuilder);
        }
        j0 j0Var = j0.f45804a;
        c1851m0.L(i11, bundle, navOptionsBuilder.a());
    }

    public static final void b(C1851m0 c1851m0, InterfaceC1848l1 directions, C1886v1.a navOptionsBuilder) {
        s.i(c1851m0, "<this>");
        s.i(directions, "directions");
        s.i(navOptionsBuilder, "navOptionsBuilder");
        c1851m0.P(directions, h(navOptionsBuilder).a());
    }

    public static /* synthetic */ void c(C1851m0 c1851m0, int i11, Bundle bundle, C1886v1.a aVar, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            bundle = null;
        }
        if ((i12 & 4) != 0) {
            aVar = new C1886v1.a();
        }
        if ((i12 & 8) != 0) {
            z11 = false;
        }
        a(c1851m0, i11, bundle, aVar, z11);
    }

    public static /* synthetic */ void d(C1851m0 c1851m0, InterfaceC1848l1 interfaceC1848l1, C1886v1.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = new C1886v1.a();
        }
        b(c1851m0, interfaceC1848l1, aVar);
    }

    public static final void e(C1851m0 c1851m0, int i11) {
        s.i(c1851m0, "<this>");
        c1851m0.L(i11, null, new C1886v1.a().d(true).a());
    }

    public static final C1886v1.a f(C1886v1.a aVar) {
        s.i(aVar, "<this>");
        return aVar.b(nl.kruidvat.voordeelkaart.R.anim.fade_in).c(nl.kruidvat.voordeelkaart.R.anim.fade_out).e(nl.kruidvat.voordeelkaart.R.anim.fade_in).f(nl.kruidvat.voordeelkaart.R.anim.fade_out);
    }

    public static final C1886v1.a g(C1886v1.a aVar) {
        s.i(aVar, "<this>");
        return aVar.b(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_slide_up).c(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_slide_down).e(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_slide_up).f(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_slide_down);
    }

    public static final C1886v1.a h(C1886v1.a aVar) {
        s.i(aVar, "<this>");
        return aVar.b(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_in_right).c(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_out_left).e(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_in_left).f(nl.kruidvat.voordeelkaart.R.anim.fragment_transition_out_right);
    }
}
