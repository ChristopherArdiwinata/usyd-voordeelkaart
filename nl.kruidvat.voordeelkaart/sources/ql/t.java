package ql;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SearchView;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import df.LookupAddress;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import of.AddressInputModel;
import pl.e;
import ql.t;

/* JADX INFO: compiled from: AddressLookupView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0016J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0016J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00103\u001a\u00020\u000f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010\u0016J'\u0010;\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020:2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010\u0016J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0012\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lql/t;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lol/c;", "delegate", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "z", "(Lol/c;Lf70/o0;)V", "localizedContext", "u", "(Landroid/content/Context;)V", "r", "()V", "o", "(Lf70/o0;)V", "t", "v", "x", "Lpl/e;", "addressLookupState", "C", "(Lpl/e;)V", "Lpl/e$a;", "i", "(Lpl/e$a;)V", "k", "m", "Lpl/e$b;", "j", "(Lpl/e$b;)V", "Lpl/e$f;", "n", "(Lpl/e$f;)V", "l", "", "query", "B", "(Ljava/lang/String;)V", "", "Lql/x;", "options", "setAddressOptions", "(Ljava/util/List;)V", "Ldf/n;", "lookupAddress", "A", "(Ldf/n;)V", m20.a.f49006c, "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lll/b;", "a", "Lll/b;", "binding", "b", "Landroid/content/Context;", "c", "Lol/c;", "addressLookupDelegate", "Lql/o;", "d", "Lql/o;", "addressLookupOptionsAdapter", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ll.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ol.c addressLookupDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private o addressLookupOptionsAdapter;

    /* JADX INFO: compiled from: AddressLookupView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.Form f63367b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e.Form form) {
            super(1);
            this.f63367b = form;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            kotlin.jvm.internal.s.i(updateAddressInputData, "$this$updateAddressInputData");
            if (this.f63367b.getSelectedAddress() == null) {
                updateAddressInputData.k();
            } else {
                updateAddressInputData.l(this.f63367b.getSelectedAddress());
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressLookupView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"ql/t$b", "Landroid/widget/SearchView$OnQueryTextListener;", "", "query", "", "onQueryTextSubmit", "(Ljava/lang/String;)Z", "newText", "onQueryTextChange", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements SearchView.OnQueryTextListener {
        b() {
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String newText) {
            kotlin.jvm.internal.s.i(newText, "newText");
            t.this.B(newText);
            return true;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String query) {
            kotlin.jvm.internal.s.i(query, "query");
            t.this.D();
            return true;
        }
    }

    /* JADX INFO: compiled from: AddressLookupView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<LookupAddress, j0> {
        c(Object obj) {
            super(1, obj, t.class, "onAddressSelected", "onAddressSelected(Lcom/adyen/checkout/components/core/LookupAddress;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(LookupAddress lookupAddress) {
            m(lookupAddress);
            return j0.f45804a;
        }

        public final void m(LookupAddress p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((t) this.receiver).A(p02);
        }
    }

    /* JADX INFO: compiled from: AddressLookupView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.view.AddressLookupView$observeDelegate$1", f = "AddressLookupView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpl/e;", "it", "Ll30/j0;", "<anonymous>", "(Lpl/e;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<pl.e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f63370b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(pl.e eVar, Continuation<? super j0> continuation) {
            return ((d) create(eVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = t.this.new d(continuation);
            dVar.f63370b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f63369a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            t.this.C((pl.e) this.f63370b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressLookupView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.view.AddressLookupView$observeDelegate$2", f = "AddressLookupView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "message", "Ll30/j0;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<String, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f63373b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = t.this.new e(continuation);
            eVar.f63373b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f63372a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            String string = (String) this.f63373b;
            if (string == null) {
                Context context = t.this.localizedContext;
                if (context == null) {
                    kotlin.jvm.internal.s.y("localizedContext");
                    context = null;
                }
                string = context.getString(kl.h.f44852f);
                kotlin.jvm.internal.s.h(string, "getString(...)");
            }
            new b.a(t.this.getContext()).p(kl.h.f44855i).i(string).m(kl.h.f44854h, new DialogInterface.OnClickListener() { // from class: ql.u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    t.e.m(dialogInterface, i11);
                }
            }).s();
            return j0.f45804a;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, Continuation<? super j0> continuation) {
            return ((e) create(str, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(LookupAddress lookupAddress) {
        D();
        ol.c cVar = this.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        cVar.h(lookupAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(String query) {
        ol.c cVar = this.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        cVar.A(query);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(pl.e addressLookupState) {
        if (addressLookupState instanceof e.Error) {
            i((e.Error) addressLookupState);
            return;
        }
        if (addressLookupState instanceof e.c) {
            k();
            return;
        }
        if (kotlin.jvm.internal.s.e(addressLookupState, e.C0954e.f61609a)) {
            m();
            return;
        }
        if (addressLookupState instanceof e.Form) {
            j((e.Form) addressLookupState);
        } else if (addressLookupState instanceof e.SearchResult) {
            n((e.SearchResult) addressLookupState);
        } else if (kotlin.jvm.internal.s.e(addressLookupState, e.d.f61608a)) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        SearchView textInputLayoutAddressLookupQuerySearch = this.binding.f48496h;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookupQuerySearch, "textInputLayoutAddressLookupQuerySearch");
        rl.m.e(textInputLayoutAddressLookupQuerySearch);
        this.binding.f48496h.clearFocus();
    }

    private final void i(e.Error addressLookupState) {
        RecyclerView recyclerViewAddressLookupOptions = this.binding.f48495g;
        kotlin.jvm.internal.s.h(recyclerViewAddressLookupOptions, "recyclerViewAddressLookupOptions");
        recyclerViewAddressLookupOptions.setVisibility(8);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        textViewInitialDisclaimer.setVisibility(8);
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        textViewError.setVisibility(0);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        textViewManualEntryError.setVisibility(0);
        TextView textViewManualEntryInitial = this.binding.f48500l;
        kotlin.jvm.internal.s.h(textViewManualEntryInitial, "textViewManualEntryInitial");
        textViewManualEntryInitial.setVisibility(8);
        AddressFormInput addressFormInput = this.binding.f48490b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        addressFormInput.setVisibility(8);
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(8);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        buttonManualEntry.setVisibility(8);
        View divider = this.binding.f48493e;
        kotlin.jvm.internal.s.h(divider, "divider");
        divider.setVisibility(8);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        buttonSubmitAddress.setVisibility(8);
        TextView textView = this.binding.f48499k;
        Context context = this.localizedContext;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        String string = context.getString(kl.h.f44848b, addressLookupState.getQuery());
        kotlin.jvm.internal.s.h(string, "getString(...)");
        textView.setText(rl.m.b(string, "#"));
    }

    private final void j(e.Form addressLookupState) {
        RecyclerView recyclerViewAddressLookupOptions = this.binding.f48495g;
        kotlin.jvm.internal.s.h(recyclerViewAddressLookupOptions, "recyclerViewAddressLookupOptions");
        recyclerViewAddressLookupOptions.setVisibility(8);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        textViewInitialDisclaimer.setVisibility(8);
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        textViewError.setVisibility(8);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        textViewManualEntryError.setVisibility(8);
        TextView textViewManualEntryInitial = this.binding.f48500l;
        kotlin.jvm.internal.s.h(textViewManualEntryInitial, "textViewManualEntryInitial");
        textViewManualEntryInitial.setVisibility(8);
        AddressFormInput addressFormInput = this.binding.f48490b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        addressFormInput.setVisibility(0);
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(8);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        buttonManualEntry.setVisibility(8);
        View divider = this.binding.f48493e;
        kotlin.jvm.internal.s.h(divider, "divider");
        divider.setVisibility(8);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        buttonSubmitAddress.setVisibility(0);
        ol.c cVar = this.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        cVar.getAddressDelegate().y(new a(addressLookupState));
    }

    private final void k() {
        RecyclerView recyclerViewAddressLookupOptions = this.binding.f48495g;
        kotlin.jvm.internal.s.h(recyclerViewAddressLookupOptions, "recyclerViewAddressLookupOptions");
        recyclerViewAddressLookupOptions.setVisibility(8);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        textViewInitialDisclaimer.setVisibility(0);
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        textViewError.setVisibility(8);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        textViewManualEntryError.setVisibility(8);
        TextView textViewManualEntryInitial = this.binding.f48500l;
        kotlin.jvm.internal.s.h(textViewManualEntryInitial, "textViewManualEntryInitial");
        textViewManualEntryInitial.setVisibility(0);
        AddressFormInput addressFormInput = this.binding.f48490b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        addressFormInput.setVisibility(8);
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(8);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        buttonManualEntry.setVisibility(8);
        View divider = this.binding.f48493e;
        kotlin.jvm.internal.s.h(divider, "divider");
        divider.setVisibility(8);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        buttonSubmitAddress.setVisibility(8);
    }

    private final void l() {
        RecyclerView recyclerViewAddressLookupOptions = this.binding.f48495g;
        kotlin.jvm.internal.s.h(recyclerViewAddressLookupOptions, "recyclerViewAddressLookupOptions");
        recyclerViewAddressLookupOptions.setVisibility(8);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        textViewInitialDisclaimer.setVisibility(8);
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        textViewError.setVisibility(8);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        textViewManualEntryError.setVisibility(8);
        TextView textViewManualEntryInitial = this.binding.f48500l;
        kotlin.jvm.internal.s.h(textViewManualEntryInitial, "textViewManualEntryInitial");
        textViewManualEntryInitial.setVisibility(8);
        AddressFormInput addressFormInput = this.binding.f48490b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        addressFormInput.setVisibility(0);
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(8);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        buttonManualEntry.setVisibility(8);
        View divider = this.binding.f48493e;
        kotlin.jvm.internal.s.h(divider, "divider");
        divider.setVisibility(8);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        buttonSubmitAddress.setVisibility(0);
        p();
    }

    private final void m() {
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(0);
    }

    private final void n(e.SearchResult addressLookupState) {
        RecyclerView recyclerViewAddressLookupOptions = this.binding.f48495g;
        kotlin.jvm.internal.s.h(recyclerViewAddressLookupOptions, "recyclerViewAddressLookupOptions");
        recyclerViewAddressLookupOptions.setVisibility(0);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        textViewInitialDisclaimer.setVisibility(8);
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        textViewError.setVisibility(8);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        textViewManualEntryError.setVisibility(8);
        TextView textViewManualEntryInitial = this.binding.f48500l;
        kotlin.jvm.internal.s.h(textViewManualEntryInitial, "textViewManualEntryInitial");
        textViewManualEntryInitial.setVisibility(8);
        AddressFormInput addressFormInput = this.binding.f48490b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        addressFormInput.setVisibility(8);
        ProgressBar progressBar = this.binding.f48494f;
        kotlin.jvm.internal.s.h(progressBar, "progressBar");
        progressBar.setVisibility(8);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        buttonManualEntry.setVisibility(0);
        View divider = this.binding.f48493e;
        kotlin.jvm.internal.s.h(divider, "divider");
        divider.setVisibility(0);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        buttonSubmitAddress.setVisibility(8);
        setAddressOptions(addressLookupState.a());
    }

    private final void o(o0 coroutineScope) {
        AddressFormInput addressFormInput = this.binding.f48490b;
        ol.c cVar = this.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        addressFormInput.r(cVar.getAddressDelegate(), coroutineScope);
    }

    private final void r() {
        final SearchView searchView = this.binding.f48496h;
        searchView.setOnQueryTextListener(new b());
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                t.s(searchView, view, z11);
            }
        });
        searchView.requestFocus();
        kotlin.jvm.internal.s.f(searchView);
        rl.m.n(searchView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(SearchView this_apply, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this_apply, "$this_apply");
        this_apply.setSelected(z11);
    }

    private final void setAddressOptions(List<LookupOption> options) {
        if (this.addressLookupOptionsAdapter == null) {
            t();
        }
        o oVar = this.addressLookupOptionsAdapter;
        if (oVar != null) {
            oVar.E(options);
        }
    }

    private final void t() {
        o oVar = new o(new c(this));
        this.addressLookupOptionsAdapter = oVar;
        this.binding.f48495g.setAdapter(oVar);
    }

    private final void u(Context localizedContext) {
        SearchView textInputLayoutAddressLookupQuerySearch = this.binding.f48496h;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookupQuerySearch, "textInputLayoutAddressLookupQuerySearch");
        rl.m.j(textInputLayoutAddressLookupQuerySearch, kl.i.f44866i, localizedContext);
        TextView textViewInitialDisclaimer = this.binding.f48498j;
        kotlin.jvm.internal.s.h(textViewInitialDisclaimer, "textViewInitialDisclaimer");
        rl.m.l(textViewInitialDisclaimer, kl.i.f44865h, localizedContext, false, 4, null);
        TextView textView = this.binding.f48500l;
        String string = localizedContext.getString(kl.h.f44849c);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        textView.setText(rl.m.b(string, "#"));
        TextView textViewError = this.binding.f48497i;
        kotlin.jvm.internal.s.h(textViewError, "textViewError");
        rl.m.l(textViewError, kl.i.f44864g, localizedContext, false, 4, null);
        TextView textViewManualEntryError = this.binding.f48499k;
        kotlin.jvm.internal.s.h(textViewManualEntryError, "textViewManualEntryError");
        rl.m.k(textViewManualEntryError, kl.i.f44863f, localizedContext, true);
        Button buttonManualEntry = this.binding.f48491c;
        kotlin.jvm.internal.s.h(buttonManualEntry, "buttonManualEntry");
        rl.m.l(buttonManualEntry, kl.i.f44861d, localizedContext, false, 4, null);
        MaterialButton buttonSubmitAddress = this.binding.f48492d;
        kotlin.jvm.internal.s.h(buttonSubmitAddress, "buttonSubmitAddress");
        rl.m.l(buttonSubmitAddress, kl.i.f44862e, localizedContext, false, 4, null);
        this.binding.f48490b.F(localizedContext);
    }

    private final void v() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ql.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.w(this.f63362a, view);
            }
        };
        this.binding.f48499k.setOnClickListener(onClickListener);
        this.binding.f48500l.setOnClickListener(onClickListener);
        this.binding.f48491c.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(t this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        ol.c cVar = this$0.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        cVar.Y();
        this$0.D();
    }

    private final void x() {
        this.binding.f48492d.setOnClickListener(new View.OnClickListener() { // from class: ql.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.y(this.f63361a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(t this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        ol.c cVar = this$0.addressLookupDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("addressLookupDelegate");
            cVar = null;
        }
        cVar.S();
    }

    private final void z(ol.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.W(), new d(null)), coroutineScope);
        i70.i.K(i70.i.P(delegate.E(), new e(null)), coroutineScope);
    }

    @Override // ol.i
    public void p() {
        this.binding.f48490b.s(false);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof ol.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        ol.c cVar = (ol.c) delegate;
        this.addressLookupDelegate = cVar;
        this.localizedContext = localizedContext;
        u(localizedContext);
        z(cVar, coroutineScope);
        r();
        o(coroutineScope);
        t();
        v();
        x();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ t(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        ll.b bVarB = ll.b.b(LayoutInflater.from(context), this);
        kotlin.jvm.internal.s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, dimension);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
