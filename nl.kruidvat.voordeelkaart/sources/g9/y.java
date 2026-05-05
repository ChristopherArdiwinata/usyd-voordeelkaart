package g9;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.AbstractC1837i2;
import kotlin.C1840j1;
import kotlin.C1876s1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavHostController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Le9/i2;", "Le9/j1;", "navigators", "Le9/s1;", "h", "([Le9/i2;Lz3/q;I)Le9/s1;", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)Le9/s1;", "Lk4/v;", "d", "(Landroid/content/Context;)Lk4/v;", "navigation-compose_release"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/navigation/compose/NavHostControllerKt")
final /* synthetic */ class y {
    private static final k4.v<C1876s1, ?> d(final Context context) {
        return k4.y.e(new z30.p() { // from class: g9.w
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return y.e((k4.z) obj, (C1876s1) obj2);
            }
        }, new z30.l() { // from class: g9.x
            @Override // z30.l
            public final Object invoke(Object obj) {
                return y.f(context, (Bundle) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle e(k4.z zVar, C1876s1 c1876s1) {
        return c1876s1.c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1876s1 f(Context context, Bundle bundle) {
        C1876s1 c1876s1G = g(context);
        c1876s1G.b0(bundle);
        return c1876s1G;
    }

    private static final C1876s1 g(Context context) {
        C1876s1 c1876s1 = new C1876s1(context);
        c1876s1.z().b(new d(c1876s1.z()));
        c1876s1.z().b(new e());
        c1876s1.z().b(new n());
        return c1876s1;
    }

    public static final C1876s1 h(AbstractC1837i2<? extends C1840j1>[] abstractC1837i2Arr, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-342848815, i11, -1, "androidx.navigation.compose.rememberNavController (NavHostController.android.kt:33)");
        }
        final Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        Object[] objArrCopyOf = Arrays.copyOf(abstractC1837i2Arr, abstractC1837i2Arr.length);
        k4.v<C1876s1, ?> vVarD = d(context);
        boolean zG = interfaceC3901q.G(context);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: g9.v
                @Override // z30.a
                public final Object invoke() {
                    return y.i(context);
                }
            };
            interfaceC3901q.w(objE);
        }
        C1876s1 c1876s1 = (C1876s1) k4.d.d(objArrCopyOf, vVarD, null, (z30.a) objE, interfaceC3901q, 0, 4);
        for (AbstractC1837i2<? extends C1840j1> abstractC1837i2 : abstractC1837i2Arr) {
            c1876s1.z().b(abstractC1837i2);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c1876s1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1876s1 i(Context context) {
        return g(context);
    }
}
