package cd;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import ba.h;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import dd.c;
import df.i;
import ef.e;
import ef.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.a;
import of.DropInOverrideParams;
import pf.q;
import z30.l;

/* JADX INFO: compiled from: GenericActionComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010'R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010-¨\u0006."}, d2 = {"Lcd/b;", "Lmf/a;", "Lad/a;", "Lad/b;", "Ldd/c;", "Lff/b;", "analyticsManager", "Lof/k;", "dropInOverrideParams", "Lxf/c;", "localeProvider", "<init>", "(Lff/b;Lof/k;Lxf/c;)V", "Lcom/adyen/checkout/components/core/action/Action;", "action", "i", "(Lcom/adyen/checkout/components/core/action/Action;)Lmf/a;", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroid/app/Application;", "application", "Ldf/i;", "checkoutConfiguration", "Ldf/a;", "callback", "", "key", "g", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Landroid/app/Application;Ldf/i;Ldf/a;Ljava/lang/String;)Lad/a;", "Landroidx/lifecycle/s0;", "savedStateHandle", "h", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;)Ldd/c;", "", "c", "(Lcom/adyen/checkout/components/core/action/Action;)Z", "d", "a", "Lff/b;", "b", "Lof/k;", "Lxf/c;", "action-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements mf.a<ad.a, ad.b, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: compiled from: GenericActionComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lef/b;", "it", "Ll30/j0;", "a", "(Lef/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<ef.b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ad.a f12821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.a f12822c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ad.a aVar, df.a aVar2) {
            super(1);
            this.f12821b = aVar;
            this.f12822c = aVar2;
        }

        public final void a(ef.b it) {
            s.i(it, "it");
            this.f12821b.t().a(it, this.f12822c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ef.b bVar) {
            a(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: cd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GenericActionComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lad/a;", "a", "(Landroidx/lifecycle/s0;)Lad/a;"}, k = 3, mv = {1, 9, 0})
    static final class C0201b extends u implements l<s0, ad.a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f12824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f12825d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0201b(i iVar, Application application) {
            super(1);
            this.f12824c = iVar;
            this.f12825d = application;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ad.a invoke(s0 savedStateHandle) {
            s.i(savedStateHandle, "savedStateHandle");
            return new ad.a(b.this.e(this.f12824c, savedStateHandle, this.f12825d), new n());
        }
    }

    public b(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c localeProvider) {
        s.i(localeProvider, "localeProvider");
        this.analyticsManager = bVar;
        this.dropInOverrideParams = dropInOverrideParams;
        this.localeProvider = localeProvider;
    }

    private final mf.a<?, ?, ?> i(Action action) {
        mf.a<?, ?, ?> aVarA = cd.a.a(action);
        if (aVarA != null) {
            return aVarA;
        }
        throw new IllegalArgumentException("No provider available for this action");
    }

    @Override // mf.a
    public boolean c(Action action) {
        s.i(action, "action");
        return i(action).c(action);
    }

    @Override // mf.a
    public boolean d(Action action) {
        s.i(action, "action");
        return i(action).d(action);
    }

    @Override // mf.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ad.a b(Fragment fragment, i iVar, df.a aVar, String str) {
        return (ad.a) a.C0744a.a(this, fragment, iVar, aVar, str);
    }

    @Override // mf.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ad.a a(h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, Application application, i checkoutConfiguration, df.a callback, String key) {
        s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(application, "application");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(callback, "callback");
        ad.a aVar = (ad.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new C0201b(checkoutConfiguration, application))), key, ad.a.class);
        aVar.y(lifecycleOwner, new a(aVar, callback));
        return aVar;
    }

    @Override // mf.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public c e(i checkoutConfiguration, s0 savedStateHandle, Application application) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(application, "application");
        return new dd.b(new e(null, 1, null), savedStateHandle, checkoutConfiguration, new of.n(new of.h()).a(checkoutConfiguration, this.localeProvider.a(application), this.dropInOverrideParams, null), new dd.a(this.analyticsManager, this.dropInOverrideParams, null, 4, null), application);
    }

    public /* synthetic */ b(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bVar, (i11 & 2) != 0 ? null : dropInOverrideParams, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
