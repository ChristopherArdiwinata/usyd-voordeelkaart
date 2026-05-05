package a9;

import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ViewModelProviderImpl.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "Lg40/d;", "modelClass", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "a", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lg40/d;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final <VM extends d1> VM a(ViewModelProvider.Factory factory, g40.d<VM> modelClass, CreationExtras extras) {
        s.i(factory, "factory");
        s.i(modelClass, "modelClass");
        s.i(extras, "extras");
        try {
            try {
                return (VM) factory.a(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return (VM) factory.c(y30.a.b(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) factory.b(y30.a.b(modelClass), extras);
        }
    }
}
