package id;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import ba.h;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.Threeds2Action;
import com.adyen.checkout.components.core.action.Threeds2ChallengeAction;
import com.adyen.checkout.components.core.action.Threeds2FingerprintAction;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import df.i;
import ef.e;
import ef.n;
import ef.t;
import java.util.List;
import kd.Adyen3DS2ComponentParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.a;
import of.DropInOverrideParams;
import pf.q;
import tf.d;
import xf.c;
import z30.l;

/* JADX INFO: compiled from: Adyen3DS2ComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lid/a;", "Lmf/a;", "Led/a;", "Led/b;", "Ljd/b;", "Lff/b;", "analyticsManager", "Lof/k;", "dropInOverrideParams", "Lxf/c;", "localeProvider", "<init>", "(Lff/b;Lof/k;Lxf/c;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroid/app/Application;", "application", "Ldf/i;", "checkoutConfiguration", "Ldf/a;", "callback", "", "key", "g", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Landroid/app/Application;Ldf/i;Ldf/a;Ljava/lang/String;)Led/a;", "Landroidx/lifecycle/s0;", "savedStateHandle", "h", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;)Ljd/b;", "Lcom/adyen/checkout/components/core/action/Action;", "action", "", "c", "(Lcom/adyen/checkout/components/core/action/Action;)Z", "d", "a", "Lff/b;", "b", "Lof/k;", "Lxf/c;", "", "i", "()Ljava/util/List;", "supportedActionTypes", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.a<ed.a, ed.b, jd.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c localeProvider;

    /* JADX INFO: renamed from: id.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Adyen3DS2ComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lef/b;", "it", "Ll30/j0;", "a", "(Lef/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0530a extends u implements l<ef.b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ed.a f37339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.a f37340c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0530a(ed.a aVar, df.a aVar2) {
            super(1);
            this.f37339b = aVar;
            this.f37340c = aVar2;
        }

        public final void a(ef.b it) {
            s.i(it, "it");
            this.f37339b.t().a(it, this.f37340c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ef.b bVar) {
            a(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Adyen3DS2ComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Led/a;", "a", "(Landroidx/lifecycle/s0;)Led/a;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<s0, ed.a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f37342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f37343d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar, Application application) {
            super(1);
            this.f37342c = iVar;
            this.f37343d = application;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ed.a invoke(s0 savedStateHandle) {
            s.i(savedStateHandle, "savedStateHandle");
            return new ed.a(a.this.e(this.f37342c, savedStateHandle, this.f37343d), new n());
        }
    }

    public a(ff.b bVar, DropInOverrideParams dropInOverrideParams, c localeProvider) {
        s.i(localeProvider, "localeProvider");
        this.analyticsManager = bVar;
        this.dropInOverrideParams = dropInOverrideParams;
        this.localeProvider = localeProvider;
    }

    @Override // mf.a
    public boolean c(Action action) {
        s.i(action, "action");
        return kotlin.collections.u.h0(i(), action.getType());
    }

    @Override // mf.a
    public boolean d(Action action) {
        s.i(action, "action");
        return true;
    }

    @Override // mf.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ed.a b(Fragment fragment, i iVar, df.a aVar, String str) {
        return (ed.a) a.C0744a.a(this, fragment, iVar, aVar, str);
    }

    @Override // mf.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ed.a a(h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, Application application, i checkoutConfiguration, df.a callback, String key) {
        s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(application, "application");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(callback, "callback");
        ed.a aVar = (ed.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new b(checkoutConfiguration, application))), key, ed.a.class);
        aVar.v(lifecycleOwner, new C0530a(aVar, callback));
        return aVar;
    }

    @Override // mf.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public jd.b e(i checkoutConfiguration, s0 savedStateHandle, Application application) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(application, "application");
        Adyen3DS2ComponentParams adyen3DS2ComponentParamsA = new kd.b(new of.h()).a(checkoutConfiguration, this.localeProvider.a(application), this.dropInOverrideParams, null);
        gd.a aVar = new gd.a(new gd.b(d.f73714a.b(adyen3DS2ComponentParamsA.getEnvironment()), null, 2, null));
        t tVar = new t(savedStateHandle);
        hd.a aVar2 = new hd.a();
        ml.a aVar3 = new ml.a();
        e eVar = new e(null, 1, null);
        ThreeDS2Service INSTANCE = ThreeDS2Service.INSTANCE;
        s.h(INSTANCE, "INSTANCE");
        return new jd.d(eVar, savedStateHandle, adyen3DS2ComponentParamsA, aVar, tVar, aVar2, aVar3, INSTANCE, sf.e.f69090a.a(), application, this.analyticsManager);
    }

    public List<String> i() {
        return kotlin.collections.u.q(Threeds2FingerprintAction.ACTION_TYPE, Threeds2ChallengeAction.ACTION_TYPE, Threeds2Action.ACTION_TYPE);
    }

    public /* synthetic */ a(ff.b bVar, DropInOverrideParams dropInOverrideParams, c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bVar, (i11 & 2) != 0 ? null : dropInOverrideParams, (i11 & 4) != 0 ? new c() : cVar);
    }
}
