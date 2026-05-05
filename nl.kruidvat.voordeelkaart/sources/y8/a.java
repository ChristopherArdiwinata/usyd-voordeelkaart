package y8;

import a9.j;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: InitializerViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Ly8/a;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "", "Ly8/d;", "initializers", "<init>", "([Ly8/d;)V", "Landroidx/lifecycle/d1;", "VM", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "b", "(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/d1;", "[Ly8/d;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d<?>[] initializers;

    public a(d<?>... initializers) {
        s.i(initializers, "initializers");
        this.initializers = initializers;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <VM extends d1> VM b(Class<VM> modelClass, CreationExtras extras) {
        s.i(modelClass, "modelClass");
        s.i(extras, "extras");
        j jVar = j.f1223a;
        g40.d<VM> dVarE = y30.a.e(modelClass);
        d<?>[] dVarArr = this.initializers;
        return (VM) jVar.b(dVarE, extras, (d[]) Arrays.copyOf(dVarArr, dVarArr.length));
    }
}
