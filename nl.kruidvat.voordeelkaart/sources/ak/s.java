package ak;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import of.t;
import sf.b;
import zj.PayToInputData;
import zj.PayToOutputData;

/* JADX INFO: compiled from: PayToView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010!J\u000f\u0010)\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010*J'\u00100\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010!J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u0010\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010-\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lak/s;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lzj/e;", "payToOutputData", "Ll30/j0;", "e0", "(Lzj/e;)V", "localizedContext", "I", "(Landroid/content/Context;)V", "outputData", "J", "", "isChecked", "d0", "(Z)V", "c0", "X", "Lzj/b;", "payIdTypeModel", "b0", "(Lzj/b;)V", "v", "U", "()V", "O", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "R", "z", "w", "C", "F", "a0", "()Z", "Z", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lwj/a;", "a", "Lwj/a;", "binding", "b", "Landroid/content/Context;", "Lyj/c;", "c", "Lyj/c;", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final wj.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private yj.c delegate;

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2412a;

        static {
            int[] iArr = new int[zj.d.values().length];
            try {
                iArr[zj.d.PAY_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zj.d.BSB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2412a = iArr;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<PayToInputData, j0> {
        b() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.l(s.this.binding.f84269e.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<PayToInputData, j0> {
        c() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.m(s.this.binding.f84270f.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<PayToInputData, j0> {
        d() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.o(s.this.binding.f84271g.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements z30.l<PayToInputData, j0> {
        e() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.p(s.this.binding.f84272h.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements z30.l<PayToInputData, j0> {
        f() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.k(s.this.binding.f84273i.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends u implements z30.l<PayToInputData, j0> {
        g() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.n(s.this.binding.f84274j.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends u implements z30.l<PayToInputData, j0> {
        h() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.r(s.this.binding.f84275k.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class i extends u implements z30.l<PayToInputData, j0> {
        i() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.t(s.this.binding.f84276l.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class j extends u implements z30.l<PayToInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ zj.b f2421b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(zj.b bVar) {
            super(1);
            this.f2421b = bVar;
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.s(this.f2421b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class k extends u implements z30.l<PayToInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f2422b = new k();

        k() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.q(zj.d.BSB);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzj/c;", "Ll30/j0;", "a", "(Lzj/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class l extends u implements z30.l<PayToInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f2423b = new l();

        l() {
            super(1);
        }

        public final void a(PayToInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.q(zj.d.PAY_ID);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PayToInputData payToInputData) {
            a(payToInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new c());
        TextInputLayout textInputLayoutBsbStateBranch = this$0.binding.f84280p;
        kotlin.jvm.internal.s.h(textInputLayoutBsbStateBranch, "textInputLayoutBsbStateBranch");
        rl.m.d(textInputLayoutBsbStateBranch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().f().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutBsbStateBranch = this$0.binding.f84280p;
            kotlin.jvm.internal.s.h(textInputLayoutBsbStateBranch, "textInputLayoutBsbStateBranch");
            rl.m.d(textInputLayoutBsbStateBranch);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutBsbStateBranch2 = this$0.binding.f84280p;
            kotlin.jvm.internal.s.h(textInputLayoutBsbStateBranch2, "textInputLayoutBsbStateBranch");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutBsbStateBranch2, string);
        }
    }

    private final void C() {
        this.binding.f84271g.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.D(this.f2389a, editable);
            }
        });
        this.binding.f84271g.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.E(this.f2400a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new d());
        TextInputLayout textInputLayoutFirstName = this$0.binding.f84281q;
        kotlin.jvm.internal.s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
        rl.m.d(textInputLayoutFirstName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().j().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutFirstName = this$0.binding.f84281q;
            kotlin.jvm.internal.s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
            rl.m.d(textInputLayoutFirstName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutFirstName2 = this$0.binding.f84281q;
            kotlin.jvm.internal.s.h(textInputLayoutFirstName2, "textInputLayoutFirstName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutFirstName2, string);
        }
    }

    private final void F() {
        this.binding.f84272h.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.q
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.G(this.f2407a, editable);
            }
        });
        this.binding.f84272h.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.H(this.f2408a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new e());
        TextInputLayout textInputLayoutLastName = this$0.binding.f84282r;
        kotlin.jvm.internal.s.h(textInputLayoutLastName, "textInputLayoutLastName");
        rl.m.d(textInputLayoutLastName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().l().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutLastName = this$0.binding.f84282r;
            kotlin.jvm.internal.s.h(textInputLayoutLastName, "textInputLayoutLastName");
            rl.m.d(textInputLayoutLastName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutLastName2 = this$0.binding.f84282r;
            kotlin.jvm.internal.s.h(textInputLayoutLastName2, "textInputLayoutLastName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutLastName2, string);
        }
    }

    private final void I(Context localizedContext) {
        TextView textViewModeSelection = this.binding.f84289y;
        kotlin.jvm.internal.s.h(textViewModeSelection, "textViewModeSelection");
        rl.m.l(textViewModeSelection, vj.h.f81167g, localizedContext, false, 4, null);
        MaterialButton buttonTogglePayId = this.binding.f84268d;
        kotlin.jvm.internal.s.h(buttonTogglePayId, "buttonTogglePayId");
        rl.m.l(buttonTogglePayId, vj.h.f81173m, localizedContext, false, 4, null);
        TextView textViewPayIdDescription = this.binding.f84290z;
        kotlin.jvm.internal.s.h(textViewPayIdDescription, "textViewPayIdDescription");
        rl.m.l(textViewPayIdDescription, vj.h.f81169i, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextPayIdPhoneNumber = this.binding.f84276l;
        kotlin.jvm.internal.s.h(editTextPayIdPhoneNumber, "editTextPayIdPhoneNumber");
        rl.m.l(editTextPayIdPhoneNumber, vj.h.f81172l, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextPayIdEmailAddress = this.binding.f84274j;
        kotlin.jvm.internal.s.h(editTextPayIdEmailAddress, "editTextPayIdEmailAddress");
        rl.m.l(editTextPayIdEmailAddress, vj.h.f81170j, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextPayIdAbnNumber = this.binding.f84273i;
        kotlin.jvm.internal.s.h(editTextPayIdAbnNumber, "editTextPayIdAbnNumber");
        rl.m.l(editTextPayIdAbnNumber, vj.h.f81168h, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextPayIdOrganizationId = this.binding.f84275k;
        kotlin.jvm.internal.s.h(editTextPayIdOrganizationId, "editTextPayIdOrganizationId");
        rl.m.l(editTextPayIdOrganizationId, vj.h.f81171k, localizedContext, false, 4, null);
        MaterialButton buttonToggleBsb = this.binding.f84267c;
        kotlin.jvm.internal.s.h(buttonToggleBsb, "buttonToggleBsb");
        rl.m.l(buttonToggleBsb, vj.h.f81164d, localizedContext, false, 4, null);
        TextView textViewBsbDescription = this.binding.f84288x;
        kotlin.jvm.internal.s.h(textViewBsbDescription, "textViewBsbDescription");
        rl.m.l(textViewBsbDescription, vj.h.f81162b, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextBsbStateBranch = this.binding.f84270f;
        kotlin.jvm.internal.s.h(editTextBsbStateBranch, "editTextBsbStateBranch");
        rl.m.l(editTextBsbStateBranch, vj.h.f81163c, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextBsbAccountNumber = this.binding.f84269e;
        kotlin.jvm.internal.s.h(editTextBsbAccountNumber, "editTextBsbAccountNumber");
        rl.m.l(editTextBsbAccountNumber, vj.h.f81161a, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextFirstName = this.binding.f84271g;
        kotlin.jvm.internal.s.h(editTextFirstName, "editTextFirstName");
        rl.m.l(editTextFirstName, vj.h.f81165e, localizedContext, false, 4, null);
        AdyenTextInputEditText editTextLastName = this.binding.f84272h;
        kotlin.jvm.internal.s.h(editTextLastName, "editTextLastName");
        rl.m.l(editTextLastName, vj.h.f81166f, localizedContext, false, 4, null);
    }

    private final void J(PayToOutputData outputData) {
        this.binding.A.q(new MaterialButtonToggleGroup.b() { // from class: ak.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11) {
                s.K(this.f2394a, materialButtonToggleGroup, i11, z11);
            }
        });
        int i11 = a.f2412a[outputData.getMode().ordinal()];
        if (i11 == 1) {
            this.binding.A.r(vj.e.f81124c);
        } else {
            if (i11 != 2) {
                return;
            }
            this.binding.A.r(vj.e.f81123b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(s this$0, MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        if (i11 == vj.e.f81124c) {
            this$0.d0(z11);
        } else if (i11 == vj.e.f81123b) {
            this$0.c0(z11);
        }
    }

    private final void L() {
        this.binding.f84273i.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.k
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.M(this.f2401a, editable);
            }
        });
        this.binding.f84273i.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.N(this.f2402a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new f());
        TextInputLayout textInputLayoutPayIdAbnNumber = this$0.binding.f84283s;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdAbnNumber, "textInputLayoutPayIdAbnNumber");
        rl.m.d(textInputLayoutPayIdAbnNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().b().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPayIdAbnNumber = this$0.binding.f84283s;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdAbnNumber, "textInputLayoutPayIdAbnNumber");
            rl.m.d(textInputLayoutPayIdAbnNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutPayIdAbnNumber2 = this$0.binding.f84283s;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdAbnNumber2, "textInputLayoutPayIdAbnNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutPayIdAbnNumber2, string);
        }
    }

    private final void O() {
        this.binding.f84274j.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.o
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.Q(this.f2405a, editable);
            }
        });
        this.binding.f84274j.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.p
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.P(this.f2406a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().h().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPayIdEmailAddress = this$0.binding.f84284t;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdEmailAddress, "textInputLayoutPayIdEmailAddress");
            rl.m.d(textInputLayoutPayIdEmailAddress);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutPayIdEmailAddress2 = this$0.binding.f84284t;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdEmailAddress2, "textInputLayoutPayIdEmailAddress");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutPayIdEmailAddress2, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new g());
        TextInputLayout textInputLayoutPayIdEmailAddress = this$0.binding.f84284t;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdEmailAddress, "textInputLayoutPayIdEmailAddress");
        rl.m.d(textInputLayoutPayIdEmailAddress);
    }

    private final void R() {
        this.binding.f84275k.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.h
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.S(this.f2398a, editable);
            }
        });
        this.binding.f84275k.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.T(this.f2399a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new h());
        TextInputLayout textInputLayoutPayIdOrganizationId = this$0.binding.f84285u;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdOrganizationId, "textInputLayoutPayIdOrganizationId");
        rl.m.d(textInputLayoutPayIdOrganizationId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().p().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPayIdOrganizationId = this$0.binding.f84285u;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdOrganizationId, "textInputLayoutPayIdOrganizationId");
            rl.m.d(textInputLayoutPayIdOrganizationId);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutPayIdOrganizationId2 = this$0.binding.f84285u;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdOrganizationId2, "textInputLayoutPayIdOrganizationId");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutPayIdOrganizationId2, string);
        }
    }

    private final void U() {
        this.binding.f84276l.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.b
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.V(this.f2390a, editable);
            }
        });
        this.binding.f84276l.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.W(this.f2391a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new i());
        TextInputLayout textInputLayoutPayIdPhoneNumber = this$0.binding.f84286v;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdPhoneNumber, "textInputLayoutPayIdPhoneNumber");
        rl.m.d(textInputLayoutPayIdPhoneNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().r().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPayIdPhoneNumber = this$0.binding.f84286v;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdPhoneNumber, "textInputLayoutPayIdPhoneNumber");
            rl.m.d(textInputLayoutPayIdPhoneNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutPayIdPhoneNumber2 = this$0.binding.f84286v;
            kotlin.jvm.internal.s.h(textInputLayoutPayIdPhoneNumber2, "textInputLayoutPayIdPhoneNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutPayIdPhoneNumber2, string);
        }
    }

    private final void X(PayToOutputData outputData) {
        yj.c cVar = this.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        List<zj.b> listQ = cVar.Q();
        Context context2 = getContext();
        kotlin.jvm.internal.s.h(context2, "getContext(...)");
        Context context3 = this.localizedContext;
        if (context3 == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context3 = null;
        }
        final ol.q qVar = new ol.q(context2, context3);
        qVar.b(listQ);
        final AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f84266b;
        appCompatAutoCompleteTextView.setInputType(0);
        appCompatAutoCompleteTextView.setAdapter(qVar);
        appCompatAutoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ak.g
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                s.Y(qVar, appCompatAutoCompleteTextView, this, adapterView, view, i11, j11);
            }
        });
        zj.b bVarQ = outputData.getPayIdTypeModel();
        if (bVarQ == null) {
            bVarQ = (zj.b) kotlin.collections.u.u0(listQ);
        }
        if (bVarQ != null) {
            Context context4 = this.localizedContext;
            if (context4 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context4;
            }
            String string = context.getString(bVarQ.getNameResId());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            this.binding.f84266b.setText(string);
            b0(bVarQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(ol.q payIdTypeAdapter, AppCompatAutoCompleteTextView this_apply, s this$0, AdapterView adapterView, View view, int i11, long j11) {
        kotlin.jvm.internal.s.i(payIdTypeAdapter, "$payIdTypeAdapter");
        kotlin.jvm.internal.s.i(this_apply, "$this_apply");
        kotlin.jvm.internal.s.i(this$0, "this$0");
        zj.b bVar = (zj.b) payIdTypeAdapter.getItem(i11);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = this_apply.getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onItemSelected - " + bVar.getType(), null);
        }
        this$0.b0(bVar);
    }

    private final boolean Z() {
        LinearLayout layoutBsbContent = this.binding.f84277m;
        kotlin.jvm.internal.s.h(layoutBsbContent, "layoutBsbContent");
        return layoutBsbContent.getVisibility() == 0;
    }

    private final boolean a0() {
        LinearLayout layoutPayIdContent = this.binding.f84278n;
        kotlin.jvm.internal.s.h(layoutPayIdContent, "layoutPayIdContent");
        return layoutPayIdContent.getVisibility() == 0;
    }

    private final void b0(zj.b payIdTypeModel) {
        v(payIdTypeModel);
        yj.c cVar = this.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(new j(payIdTypeModel));
    }

    private final void c0(boolean isChecked) {
        LinearLayout layoutPayIdContent = this.binding.f84278n;
        kotlin.jvm.internal.s.h(layoutPayIdContent, "layoutPayIdContent");
        layoutPayIdContent.setVisibility(!isChecked ? 0 : 8);
        LinearLayout layoutBsbContent = this.binding.f84277m;
        kotlin.jvm.internal.s.h(layoutBsbContent, "layoutBsbContent");
        layoutBsbContent.setVisibility(isChecked ? 0 : 8);
        if (isChecked) {
            yj.c cVar = this.delegate;
            if (cVar == null) {
                kotlin.jvm.internal.s.y("delegate");
                cVar = null;
            }
            cVar.a(k.f2422b);
        }
    }

    private final void d0(boolean isChecked) {
        LinearLayout layoutPayIdContent = this.binding.f84278n;
        kotlin.jvm.internal.s.h(layoutPayIdContent, "layoutPayIdContent");
        layoutPayIdContent.setVisibility(isChecked ? 0 : 8);
        LinearLayout layoutBsbContent = this.binding.f84277m;
        kotlin.jvm.internal.s.h(layoutBsbContent, "layoutBsbContent");
        layoutBsbContent.setVisibility(isChecked ? 8 : 0);
        if (isChecked) {
            yj.c cVar = this.delegate;
            if (cVar == null) {
                kotlin.jvm.internal.s.y("delegate");
                cVar = null;
            }
            cVar.a(l.f2423b);
        }
    }

    private final void e0(PayToOutputData payToOutputData) {
        this.binding.f84276l.setText(payToOutputData.getMobilePhoneNumber());
        this.binding.f84274j.setText(payToOutputData.getEmailAddress());
        this.binding.f84273i.setText(payToOutputData.getAbnNumber());
        this.binding.f84275k.setText(payToOutputData.getOrganizationId());
        this.binding.f84270f.setText(payToOutputData.getBsbStateBranch());
        this.binding.f84269e.setText(payToOutputData.getBsbAccountNumber());
        this.binding.f84271g.setText(payToOutputData.getFirstName());
        this.binding.f84272h.setText(payToOutputData.getLastName());
    }

    private final void v(zj.b payIdTypeModel) {
        wj.a aVar = this.binding;
        TextInputLayout textInputLayoutPayIdPhoneNumber = aVar.f84286v;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdPhoneNumber, "textInputLayoutPayIdPhoneNumber");
        rl.m.d(textInputLayoutPayIdPhoneNumber);
        TextInputLayout textInputLayoutPayIdEmailAddress = aVar.f84284t;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdEmailAddress, "textInputLayoutPayIdEmailAddress");
        rl.m.d(textInputLayoutPayIdEmailAddress);
        TextInputLayout textInputLayoutPayIdAbnNumber = aVar.f84283s;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdAbnNumber, "textInputLayoutPayIdAbnNumber");
        rl.m.d(textInputLayoutPayIdAbnNumber);
        TextInputLayout textInputLayoutPayIdOrganizationId = aVar.f84285u;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdOrganizationId, "textInputLayoutPayIdOrganizationId");
        rl.m.d(textInputLayoutPayIdOrganizationId);
        TextInputLayout textInputLayoutPayIdPhoneNumber2 = aVar.f84286v;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdPhoneNumber2, "textInputLayoutPayIdPhoneNumber");
        boolean z11 = payIdTypeModel.getType() == zj.a.PHONE;
        int i11 = z11 ? 0 : 8;
        textInputLayoutPayIdPhoneNumber2.setVisibility(i11);
        EditText editText = textInputLayoutPayIdPhoneNumber2.getEditText();
        if (editText != null) {
            editText.setVisibility(i11);
            editText.setFocusable(z11);
            editText.setFocusableInTouchMode(z11);
        }
        TextInputLayout textInputLayoutPayIdEmailAddress2 = aVar.f84284t;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdEmailAddress2, "textInputLayoutPayIdEmailAddress");
        boolean z12 = payIdTypeModel.getType() == zj.a.EMAIL;
        int i12 = z12 ? 0 : 8;
        textInputLayoutPayIdEmailAddress2.setVisibility(i12);
        EditText editText2 = textInputLayoutPayIdEmailAddress2.getEditText();
        if (editText2 != null) {
            editText2.setVisibility(i12);
            editText2.setFocusable(z12);
            editText2.setFocusableInTouchMode(z12);
        }
        TextInputLayout textInputLayoutPayIdAbnNumber2 = aVar.f84283s;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdAbnNumber2, "textInputLayoutPayIdAbnNumber");
        boolean z13 = payIdTypeModel.getType() == zj.a.ABN;
        int i13 = z13 ? 0 : 8;
        textInputLayoutPayIdAbnNumber2.setVisibility(i13);
        EditText editText3 = textInputLayoutPayIdAbnNumber2.getEditText();
        if (editText3 != null) {
            editText3.setVisibility(i13);
            editText3.setFocusable(z13);
            editText3.setFocusableInTouchMode(z13);
        }
        TextInputLayout textInputLayoutPayIdOrganizationId2 = aVar.f84285u;
        kotlin.jvm.internal.s.h(textInputLayoutPayIdOrganizationId2, "textInputLayoutPayIdOrganizationId");
        boolean z14 = payIdTypeModel.getType() == zj.a.ORGANIZATION_ID;
        int i14 = z14 ? 0 : 8;
        textInputLayoutPayIdOrganizationId2.setVisibility(i14);
        EditText editText4 = textInputLayoutPayIdOrganizationId2.getEditText();
        if (editText4 != null) {
            editText4.setVisibility(i14);
            editText4.setFocusable(z14);
            editText4.setFocusableInTouchMode(z14);
        }
    }

    private final void w() {
        this.binding.f84269e.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.m
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.x(this.f2403a, editable);
            }
        });
        this.binding.f84269e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.y(this.f2404a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(s this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        yj.c cVar = this$0.delegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        cVar.a(this$0.new b());
        TextInputLayout textInputLayoutBsbAccountNumber = this$0.binding.f84279o;
        kotlin.jvm.internal.s.h(textInputLayoutBsbAccountNumber, "textInputLayoutBsbAccountNumber");
        rl.m.d(textInputLayoutBsbAccountNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(s this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        yj.c cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().d().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutBsbAccountNumber = this$0.binding.f84279o;
            kotlin.jvm.internal.s.h(textInputLayoutBsbAccountNumber, "textInputLayoutBsbAccountNumber");
            rl.m.d(textInputLayoutBsbAccountNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutBsbAccountNumber2 = this$0.binding.f84279o;
            kotlin.jvm.internal.s.h(textInputLayoutBsbAccountNumber2, "textInputLayoutBsbAccountNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutBsbAccountNumber2, string);
        }
    }

    private final void z() {
        this.binding.f84270f.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ak.d
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                s.A(this.f2392a, editable);
            }
        });
        this.binding.f84270f.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ak.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                s.B(this.f2393a, view, z11);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    @Override // ol.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p() {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.s.p():void");
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof yj.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        yj.c cVar = (yj.c) delegate;
        this.delegate = cVar;
        this.localizedContext = localizedContext;
        I(localizedContext);
        e0(cVar.b());
        J(cVar.b());
        X(cVar.b());
        U();
        O();
        L();
        R();
        z();
        w();
        C();
        F();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ s(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        wj.a aVarB = wj.a.b(LayoutInflater.from(context), this);
        kotlin.jvm.internal.s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
