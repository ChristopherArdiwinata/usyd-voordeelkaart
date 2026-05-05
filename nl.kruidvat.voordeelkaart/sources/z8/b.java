package z8;

import androidx.view.g1;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lz8/b;", "", "<init>", "()V", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Lz3/m3;", "d", "(Landroidx/lifecycle/g1;)Lz3/m3;", "Lz3/l3;", "b", "Lz3/l3;", "LocalViewModelStoreOwner", "c", "(Lz3/q;I)Landroidx/lifecycle/g1;", "current", "lifecycle-viewmodel-compose"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f92029a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC3870l3<g1> LocalViewModelStoreOwner = C3881n0.h(null, new z30.a() { // from class: z8.a
        @Override // z30.a
        public final Object invoke() {
            return b.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f92031c = 0;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 b() {
        return null;
    }

    public final g1 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-584162872, i11, -1, "androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.<get-current> (LocalViewModelStoreOwner.kt:35)");
        }
        g1 g1VarA = (g1) interfaceC3901q.Q(LocalViewModelStoreOwner);
        if (g1VarA == null) {
            interfaceC3901q.Y(1260197608);
            g1VarA = c.a(interfaceC3901q, 0);
        } else {
            interfaceC3901q.Y(1260196492);
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g1VarA;
    }

    public final C3877m3<g1> d(g1 viewModelStoreOwner) {
        return LocalViewModelStoreOwner.d(viewModelStoreOwner);
    }
}
