package z8;

import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Lg40/d;", "modelClass", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "", "key", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "b", "(Lg40/d;Landroidx/lifecycle/g1;Ljava/lang/String;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;Lz3/q;II)Landroidx/lifecycle/d1;", "a", "(Landroidx/lifecycle/g1;Lg40/d;Ljava/lang/String;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel-compose"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
final /* synthetic */ class e {
    public static final <VM extends d1> VM a(g1 g1Var, g40.d<VM> dVar, String str, ViewModelProvider.Factory factory, CreationExtras creationExtras) {
        ViewModelProvider viewModelProviderA = factory != null ? ViewModelProvider.INSTANCE.a(g1Var.getViewModelStore(), factory, creationExtras) : g1Var instanceof InterfaceC1410q ? ViewModelProvider.INSTANCE.a(g1Var.getViewModelStore(), ((InterfaceC1410q) g1Var).getDefaultViewModelProviderFactory(), creationExtras) : ViewModelProvider.Companion.d(ViewModelProvider.INSTANCE, g1Var, null, null, 6, null);
        return str != null ? (VM) viewModelProviderA.c(str, dVar) : (VM) viewModelProviderA.a(dVar);
    }

    public static final <VM extends d1> VM b(g40.d<VM> dVar, g1 g1Var, String str, ViewModelProvider.Factory factory, CreationExtras creationExtras, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0 && (g1Var = b.f92029a.c(interfaceC3901q, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i12 & 4) != 0) {
            str = null;
        }
        if ((i12 & 8) != 0) {
            factory = null;
        }
        if ((i12 & 16) != 0) {
            creationExtras = g1Var instanceof InterfaceC1410q ? ((InterfaceC1410q) g1Var).getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
        if (C3804c0.m()) {
            C3804c0.q(1673618944, i11, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.kt:105)");
        }
        VM vm2 = (VM) d.a(g1Var, dVar, str, factory, creationExtras);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return vm2;
    }
}
