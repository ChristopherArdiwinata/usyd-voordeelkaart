package sy;

import androidx.annotation.NonNull;
import androidx.fragment.app.u;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import v.g1;

/* JADX INFO: loaded from: classes4.dex */
public class d implements InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f69978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f69979b;

    public d(g1 g1Var, u uVar) {
        this.f69978a = g1Var;
        this.f69979b = uVar;
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f69978a.show(this.f69979b.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
            this.f69979b.getLifecycle().d(this);
        }
    }
}
