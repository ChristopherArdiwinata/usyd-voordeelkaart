package sy;

import androidx.annotation.NonNull;
import androidx.fragment.app.u;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;

/* JADX INFO: loaded from: classes4.dex */
public class c implements InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v.c f69976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f69977b;

    public c(v.c cVar, u uVar) {
        this.f69976a = cVar;
        this.f69977b = uVar;
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f69976a.show(this.f69977b.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
            this.f69977b.getLifecycle().d(this);
        }
    }
}
