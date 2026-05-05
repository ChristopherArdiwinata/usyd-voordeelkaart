package com.adyen.checkout.ui.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.s0;
import androidx.fragment.app.b1;
import androidx.view.C1406m;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import ef.k;
import f70.o0;
import i70.g;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ol.b0;
import ol.d0;
import ol.e;
import ol.e0;
import ol.i;
import ol.j;
import ol.u;
import ql.y;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: AdyenComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010&\u001a\u00020\u0012\"\f\b\u0000\u0010\"*\u00020 *\u00020!2\u0006\u0010#\u001a\u00028\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/adyen/checkout/ui/core/AdyenComponentView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lol/j;", "viewType", "Lnf/b;", "delegate", "Lof/j;", "componentParams", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "i", "(Lol/j;Lnf/b;Lof/j;Lf70/o0;)V", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "", "isInteractionBlocked", "setInteractionBlocked", "(Z)V", "Lql/y;", "localizedContext", "k", "(Lql/y;Lol/j;Lof/j;Landroid/content/Context;)V", "Lol/e0;", "Lef/k;", "T", "component", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "g", "(Lol/e0;Landroidx/lifecycle/LifecycleOwner;)V", "h", "()V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lll/c;", "a", "Lll/c;", "binding", "b", "Z", "Lol/i;", "c", "Lol/i;", "componentView", "Ljava/lang/ref/WeakReference;", "d", "Ljava/lang/ref/WeakReference;", "attachedComponent", "e", "Lol/j;", "currentViewType", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AdyenComponentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ll.c binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isInteractionBlocked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private i componentView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private WeakReference<k> attachedComponent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private j currentViewType;

    /* JADX INFO: compiled from: AdyenComponentView.kt */
    @f(c = "com.adyen.checkout.ui.core.AdyenComponentView$attach$1", f = "AdyenComponentView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lol/e0;", "Lef/k;", "T", "Lol/j;", "componentViewType", "Ll30/j0;", "<anonymous>", "(Lol/j;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<j, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13846b;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e0 f13848d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f13849e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lcom/adyen/checkout/ui/core/AdyenComponentView;TT;Landroidx/lifecycle/LifecycleOwner;Lkotlin/coroutines/Continuation<-Lcom/adyen/checkout/ui/core/AdyenComponentView$a;>;)V */
        a(e0 e0Var, LifecycleOwner lifecycleOwner, Continuation continuation) {
            super(2, continuation);
            this.f13848d = e0Var;
            this.f13849e = lifecycleOwner;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j jVar, Continuation<? super j0> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = AdyenComponentView.this.new a(this.f13848d, this.f13849e, continuation);
            aVar.f13846b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13845a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            j jVar = (j) this.f13846b;
            if (s.e(AdyenComponentView.this.currentViewType, jVar)) {
                AdyenComponentView adyenComponentView = AdyenComponentView.this;
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = adyenComponentView.getClass().getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "Same component view type emitted, skipping view recreation.", null);
                }
                return j0.f45804a;
            }
            AdyenComponentView.this.currentViewType = jVar;
            AdyenComponentView.this.binding.f48503c.removeAllViews();
            if (jVar == null) {
                AdyenComponentView adyenComponentView2 = AdyenComponentView.this;
                sf.a aVar2 = sf.a.INFO;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = adyenComponentView2.getClass().getName();
                    s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion2.a().a(aVar2, "CO." + name2, "Component view type is null, ignoring.", null);
                }
                return j0.f45804a;
            }
            nf.b delegate = ((k) this.f13848d).getDelegate();
            if (delegate instanceof d0) {
                AdyenComponentView.this.i(jVar, delegate, delegate.e(), C1418y.a(this.f13849e));
                return j0.f45804a;
            }
            AdyenComponentView adyenComponentView3 = AdyenComponentView.this;
            sf.a aVar3 = sf.a.INFO;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar3)) {
                String name3 = adyenComponentView3.getClass().getName();
                s.f(name3);
                String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = r.I0(strC13, "Kt");
                }
                companion3.a().a(aVar3, "CO." + name3, "View attached to non viewable component, ignoring.", null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AdyenComponentView.kt */
    @f(c = "com.adyen.checkout.ui.core.AdyenComponentView$loadView$1", f = "AdyenComponentView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lol/v;", "it", "Ll30/j0;", "<anonymous>", "(Lol/v;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<ol.v, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13851b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ol.v vVar, Continuation<? super j0> continuation) {
            return ((b) create(vVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = AdyenComponentView.this.new b(continuation);
            bVar.f13851b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13850a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            AdyenComponentView.this.setInteractionBlocked(((ol.v) this.f13851b).a());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AdyenComponentView.kt */
    @f(c = "com.adyen.checkout.ui.core.AdyenComponentView$loadView$2", f = "AdyenComponentView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lol/u;", "it", "Ll30/j0;", "<anonymous>", "(Lol/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<u, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13854b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u uVar, Continuation<? super j0> continuation) {
            return ((c) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = AdyenComponentView.this.new c(continuation);
            cVar.f13854b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13853a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            u uVar = (u) this.f13854b;
            if (s.e(uVar, u.b.f58231a)) {
                AdyenComponentView.this.h();
            } else if (s.e(uVar, u.a.f58230a)) {
                rl.m.e(AdyenComponentView.this);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenComponentView(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final LayoutInflater getLayoutInflater() {
        try {
            LayoutInflater layoutInflater = b1.a(this).getLayoutInflater();
            s.f(layoutInflater);
            return layoutInflater;
        } catch (IllegalStateException unused) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            s.f(layoutInflaterFrom);
            return layoutInflaterFrom;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(j viewType, nf.b delegate, of.j componentParams, o0 coroutineScope) {
        g<u> gVarX;
        g gVarP;
        g<ol.v> gVarZ;
        g gVarP2;
        i iVarA = viewType.getViewProvider().a(viewType, getLayoutInflater());
        this.componentView = iVarA;
        Context context = getContext();
        s.h(context, "getContext(...)");
        Context contextB = pf.f.b(context, componentParams.getShopperLocale());
        this.binding.f48503c.addView(iVarA.getView());
        iVarA.q(delegate, coroutineScope, contextB);
        final ol.g gVar = delegate instanceof ol.g ? (ol.g) delegate : null;
        if (gVar == null || !gVar.o()) {
            FrameLayout frameLayoutButtonContainer = this.binding.f48502b;
            s.h(frameLayoutButtonContainer, "frameLayoutButtonContainer");
            frameLayoutButtonContainer.setVisibility(8);
            return;
        }
        b0 b0Var = delegate instanceof b0 ? (b0) delegate : null;
        if (b0Var != null && (gVarZ = b0Var.z()) != null && (gVarP2 = i70.i.P(gVarZ, new b(null))) != null) {
            i70.i.K(gVarP2, coroutineScope);
        }
        if (b0Var != null && (gVarX = b0Var.x()) != null && (gVarP = i70.i.P(gVarX, new c(null))) != null) {
            i70.i.K(gVarP, coroutineScope);
        }
        FrameLayout frameLayoutButtonContainer2 = this.binding.f48502b;
        s.h(frameLayoutButtonContainer2, "frameLayoutButtonContainer");
        frameLayoutButtonContainer2.setVisibility(gVar.T() ? 0 : 8);
        s.g(viewType, "null cannot be cast to non-null type com.adyen.checkout.ui.core.internal.ui.ButtonComponentViewType");
        ol.h hVarC = ((ol.f) viewType).c();
        Context context2 = getContext();
        s.h(context2, "getContext(...)");
        y yVarA = hVarC.a(context2);
        yVarA.a(gVar, coroutineScope);
        k(yVarA, viewType, componentParams, contextB);
        yVarA.setOnClickListener(new View.OnClickListener() { // from class: kl.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdyenComponentView.j(gVar, view);
            }
        });
        this.binding.f48502b.addView(yVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ol.g gVar, View view) {
        gVar.l();
    }

    private final void k(y yVar, j jVar, of.j jVar2, Context context) {
        yVar.setText(jVar instanceof e ? rl.h.b(rl.h.f65999a, jVar2.getAmount(), jVar2.getShopperLocale(), context, ((e) jVar).getButtonTextResId(), 0, 0, 48, null) : jVar instanceof ol.f ? context.getString(((ol.f) jVar).getButtonTextResId()) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInteractionBlocked(boolean isInteractionBlocked) {
        this.isInteractionBlocked = isInteractionBlocked;
        FrameLayout frameLayoutButtonContainer = this.binding.f48502b;
        s.h(frameLayoutButtonContainer, "frameLayoutButtonContainer");
        Iterator<View> it = s0.a(frameLayoutButtonContainer).iterator();
        while (it.hasNext()) {
            it.next().setEnabled(!isInteractionBlocked);
        }
        if (isInteractionBlocked) {
            rl.m.g(this);
            rl.m.e(this);
        }
    }

    public final <T extends e0 & k> void g(T component, LifecycleOwner lifecycleOwner) {
        s.i(component, "component");
        s.i(lifecycleOwner, "lifecycleOwner");
        if (s.e(component, this.attachedComponent.get())) {
            return;
        }
        this.attachedComponent = new WeakReference<>(component);
        i70.i.K(C1406m.b(i70.i.P(component.k(), new a(component, lifecycleOwner, null)), lifecycleOwner.getLifecycle(), null, 2, null), C1418y.a(lifecycleOwner));
        setVisibility(0);
    }

    public final void h() {
        i iVar = this.componentView;
        if (iVar != null) {
            iVar.p();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.isInteractionBlocked) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenComponentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ AdyenComponentView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdyenComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        ll.c cVarB = ll.c.b(LayoutInflater.from(context), this);
        s.h(cVarB, "inflate(...)");
        this.binding = cVarB;
        this.attachedComponent = new WeakReference<>(null);
        setVisibility(isInEditMode() ? 0 : 8);
        setOrientation(1);
    }
}
