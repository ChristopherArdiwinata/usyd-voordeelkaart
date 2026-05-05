package com.adyen.checkout.dropin.internal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.dropin.internal.ui.c;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.adyen.threeds2.R;
import df.LookupAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import ne.BinLookupData;
import sf.b;

/* JADX INFO: compiled from: CardComponentDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004R\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/e;", "Lcom/adyen/checkout/dropin/internal/ui/c;", "Ldf/e;", "<init>", "()V", "Ll30/j0;", "V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "query", "i", "(Ljava/lang/String;)V", "Ldf/n;", "lookupAddress", "", "d", "(Ldf/n;)Z", "B", "()Z", "onDestroyView", "Lfg/d;", "Lfg/d;", "_binding", "Lne/c;", "j", "Ll30/m;", "U", "()Lne/c;", "cardComponent", "T", "()Lfg/d;", "binding", "k", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends com.adyen.checkout.dropin.internal.ui.c implements df.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private fg.d _binding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m cardComponent = l30.n.b(new b());

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/e$a;", "Lcom/adyen/checkout/dropin/internal/ui/c$a;", "Lcom/adyen/checkout/dropin/internal/ui/e;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends c.a<e> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(e.class);
        }
    }

    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lne/c;", "a", "()Lne/c;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<ne.c> {
        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ne.c invoke() {
            ef.r rVarE = e.this.E();
            kotlin.jvm.internal.s.g(rVarE, "null cannot be cast to non-null type com.adyen.checkout.card.CardComponent");
            return (ne.c) rVarE;
        }
    }

    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<String, j0> {
        c(Object obj) {
            super(1, obj, f.a.class, "onBinValue", "onBinValue(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((f.a) this.receiver).o(p02);
        }
    }

    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<List<? extends BinLookupData>, j0> {
        d(Object obj) {
            super(1, obj, f.a.class, "onBinLookup", "onBinLookup(Ljava/util/List;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(List<? extends BinLookupData> list) {
            m(list);
            return j0.f45804a;
        }

        public final void m(List<BinLookupData> p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((f.a) this.receiver).y(p02);
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.CardComponentDialogFragment$onViewCreated$4", f = "CardComponentDialogFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Ldf/n;", "it", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0224e extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends LookupAddress>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13617b;

        C0224e(Continuation<? super C0224e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<LookupAddress> list, Continuation<? super j0> continuation) {
            return ((C0224e) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0224e c0224e = e.this.new C0224e(continuation);
            c0224e.f13617b = obj;
            return c0224e;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13616a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e.this.U().B((List) this.f13617b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardComponentDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.CardComponentDialogFragment$onViewCreated$5", f = "CardComponentDialogFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldf/f;", "it", "Ll30/j0;", "<anonymous>", "(Ldf/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<df.f, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13620b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(df.f fVar, Continuation<? super j0> continuation) {
            return ((f) create(fVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = e.this.new f(continuation);
            fVar.f13620b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13619a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e.this.U().y((df.f) this.f13620b);
            return j0.f45804a;
        }
    }

    private final fg.d T() {
        fg.d dVar = this._binding;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ne.c U() {
        return (ne.c) this.cardComponent.getValue();
    }

    private final void V() {
        DropInBottomSheetToolbar dropInBottomSheetToolbar = T().f30366b;
        dropInBottomSheetToolbar.setTitle(getIsStoredPayment() ? getStoredPaymentMethod().getName() : getPaymentMethod().getName());
        dropInBottomSheetToolbar.setMode(I());
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.e.W(this.f42126a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(e this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.B();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.c, com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        if (U().u()) {
            return true;
        }
        return super.B();
    }

    @Override // df.e
    public boolean d(LookupAddress lookupAddress) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        return A().h(lookupAddress);
    }

    @Override // df.e
    public void i(String query) {
        kotlin.jvm.internal.s.i(query, "query");
        A().m(query);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        this._binding = fg.d.c(inflater, container, false);
        LinearLayout root = T().getRoot();
        kotlin.jvm.internal.s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        V();
        U().A(new c(A()));
        U().z(new d(A()));
        U().w(this);
        AdyenComponentView adyenComponentView = T().f30367c;
        ne.c cVarU = U();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        adyenComponentView.g(cVarU, viewLifecycleOwner);
        if (U().o()) {
            AdyenComponentView cardView = T().f30367c;
            kotlin.jvm.internal.s.h(cardView, "cardView");
            rl.m.f(cardView);
        }
        i70.g gVarP = i70.i.P(z().F(), new C0224e(null));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner2));
        i70.g gVarP2 = i70.i.P(z().E(), new f(null));
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP2, C1418y.a(viewLifecycleOwner3));
    }
}
