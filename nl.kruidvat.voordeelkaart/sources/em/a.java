package em;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import ba.h;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import df.i;
import ef.e;
import ef.n;
import ef.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.a;
import of.DropInOverrideParams;
import of.GenericComponentParams;
import pf.q;
import z30.l;

/* JADX INFO: compiled from: WeChatPayActionComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 12\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001'B+\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R \u00100\u001a\b\u0012\u0004\u0012\u00020\u00190,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, d2 = {"Lem/a;", "Lmf/a;", "Ldm/a;", "", "Lfm/c;", "Lff/b;", "analyticsManager", "Lof/k;", "dropInOverrideParams", "Lxf/c;", "localeProvider", "<init>", "(Lff/b;Lof/k;Lxf/c;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroid/app/Application;", "application", "Ldf/i;", "checkoutConfiguration", "Ldf/a;", "callback", "", "key", "g", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Landroid/app/Application;Ldf/i;Ldf/a;Ljava/lang/String;)Ldm/a;", "Landroidx/lifecycle/s0;", "savedStateHandle", "h", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;)Lfm/c;", "Lcom/adyen/checkout/components/core/action/Action;", "action", "", "c", "(Lcom/adyen/checkout/components/core/action/Action;)Z", "d", "a", "Lff/b;", "b", "Lof/k;", "Lxf/c;", "", "Ljava/util/List;", "i", "()Ljava/util/List;", "supportedActionTypes", "e", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.a<dm.a, Object, fm.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f26629f = u.e("wechatpaySDK");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> supportedActionTypes;

    /* JADX INFO: compiled from: WeChatPayActionComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lef/b;", "it", "Ll30/j0;", "a", "(Lef/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements l<ef.b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ dm.a f26634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.a f26635c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(dm.a aVar, df.a aVar2) {
            super(1);
            this.f26634b = aVar;
            this.f26635c = aVar2;
        }

        public final void a(ef.b it) {
            s.i(it, "it");
            this.f26634b.t().a(it, this.f26635c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ef.b bVar) {
            a(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WeChatPayActionComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Ldm/a;", "a", "(Landroidx/lifecycle/s0;)Ldm/a;"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements l<s0, dm.a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f26637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f26638d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, Application application) {
            super(1);
            this.f26637c = iVar;
            this.f26638d = application;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final dm.a invoke(s0 savedStateHandle) {
            s.i(savedStateHandle, "savedStateHandle");
            return new dm.a(a.this.e(this.f26637c, savedStateHandle, this.f26638d), new n());
        }
    }

    public a(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c localeProvider) {
        s.i(localeProvider, "localeProvider");
        this.analyticsManager = bVar;
        this.dropInOverrideParams = dropInOverrideParams;
        this.localeProvider = localeProvider;
        this.supportedActionTypes = u.e(SdkAction.ACTION_TYPE);
    }

    @Override // mf.a
    public boolean c(Action action) {
        s.i(action, "action");
        return u.h0(i(), action.getType()) && u.h0(f26629f, action.getPaymentMethodType());
    }

    @Override // mf.a
    public boolean d(Action action) {
        s.i(action, "action");
        return true;
    }

    @Override // mf.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public dm.a b(Fragment fragment, i iVar, df.a aVar, String str) {
        return (dm.a) a.C0744a.a(this, fragment, iVar, aVar, str);
    }

    @Override // mf.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public dm.a a(h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, Application application, i checkoutConfiguration, df.a callback, String key) {
        s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(application, "application");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(callback, "callback");
        dm.a aVar = (dm.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, application))), key, dm.a.class);
        aVar.v(lifecycleOwner, new b(aVar, callback));
        return aVar;
    }

    @Override // mf.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public fm.c e(i checkoutConfiguration, s0 savedStateHandle, Application application) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(application, "application");
        GenericComponentParams genericComponentParamsA = new of.n(new of.h()).a(checkoutConfiguration, this.localeProvider.a(application), this.dropInOverrideParams, null);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(application, null, true);
        s.h(iwxapiCreateWXAPI, "createWXAPI(...)");
        return new fm.a(new e(null, 1, null), savedStateHandle, genericComponentParamsA, iwxapiCreateWXAPI, new gm.a(), new t(savedStateHandle), this.analyticsManager);
    }

    public List<String> i() {
        return this.supportedActionTypes;
    }

    public /* synthetic */ a(ff.b bVar, DropInOverrideParams dropInOverrideParams, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bVar, (i11 & 2) != 0 ? null : dropInOverrideParams, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
