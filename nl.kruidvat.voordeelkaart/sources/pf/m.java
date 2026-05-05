package pf;

import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: LifecycleExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/LifecycleOwner;", "Lkotlin/Function0;", "Ll30/j0;", "callback", "a", "(Landroidx/lifecycle/LifecycleOwner;Lz30/a;)V", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: LifecycleExtensions.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"pf/m$a", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ll30/j0;", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC1403j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f61447a;

        a(z30.a<j0> aVar) {
            this.f61447a = aVar;
        }

        @Override // androidx.view.InterfaceC1403j
        public void onResume(LifecycleOwner owner) {
            s.i(owner, "owner");
            this.f61447a.invoke();
        }
    }

    public static final void a(LifecycleOwner lifecycleOwner, z30.a<j0> callback) {
        s.i(lifecycleOwner, "<this>");
        s.i(callback, "callback");
        lifecycleOwner.getLifecycle().a(new a(callback));
    }
}
