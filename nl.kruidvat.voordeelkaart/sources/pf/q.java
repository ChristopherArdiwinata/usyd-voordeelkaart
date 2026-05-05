package pf;

import android.os.Bundle;
import androidx.view.AbstractC1385a;
import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.s0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ViewModelExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a6\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u0000*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0087\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/lifecycle/d1;", "ViewModelT", "Lba/h;", "owner", "Landroid/os/Bundle;", "defaultArgs", "Lkotlin/Function1;", "Landroidx/lifecycle/s0;", "factoryProducer", "Landroidx/lifecycle/a;", "b", "(Lba/h;Landroid/os/Bundle;Lz30/l;)Landroidx/lifecycle/a;", "T", "Landroidx/lifecycle/ViewModelProvider;", "", "key", "Ljava/lang/Class;", "modelClass", "a", "(Landroidx/lifecycle/ViewModelProvider;Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/d1;", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: ViewModelExt.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"pf/q$a", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/d1;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/s0;", "handle", "f", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/s0;)Landroidx/lifecycle/d1;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends AbstractC1385a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<s0, ViewModelT> f61454e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(ba.h hVar, Bundle bundle, z30.l<? super s0, ? extends ViewModelT> lVar) {
            super(hVar, bundle);
            this.f61454e = lVar;
        }

        @Override // androidx.view.AbstractC1385a
        protected <T extends d1> T f(String key, Class<T> modelClass, s0 handle) {
            s.i(key, "key");
            s.i(modelClass, "modelClass");
            s.i(handle, "handle");
            Object objInvoke = this.f61454e.invoke(handle);
            s.g(objInvoke, "null cannot be cast to non-null type T of com.adyen.checkout.components.core.internal.util.ViewModelExtKt.viewModelFactory.<no name provided>.create");
            return (T) objInvoke;
        }
    }

    public static final <T extends d1> T a(ViewModelProvider viewModelProvider, String str, Class<T> modelClass) {
        s.i(viewModelProvider, "<this>");
        s.i(modelClass, "modelClass");
        return str == null ? (T) viewModelProvider.b(modelClass) : (T) viewModelProvider.d(str, modelClass);
    }

    public static final <ViewModelT extends d1> AbstractC1385a b(ba.h owner, Bundle bundle, z30.l<? super s0, ? extends ViewModelT> factoryProducer) {
        s.i(owner, "owner");
        s.i(factoryProducer, "factoryProducer");
        return new a(owner, bundle, factoryProducer);
    }
}
