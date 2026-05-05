package a9;

import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ViewModelProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"La9/h;", "", "Landroidx/lifecycle/ViewModelStore;", "store", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "Landroidx/lifecycle/viewmodel/CreationExtras;", "defaultExtras", "<init>", "(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)V", "Landroidx/lifecycle/d1;", "T", "Lg40/d;", "modelClass", "", "key", "d", "(Lg40/d;Ljava/lang/String;)Landroidx/lifecycle/d1;", "a", "Landroidx/lifecycle/ViewModelStore;", "b", "Landroidx/lifecycle/ViewModelProvider$Factory;", "c", "Landroidx/lifecycle/viewmodel/CreationExtras;", "La9/f;", "La9/f;", "lock", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewModelStore store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewModelProvider.Factory factory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CreationExtras defaultExtras;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f lock;

    public h(ViewModelStore store, ViewModelProvider.Factory factory, CreationExtras defaultExtras) {
        s.i(store, "store");
        s.i(factory, "factory");
        s.i(defaultExtras, "defaultExtras");
        this.store = store;
        this.factory = factory;
        this.defaultExtras = defaultExtras;
        this.lock = new f();
    }

    public static /* synthetic */ d1 e(h hVar, g40.d dVar, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = j.f1223a.e(dVar);
        }
        return hVar.d(dVar, str);
    }

    public final <T extends d1> T d(g40.d<T> modelClass, String key) {
        T t11;
        s.i(modelClass, "modelClass");
        s.i(key, "key");
        synchronized (this.lock) {
            try {
                t11 = (T) this.store.b(key);
                if (modelClass.s(t11)) {
                    if (this.factory instanceof ViewModelProvider.d) {
                        ViewModelProvider.d dVar = (ViewModelProvider.d) this.factory;
                        s.f(t11);
                        dVar.d(t11);
                    }
                    s.g(t11, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    androidx.view.viewmodel.a aVar = new androidx.view.viewmodel.a(this.defaultExtras);
                    aVar.c(ViewModelProvider.f7586c, key);
                    t11 = (T) i.a(this.factory, modelClass, aVar);
                    this.store.d(key, t11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }
}
