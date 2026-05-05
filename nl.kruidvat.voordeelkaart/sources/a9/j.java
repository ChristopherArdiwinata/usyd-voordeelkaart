package a9;

import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import z30.l;

/* JADX INFO: compiled from: ViewModelProviders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010\u001d\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u001b\u001a\u00020\u00182\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u001c\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"La9/j;", "", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Lg40/d;", "modelClass", "", "e", "(Lg40/d;)Ljava/lang/String;", "VM", "f", "()Landroidx/lifecycle/d1;", "", "Ly8/d;", "initializers", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "(Ljava/util/Collection;)Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/g1;", "owner", "d", "(Landroidx/lifecycle/g1;)Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "c", "(Landroidx/lifecycle/g1;)Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "", "b", "(Lg40/d;Landroidx/lifecycle/viewmodel/CreationExtras;[Ly8/d;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f1223a = new j();

    private j() {
    }

    public final ViewModelProvider.Factory a(Collection<? extends y8.d<?>> initializers) {
        s.i(initializers, "initializers");
        y8.d[] dVarArr = (y8.d[]) initializers.toArray(new y8.d[0]);
        return new y8.a((y8.d[]) Arrays.copyOf(dVarArr, dVarArr.length));
    }

    public final <VM extends d1> VM b(g40.d<VM> modelClass, CreationExtras extras, y8.d<?>... initializers) {
        VM vm2;
        y8.d<?> dVar;
        l<CreationExtras, T> lVarB;
        s.i(modelClass, "modelClass");
        s.i(extras, "extras");
        s.i(initializers, "initializers");
        int length = initializers.length;
        int i11 = 0;
        while (true) {
            vm2 = null;
            if (i11 >= length) {
                dVar = null;
                break;
            }
            dVar = initializers[i11];
            if (s.e(dVar.a(), modelClass)) {
                break;
            }
            i11++;
        }
        if (dVar != null && (lVarB = dVar.b()) != 0) {
            vm2 = (VM) lVarB.invoke(extras);
        }
        if (vm2 != null) {
            return vm2;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + a.a(modelClass)).toString());
    }

    public final CreationExtras c(g1 owner) {
        s.i(owner, "owner");
        return owner instanceof InterfaceC1410q ? ((InterfaceC1410q) owner).getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
    }

    public final ViewModelProvider.Factory d(g1 owner) {
        s.i(owner, "owner");
        return owner instanceof InterfaceC1410q ? ((InterfaceC1410q) owner).getDefaultViewModelProviderFactory() : d.f1213b;
    }

    public final <T extends d1> String e(g40.d<T> modelClass) {
        s.i(modelClass, "modelClass");
        String strA = a.a(modelClass);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strA;
    }

    public final <VM extends d1> VM f() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
