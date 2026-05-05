package le0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import com.ovolab.criteo.model.CriteoProduct;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kd0.CriteoBeacon;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: CriteoProductsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R8\u0010,\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R8\u0010-\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010\n0\n\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010+¨\u0006."}, d2 = {"Lle0/b;", "", "Landroid/app/Application;", "app", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "<init>", "(Landroid/app/Application;Lcom/ovolab/criteo/ASWCriteo;)V", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "placementDetail", "", "url", "Ll30/j0;", "d", "(Lcom/ovolab/criteo/model/CriteoPlacementDetail;Ljava/lang/String;)V", "e", "(Ljava/lang/String;)V", "g", "(Lcom/ovolab/criteo/model/CriteoPlacementDetail;)V", "j", "Lcom/ovolab/criteo/model/CriteoProduct;", "criteoProduct", "h", "(Lcom/ovolab/criteo/model/CriteoProduct;)V", "Lkd0/h;", "criteoBeacon", "i", "(Lkd0/h;)V", "", "quantity", "f", "(Lkd0/h;I)V", "a", "Landroid/app/Application;", "b", "Lcom/ovolab/criteo/ASWCriteo;", "Lf70/o0;", "c", "Lf70/o0;", "coroutineScope", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "sentViewBeacons", "sentContainerBeacons", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Set<String> sentViewBeacons;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<String> sentContainerBeacons;

    /* JADX INFO: compiled from: CriteoProductsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoProductsUseCase$onViewBeacon$1", f = "CriteoProductsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48099a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CriteoPlacementDetail f48102d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, CriteoPlacementDetail criteoPlacementDetail, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f48101c = str;
            this.f48102d = criteoPlacementDetail;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f48101c, this.f48102d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z11;
            String onViewBeacon;
            q30.b.f();
            if (this.f48099a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (!b.this.sentViewBeacons.add(this.f48101c)) {
                return j0.f45804a;
            }
            b.this.e(this.f48101c);
            List<CriteoProduct> products = this.f48102d.getProducts();
            if (products == null) {
                return j0.f45804a;
            }
            ArrayList arrayList = new ArrayList(u.y(products, 10));
            Iterator<T> it = products.iterator();
            while (it.hasNext()) {
                arrayList.add(u00.d.a(((CriteoProduct) it.next()).getOnViewBeacon()));
            }
            Set set = b.this.sentViewBeacons;
            s.h(set, "access$getSentViewBeacons$p(...)");
            b bVar = b.this;
            synchronized (set) {
                try {
                    Set set2 = bVar.sentViewBeacons;
                    s.h(set2, "access$getSentViewBeacons$p(...)");
                    Set set3 = set2;
                    z11 = false;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        Iterator it2 = set3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (arrayList.contains((String) it2.next())) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!arrayList.isEmpty() && z11 && (onViewBeacon = this.f48102d.getOnViewBeacon()) != null) {
                b bVar2 = b.this;
                if (bVar2.sentContainerBeacons.add(onViewBeacon)) {
                    bVar2.e(onViewBeacon);
                }
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: le0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CriteoProductsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoProductsUseCase$trackBeacon$1", f = "CriteoProductsUseCase.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0702b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48103a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48105c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0702b(String str, Continuation<? super C0702b> continuation) {
            super(2, continuation);
            this.f48105c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0702b(this.f48105c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0702b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f48103a;
            if (i11 == 0) {
                v.b(obj);
                if (b.this.aswCriteo.isInitialized()) {
                    ASWCriteo aSWCriteo = b.this.aswCriteo;
                    String str = this.f48105c;
                    this.f48103a = 1;
                    if (aSWCriteo.logBeacon(str, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public b(Application app2, ASWCriteo aswCriteo) {
        s.i(app2, "app");
        s.i(aswCriteo, "aswCriteo");
        this.app = app2;
        this.aswCriteo = aswCriteo;
        this.coroutineScope = p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.sentViewBeacons = Collections.synchronizedSet(new LinkedHashSet());
        this.sentContainerBeacons = Collections.synchronizedSet(new LinkedHashSet());
    }

    public final void d(CriteoPlacementDetail placementDetail, String url) {
        s.i(placementDetail, "placementDetail");
        s.i(url, "url");
        k.d(this.coroutineScope, null, null, new a(url, placementDetail, null), 3, null);
    }

    public final void e(String url) {
        if (url == null) {
            return;
        }
        k.d(this.coroutineScope, e1.b(), null, new C0702b(url, null), 2, null);
    }

    public final void f(CriteoBeacon criteoBeacon, int quantity) {
        s.i(criteoBeacon, "criteoBeacon");
        String onBasketChangeBeacon = criteoBeacon.getOnBasketChangeBeacon();
        if (onBasketChangeBeacon != null) {
            String str = onBasketChangeBeacon + "&quantity=" + quantity;
            if (str != null) {
                e(str);
            }
        }
    }

    public final void g(CriteoPlacementDetail placementDetail) {
        String onLoadBeacon;
        if (placementDetail == null || (onLoadBeacon = placementDetail.getOnLoadBeacon()) == null) {
            return;
        }
        e(onLoadBeacon);
    }

    public final void h(CriteoProduct criteoProduct) {
        s.i(criteoProduct, "criteoProduct");
        String onLoadBeacon = criteoProduct.getOnLoadBeacon();
        if (onLoadBeacon != null) {
            e(onLoadBeacon);
        }
    }

    public final void i(CriteoBeacon criteoBeacon) {
        s.i(criteoBeacon, "criteoBeacon");
        String onClickBeacon = criteoBeacon.getOnClickBeacon();
        if (onClickBeacon != null) {
            e(onClickBeacon);
        }
    }

    public final void j(CriteoPlacementDetail placementDetail) {
        String onViewBeacon;
        if (placementDetail == null || (onViewBeacon = placementDetail.getOnViewBeacon()) == null) {
            return;
        }
        e(onViewBeacon);
    }
}
