package xl;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import of.t;
import sf.b;
import wl.UPIInputData;
import wl.c;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: UPIView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010 \u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020'2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b0\u0010+J\u0017\u00101\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b1\u0010+J\u0017\u00102\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u0010\u001aJ\u001f\u00103\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\f2\u0006\u0010\u0012\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010\u0010J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lxl/j;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "g", "(Landroid/content/Context;)V", "h", "()V", "Lvl/d;", "delegate", "Lf70/o0;", "coroutineScope", "s", "(Lvl/d;Lf70/o0;)V", "Lwl/d;", "outputData", "u", "(Lwl/d;)V", "", "Lwl/c;", "availableModes", "Lwl/e;", "selectedMode", "j", "(Ljava/util/List;Lwl/e;)V", "mode", "", "isChecked", "l", "(Lwl/c;Z)V", "Lwl/c$a;", "k", "(Lwl/c$a;Z)Ll30/j0;", "v", "(Z)V", "Lwl/b;", "item", "t", "(Lwl/b;)V", "m", "w", "f", "n", "(Lvl/d;Landroid/content/Context;)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Ltl/c;", "a", "Ltl/c;", "binding", "b", "Lvl/d;", "c", "Landroid/content/Context;", "Lxl/a;", "d", "Lxl/a;", "upiAppsAdapter", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tl.c binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private vl.d delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private xl.a upiAppsAdapter;

    /* JADX INFO: compiled from: UPIView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements l<wl.b, j0> {
        a(Object obj) {
            super(1, obj, j.class, "onIntentItemClicked", "onIntentItemClicked(Lcom/adyen/checkout/upi/internal/ui/model/UPIIntentItem;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(wl.b bVar) {
            m(bVar);
            return j0.f45804a;
        }

        public final void m(wl.b p02) {
            s.i(p02, "p0");
            ((j) this.receiver).t(p02);
        }
    }

    /* JADX INFO: compiled from: UPIView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lwl/a;", "Ll30/j0;", "a", "(Lwl/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<UPIInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f87655b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Editable editable) {
            super(1);
            this.f87655b = editable;
        }

        public final void a(UPIInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.f(this.f87655b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(UPIInputData uPIInputData) {
            a(uPIInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: UPIView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.upi.internal.ui.view.UPIView$observeDelegate$1", f = "UPIView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwl/d;", "it", "Ll30/j0;", "<anonymous>", "(Lwl/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements z30.p<wl.d, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f87657b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(wl.d dVar, Continuation<? super j0> continuation) {
            return ((c) create(dVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = j.this.new c(continuation);
            cVar.f87657b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f87656a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            j.this.u((wl.d) this.f87657b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: UPIView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lwl/a;", "Ll30/j0;", "a", "(Lwl/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements l<UPIInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ wl.b f87659b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(wl.b bVar) {
            super(1);
            this.f87659b = bVar;
        }

        public final void a(UPIInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.e(this.f87659b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(UPIInputData uPIInputData) {
            a(uPIInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: UPIView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lwl/a;", "Ll30/j0;", "a", "(Lwl/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements l<UPIInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f87660b = new e();

        e() {
            super(1);
        }

        public final void a(UPIInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(wl.e.INTENT);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(UPIInputData uPIInputData) {
            a(uPIInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: UPIView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lwl/a;", "Ll30/j0;", "a", "(Lwl/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements l<UPIInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f87661b = new f();

        f() {
            super(1);
        }

        public final void a(UPIInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(wl.e.VPA);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(UPIInputData uPIInputData) {
            a(uPIInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void f(wl.d outputData) {
        TextView textViewNoAppSelected = this.binding.f73892i;
        s.h(textViewNoAppSelected, "textViewNoAppSelected");
        textViewNoAppSelected.setVisibility(outputData.getShowNoSelectedUPIIntentItemError() ? 0 : 8);
    }

    private final void g(Context localizedContext) {
        TextView textViewModeSelection = this.binding.f73891h;
        s.h(textViewModeSelection, "textViewModeSelection");
        rl.m.l(textViewModeSelection, sl.d.f69236c, localizedContext, false, 4, null);
        MaterialButton buttonIntent = this.binding.f73885b;
        s.h(buttonIntent, "buttonIntent");
        rl.m.l(buttonIntent, sl.d.f69234a, localizedContext, false, 4, null);
        MaterialButton buttonVpa = this.binding.f73886c;
        s.h(buttonVpa, "buttonVpa");
        rl.m.l(buttonVpa, sl.d.f69238e, localizedContext, false, 4, null);
        TextView textViewIntentInstruction = this.binding.f73890g;
        s.h(textViewIntentInstruction, "textViewIntentInstruction");
        rl.m.l(textViewIntentInstruction, sl.d.f69235b, localizedContext, false, 4, null);
        TextView textViewVpaInstruction = this.binding.f73893j;
        s.h(textViewVpaInstruction, "textViewVpaInstruction");
        rl.m.l(textViewVpaInstruction, sl.d.f69240g, localizedContext, false, 4, null);
        TextView textViewNoAppSelected = this.binding.f73892i;
        s.h(textViewNoAppSelected, "textViewNoAppSelected");
        rl.m.l(textViewNoAppSelected, sl.d.f69237d, localizedContext, false, 4, null);
        TextInputLayout textInputLayoutVpa = this.binding.f73889f;
        s.h(textInputLayoutVpa, "textInputLayoutVpa");
        rl.m.i(textInputLayoutVpa, sl.d.f69239f, localizedContext);
    }

    private final void h() {
        this.binding.f73894k.q(new MaterialButtonToggleGroup.b() { // from class: xl.i
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11) {
                j.i(this.f87650a, materialButtonToggleGroup, i11, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(j this$0, MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11) {
        s.i(this$0, "this$0");
        if (i11 == sl.a.f69215b) {
            this$0.v(z11);
        } else if (i11 == sl.a.f69216c) {
            this$0.w(z11);
        }
    }

    private final void j(List<? extends wl.c> availableModes, wl.e selectedMode) {
        boolean z11 = availableModes.size() > 1;
        TextView textViewModeSelection = this.binding.f73891h;
        s.h(textViewModeSelection, "textViewModeSelection");
        textViewModeSelection.setVisibility(z11 ? 0 : 8);
        MaterialButtonToggleGroup toggleButtonChoice = this.binding.f73894k;
        s.h(toggleButtonChoice, "toggleButtonChoice");
        toggleButtonChoice.setVisibility(z11 ? 0 : 8);
        for (wl.c cVar : availableModes) {
            l(cVar, wl.f.a(cVar) == selectedMode);
        }
    }

    private final j0 k(c.Intent mode, boolean isChecked) {
        tl.c cVar = this.binding;
        MaterialButton buttonIntent = cVar.f73885b;
        s.h(buttonIntent, "buttonIntent");
        buttonIntent.setVisibility(0);
        if (isChecked) {
            cVar.f73894k.r(sl.a.f69215b);
        }
        if (this.upiAppsAdapter == null) {
            Context context = getContext();
            s.h(context, "getContext(...)");
            vl.d dVar = this.delegate;
            if (dVar == null) {
                s.y("delegate");
                dVar = null;
            }
            xl.a aVar = new xl.a(context, dVar.X(), new a(this));
            this.upiAppsAdapter = aVar;
            cVar.f73888e.setAdapter(aVar);
        }
        xl.a aVar2 = this.upiAppsAdapter;
        if (aVar2 == null) {
            return null;
        }
        aVar2.E(mode.a());
        return j0.f45804a;
    }

    private final void l(wl.c mode, boolean isChecked) {
        if (mode instanceof c.Intent) {
            k((c.Intent) mode, isChecked);
        } else if (mode instanceof c.b) {
            m(isChecked);
        }
    }

    private final void m(boolean isChecked) {
        tl.c cVar = this.binding;
        MaterialButton buttonVpa = cVar.f73886c;
        s.h(buttonVpa, "buttonVpa");
        buttonVpa.setVisibility(0);
        if (isChecked) {
            cVar.f73894k.r(sl.a.f69216c);
        }
    }

    private final void n(final vl.d delegate, final Context localizedContext) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.binding.f73887d.setAutofillHints(new String[]{"upiVirtualPaymentAddress"});
        }
        this.binding.f73887d.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: xl.g
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.o(delegate, this, editable);
            }
        });
        this.binding.f73887d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: xl.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.r(delegate, this, localizedContext, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(vl.d delegate, j this$0, Editable editable) {
        s.i(delegate, "$delegate");
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        delegate.a(new b(editable));
        TextInputLayout textInputLayoutVpa = this$0.binding.f73889f;
        s.h(textInputLayoutVpa, "textInputLayoutVpa");
        rl.m.d(textInputLayoutVpa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(vl.d delegate, j this$0, Context localizedContext, View view, boolean z11) {
        s.i(delegate, "$delegate");
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        t validation = delegate.b().e().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutVpa = this$0.binding.f73889f;
            s.h(textInputLayoutVpa, "textInputLayoutVpa");
            rl.m.d(textInputLayoutVpa);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutVpa2 = this$0.binding.f73889f;
            s.h(textInputLayoutVpa2, "textInputLayoutVpa");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutVpa2, string);
        }
    }

    private final void s(vl.d delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new c(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(wl.b item) {
        vl.d dVar = this.delegate;
        if (dVar == null) {
            s.y("delegate");
            dVar = null;
        }
        dVar.a(new d(item));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(wl.d outputData) {
        j(outputData.a(), outputData.getSelectedMode());
        f(outputData);
    }

    private final void v(boolean isChecked) {
        TextView textViewIntentInstruction = this.binding.f73890g;
        s.h(textViewIntentInstruction, "textViewIntentInstruction");
        textViewIntentInstruction.setVisibility(isChecked ? 0 : 8);
        RecyclerView recyclerViewUpiIntent = this.binding.f73888e;
        s.h(recyclerViewUpiIntent, "recyclerViewUpiIntent");
        recyclerViewUpiIntent.setVisibility(isChecked ? 0 : 8);
        if (isChecked) {
            this.binding.f73887d.clearFocus();
            rl.m.e(this);
            vl.d dVar = this.delegate;
            if (dVar == null) {
                s.y("delegate");
                dVar = null;
            }
            dVar.a(e.f87660b);
        }
    }

    private final void w(boolean isChecked) {
        TextView textViewVpaInstruction = this.binding.f73893j;
        s.h(textViewVpaInstruction, "textViewVpaInstruction");
        textViewVpaInstruction.setVisibility(isChecked ? 0 : 8);
        TextInputLayout textInputLayoutVpa = this.binding.f73889f;
        s.h(textInputLayoutVpa, "textInputLayoutVpa");
        textInputLayoutVpa.setVisibility(isChecked ? 0 : 8);
        this.binding.f73887d.setFocusableInTouchMode(isChecked);
        this.binding.f73887d.setFocusable(isChecked);
        if (isChecked) {
            this.binding.f73887d.requestFocus();
            AdyenTextInputEditText editTextVpa = this.binding.f73887d;
            s.h(editTextVpa, "editTextVpa");
            rl.m.n(editTextVpa);
            vl.d dVar = this.delegate;
            if (dVar == null) {
                s.y("delegate");
                dVar = null;
            }
            dVar.a(f.f87661b);
        }
    }

    @Override // ol.i
    public void p() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        vl.d dVar = null;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "highlightValidationErrors", null);
        }
        vl.d dVar2 = this.delegate;
        if (dVar2 == null) {
            s.y("delegate");
            dVar2 = null;
        }
        t validation = dVar2.b().e().getValidation();
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutVpa = this.binding.f73889f;
            s.h(textInputLayoutVpa, "textInputLayoutVpa");
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutVpa, string);
        }
        vl.d dVar3 = this.delegate;
        if (dVar3 == null) {
            s.y("delegate");
        } else {
            dVar = dVar3;
        }
        dVar.p();
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof vl.d)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        vl.d dVar = (vl.d) delegate;
        this.delegate = dVar;
        this.localizedContext = localizedContext;
        g(localizedContext);
        h();
        n(dVar, localizedContext);
        s(dVar, coroutineScope);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ j(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        tl.c cVarB = tl.c.b(LayoutInflater.from(context), this);
        s.h(cVarB, "inflate(...)");
        this.binding = cVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
