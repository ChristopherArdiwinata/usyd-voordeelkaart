package ty;

import androidx.annotation.NonNull;
import androidx.appcompat.app.o;
import androidx.fragment.app.u;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public class a implements InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f74229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f74230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74231c;

    public a(o oVar, u uVar, String str) {
        this.f74229a = oVar;
        this.f74230b = uVar;
        this.f74231c = str;
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f74229a.show(this.f74230b.getSupportFragmentManager(), this.f74231c);
            this.f74230b.getLifecycle().d(this);
        }
    }
}
