package nl.kruidvat.customer.app.ui.mykruidvat.carousel;

import aa0.p2;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C1424e;
import kotlin.C1890x;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.ui.mykruidvat.carousel.CarouselDetailFragment;
import o4.m;
import wc0.CarouselDetailFragmentArgs;
import wc0.UIState;
import wc0.t;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: CarouselDetailFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/carousel/CarouselDetailFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "b", "Ll30/m;", "A", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lwc0/e;", "c", "Le9/x;", "z", "()Lwc0/e;", "args", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CarouselDetailFragment extends pa0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: compiled from: CarouselDetailFragment.kt */
    @f(c = "nl.kruidvat.customer.app.ui.mykruidvat.carousel.CarouselDetailFragment$onCreateView$1$1$1$1", f = "CarouselDetailFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f54524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CarouselDetailFragment f54525c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t tVar, CarouselDetailFragment carouselDetailFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f54524b = tVar;
            this.f54525c = carouselDetailFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f54524b, this.f54525c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54523a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f54524b.y(this.f54525c.z().getCmsItemId());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54526a;

        public b(Fragment fragment) {
            this.f54526a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54526a;
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54529c;

        public c(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54527a = componentCallbacks;
            this.f54528b = aVar;
            this.f54529c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54527a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54528b, this.f54529c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54530a;

        public d(Fragment fragment) {
            this.f54530a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f54530a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f54530a + " has null arguments");
        }
    }

    public CarouselDetailFragment() {
        super(0, 1, null);
        this.urlManager = n.a(q.SYNCHRONIZED, new c(this, null, null));
        this.args = new C1890x(kotlin.jvm.internal.o0.c(CarouselDetailFragmentArgs.class), new d(this));
    }

    private final nl.kruidvat.customer.app.core.c A() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(final CarouselDetailFragment carouselDetailFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-589942656, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.carousel.CarouselDetailFragment.onCreateView.<anonymous>.<anonymous> (CarouselDetailFragment.kt:33)");
            }
            Object objQ = interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            final Activity activity = objQ instanceof Activity ? (Activity) objQ : null;
            ViewModelStore viewModelStore = new b(carouselDetailFragment).invoke().getViewModelStore();
            CreationExtras defaultViewModelCreationExtras = carouselDetailFragment.getDefaultViewModelCreationExtras();
            s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            t tVar = (t) dk0.b.c(kotlin.jvm.internal.o0.c(t.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(carouselDetailFragment), null, 4, null);
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(tVar.A(), null, null, null, interfaceC3901q, 0, 7);
            String cmsItemId = carouselDetailFragment.z().getCmsItemId();
            boolean zG = interfaceC3901q.G(tVar) | interfaceC3901q.G(carouselDetailFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(tVar, carouselDetailFragment, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(cmsItemId, (p) objE, interfaceC3901q, 0);
            m.Companion companion = o4.m.INSTANCE;
            UIState uIState = (UIState) interfaceC3928t5C.getValue();
            boolean zG2 = interfaceC3901q.G(carouselDetailFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: wc0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return CarouselDetailFragment.C(this.f83937a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            boolean zG3 = interfaceC3901q.G(activity) | interfaceC3901q.G(carouselDetailFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new l() { // from class: wc0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return CarouselDetailFragment.D(activity, carouselDetailFragment, (String) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            wc0.s.n(companion, uIState, aVar, (l) objE3, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(CarouselDetailFragment carouselDetailFragment) {
        androidx.navigation.fragment.a.a(carouselDetailFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(Activity activity, CarouselDetailFragment carouselDetailFragment, String url) {
        s.i(url, "url");
        if (activity != null) {
            nl.kruidvat.customer.app.core.c.u(carouselDetailFragment.A(), activity, url, null, new l() { // from class: wc0.d
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return CarouselDetailFragment.E((p2) obj);
                }
            }, 4, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(p2 page) {
        s.i(page, "page");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final CarouselDetailFragmentArgs z() {
        return (CarouselDetailFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-589942656, true, new p() { // from class: wc0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return CarouselDetailFragment.B(this.f83936a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
