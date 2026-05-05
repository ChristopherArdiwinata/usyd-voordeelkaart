package dk0;

import androidx.view.InterfaceC1410q;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CreationExtrasExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "(Landroidx/lifecycle/g1;)Landroidx/lifecycle/viewmodel/CreationExtras;", "koin-core-viewmodel_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final CreationExtras a(g1 viewModelStoreOwner) {
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        return viewModelStoreOwner instanceof InterfaceC1410q ? ((InterfaceC1410q) viewModelStoreOwner).getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
    }
}
