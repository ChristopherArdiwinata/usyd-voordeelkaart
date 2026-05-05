package kotlin;

import androidx.compose.ui.platform.x2;
import b6.m;
import c6.TextFieldValue;
import c6.b1;
import c6.m;
import c6.t;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.C3886n5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3884n3;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import m20.a;
import t4.o;
import v4.o3;
import v4.r0;
import v4.r1;
import x5.TextStyle;
import x5.e;
import x5.z3;
import z30.l;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJi\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010E\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\f\"\u0004\bC\u0010DR+\u0010L\u001a\u00020F2\u0006\u0010?\u001a\u00020F8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010NR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010^\u001a\u00020Y2\u0006\u0010?\u001a\u00020Y8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010A\u001a\u0004\bG\u0010[\"\u0004\b\\\u0010]R+\u0010a\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010A\u001a\u0004\b_\u0010\f\"\u0004\b`\u0010DR+\u0010e\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010A\u001a\u0004\bc\u0010\f\"\u0004\bd\u0010DR+\u0010i\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u0010\f\"\u0004\bh\u0010DR+\u0010l\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010A\u001a\u0004\bj\u0010\f\"\u0004\bk\u0010DR$\u0010q\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010\fR+\u0010u\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010A\u001a\u0004\bs\u0010\f\"\u0004\bt\u0010DR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR+\u0010{\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010A\u001a\u0004\b8\u0010\f\"\u0004\bz\u0010DR+\u0010~\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010A\u001a\u0004\bZ\u0010\f\"\u0004\b}\u0010DR$\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\u000e\n\u0005\bj\u0010\u0080\u0001\u001a\u0005\bw\u0010\u0082\u0001R'\u0010\u0084\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\u000e\n\u0005\b_\u0010\u0080\u0001\u001a\u0005\bn\u0010\u0082\u0001R'\u0010\u0085\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\n0\u00178\u0006¢\u0006\u000e\n\u0005\bg\u0010\u0080\u0001\u001a\u0005\br\u0010\u0082\u0001R\u001b\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0006¢\u0006\u000e\n\u0005\bc\u0010\u0087\u0001\u001a\u0005\bR\u0010\u0088\u0001R&\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b%\u0010\u008a\u0001\u001a\u0005\b|\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R1\u0010\u0090\u0001\u001a\u00030\u008e\u00012\u0007\u0010?\u001a\u00030\u008e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bU\u0010A\u001a\u0005\b\u007f\u0010\u008b\u0001\"\u0006\b\u008f\u0001\u0010\u008d\u0001R1\u0010\u0091\u0001\u001a\u00030\u008e\u00012\u0007\u0010?\u001a\u00030\u008e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\b\u000b\u0010A\u001a\u0005\b@\u0010\u008b\u0001\"\u0006\b\u008a\u0001\u0010\u008d\u0001R,\u0010\u0095\u0001\u001a\u0004\u0018\u00010M2\b\u0010m\u001a\u0004\u0018\u00010M8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bb\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u0099\u0001\u001a\u0004\u0018\u00010Q2\b\u0010m\u001a\u0004\u0018\u00010Q8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bf\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lc3/n3;", "", "Lc3/e4;", "textDelegate", "Lz3/n3;", "recomposeScope", "Landroidx/compose/ui/platform/x2;", "keyboardController", "<init>", "(Lc3/e4;Lz3/n3;Landroidx/compose/ui/platform/x2;)V", "", "B", "()Z", "Lx5/e;", "untransformedText", "visualText", "Lx5/b4;", "textStyle", "softWrap", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lc6/t0;", "Ll30/j0;", "onValueChange", "Lc3/h3;", "keyboardActions", "Lt4/o;", "focusManager", "Lv4/r1;", "selectionBackgroundColor", "X", "(Lx5/e;Lx5/e;Lx5/b4;ZLl6/e;Lb6/m$b;Lz30/l;Lc3/h3;Lt4/o;J)V", "a", "Lc3/e4;", "z", "()Lc3/e4;", "setTextDelegate", "(Lc3/e4;)V", "b", "Lz3/n3;", "getRecomposeScope", "()Lz3/n3;", "c", "Landroidx/compose/ui/platform/x2;", "l", "()Landroidx/compose/ui/platform/x2;", "Lc6/m;", "d", "Lc6/m;", "s", "()Lc6/m;", "processor", "Lc6/b1;", "e", "Lc6/b1;", "j", "()Lc6/b1;", "N", "(Lc6/b1;)V", "inputSession", "<set-?>", "f", "Lz3/i2;", "h", i.f21760u, "(Z)V", "hasFocus", "Ll6/i;", "g", "o", "()F", "R", "(F)V", "minHeightForSingleLineField", "Ll5/a0;", "Ll5/a0;", "_layoutCoordinates", "Lz3/i2;", "Lc3/y5;", "i", "layoutResultState", "Lx5/e;", "A", "()Lx5/e;", "setUntransformedText", "(Lx5/e;)V", "Lc3/t2;", "k", "()Lc3/t2;", "K", "(Lc3/t2;)V", "handleState", "w", "U", "showFloatingToolbar", "m", "y", "W", "showSelectionHandleStart", "n", "x", "V", "showSelectionHandleEnd", "v", "T", "showCursorHandle", "value", "p", "Z", a.f49006c, "isLayoutResultStale", "q", "C", "M", "isInTouchMode", "Lc3/f3;", "r", "Lc3/f3;", "keyboardActionRunner", "I", "autofillHighlightOn", "t", "O", "justAutofilled", "u", "Lz30/l;", "onValueChangeOriginal", "()Lz30/l;", "Lc6/t;", "onImeActionPerformed", "onImeActionPerformedWithResult", "Lv4/o3;", "Lv4/o3;", "()Lv4/o3;", "highlightPaint", "J", "()J", "setSelectionBackgroundColor-8_81llA", "(J)V", "Lx5/z3;", a.f49005b, "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "()Ll5/a0;", i.f21752m, "(Ll5/a0;)V", "layoutCoordinates", "()Lc3/y5;", "Q", "(Lc3/y5;)V", "layoutResult", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final InterfaceC3848i2 selectionPreviewHighlightRange;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final InterfaceC3848i2 deletionPreviewHighlightRange;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private e4 textDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3884n3 recomposeScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x2 keyboardController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m processor = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b1 inputSession;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 hasFocus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 minHeightForSingleLineField;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2371a0 _layoutCoordinates;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<y5> layoutResultState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private e untransformedText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 handleState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 showFloatingToolbar;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 showSelectionHandleStart;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 showSelectionHandleEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 showCursorHandle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isLayoutResultStale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isInTouchMode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final f3 keyboardActionRunner;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 autofillHighlightOn;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 justAutofilled;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private l<? super TextFieldValue, j0> onValueChangeOriginal;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final l<TextFieldValue, j0> onValueChange;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final l<t, j0> onImeActionPerformed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final l<t, Boolean> onImeActionPerformedWithResult;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final o3 highlightPaint;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private long selectionBackgroundColor;

    public n3(e4 e4Var, InterfaceC3884n3 interfaceC3884n3, x2 x2Var) {
        this.textDelegate = e4Var;
        this.recomposeScope = interfaceC3884n3;
        this.keyboardController = x2Var;
        Boolean bool = Boolean.FALSE;
        this.hasFocus = C3886n5.e(bool, null, 2, null);
        this.minHeightForSingleLineField = C3886n5.e(l6.i.d(l6.i.j(0)), null, 2, null);
        this.layoutResultState = C3886n5.e(null, null, 2, null);
        this.handleState = C3886n5.e(t2.None, null, 2, null);
        this.showFloatingToolbar = C3886n5.e(bool, null, 2, null);
        this.showSelectionHandleStart = C3886n5.e(bool, null, 2, null);
        this.showSelectionHandleEnd = C3886n5.e(bool, null, 2, null);
        this.showCursorHandle = C3886n5.e(bool, null, 2, null);
        this.isLayoutResultStale = true;
        this.isInTouchMode = C3886n5.e(Boolean.TRUE, null, 2, null);
        this.keyboardActionRunner = new f3(x2Var);
        this.autofillHighlightOn = C3886n5.e(bool, null, 2, null);
        this.justAutofilled = C3886n5.e(bool, null, 2, null);
        this.onValueChangeOriginal = new l() { // from class: c3.j3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n3.H((TextFieldValue) obj);
            }
        };
        this.onValueChange = new l() { // from class: c3.k3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n3.G(this.f11778a, (TextFieldValue) obj);
            }
        };
        this.onImeActionPerformed = new l() { // from class: c3.l3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n3.E(this.f11787a, (t) obj);
            }
        };
        this.onImeActionPerformedWithResult = new l() { // from class: c3.m3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n3.F(this.f11849a, (t) obj));
            }
        };
        this.highlightPaint = r0.a();
        this.selectionBackgroundColor = r1.INSTANCE.h();
        z3.Companion companion = z3.INSTANCE;
        this.selectionPreviewHighlightRange = C3886n5.e(z3.b(companion.a()), null, 2, null);
        this.deletionPreviewHighlightRange = C3886n5.e(z3.b(companion.a()), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(n3 n3Var, t tVar) {
        n3Var.keyboardActionRunner.d(tVar.getValue());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(n3 n3Var, t tVar) {
        return n3Var.keyboardActionRunner.d(tVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(n3 n3Var, TextFieldValue textFieldValue) {
        String strL = textFieldValue.l();
        e eVar = n3Var.untransformedText;
        if (!s.e(strL, eVar != null ? eVar.getText() : null)) {
            n3Var.K(t2.None);
            if (n3Var.k()) {
                n3Var.O(false);
            } else {
                n3Var.I(false);
            }
        }
        z3.Companion companion = z3.INSTANCE;
        n3Var.S(companion.a());
        n3Var.J(companion.a());
        n3Var.onValueChangeOriginal.invoke(textFieldValue);
        n3Var.recomposeScope.invalidate();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(TextFieldValue textFieldValue) {
        return j0.f45804a;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final e getUntransformedText() {
        return this.untransformedText;
    }

    public final boolean B() {
        return (z3.h(u()) && z3.h(f())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getIsLayoutResultStale() {
        return this.isLayoutResultStale;
    }

    public final void I(boolean z11) {
        this.autofillHighlightOn.setValue(Boolean.valueOf(z11));
    }

    public final void J(long j11) {
        this.deletionPreviewHighlightRange.setValue(z3.b(j11));
    }

    public final void K(t2 t2Var) {
        this.handleState.setValue(t2Var);
    }

    public final void L(boolean z11) {
        this.hasFocus.setValue(Boolean.valueOf(z11));
    }

    public final void M(boolean z11) {
        this.isInTouchMode.setValue(Boolean.valueOf(z11));
    }

    public final void N(b1 b1Var) {
        this.inputSession = b1Var;
    }

    public final void O(boolean z11) {
        this.justAutofilled.setValue(Boolean.valueOf(z11));
    }

    public final void P(InterfaceC2371a0 interfaceC2371a0) {
        this._layoutCoordinates = interfaceC2371a0;
    }

    public final void Q(y5 y5Var) {
        this.layoutResultState.setValue(y5Var);
        this.isLayoutResultStale = false;
    }

    public final void R(float f11) {
        this.minHeightForSingleLineField.setValue(l6.i.d(f11));
    }

    public final void S(long j11) {
        this.selectionPreviewHighlightRange.setValue(z3.b(j11));
    }

    public final void T(boolean z11) {
        this.showCursorHandle.setValue(Boolean.valueOf(z11));
    }

    public final void U(boolean z11) {
        this.showFloatingToolbar.setValue(Boolean.valueOf(z11));
    }

    public final void V(boolean z11) {
        this.showSelectionHandleEnd.setValue(Boolean.valueOf(z11));
    }

    public final void W(boolean z11) {
        this.showSelectionHandleStart.setValue(Boolean.valueOf(z11));
    }

    public final void X(e untransformedText, e visualText, TextStyle textStyle, boolean softWrap, l6.e density, m.b fontFamilyResolver, l<? super TextFieldValue, j0> onValueChange, h3 keyboardActions, o focusManager, long selectionBackgroundColor) {
        this.onValueChangeOriginal = onValueChange;
        this.selectionBackgroundColor = selectionBackgroundColor;
        f3 f3Var = this.keyboardActionRunner;
        f3Var.f(keyboardActions);
        f3Var.e(focusManager);
        this.untransformedText = untransformedText;
        e4 e4VarC = f4.c(this.textDelegate, visualText, textStyle, density, fontFamilyResolver, softWrap, 0, 0, 0, u.n(), 448, null);
        if (this.textDelegate != e4VarC) {
            this.isLayoutResultStale = true;
        }
        this.textDelegate = e4VarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e() {
        return ((Boolean) this.autofillHighlightOn.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f() {
        return ((z3) this.deletionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t2 g() {
        return (t2) this.handleState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final o3 getHighlightPaint() {
        return this.highlightPaint;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final b1 getInputSession() {
        return this.inputSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return ((Boolean) this.justAutofilled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final x2 getKeyboardController() {
        return this.keyboardController;
    }

    public final InterfaceC2371a0 m() {
        InterfaceC2371a0 interfaceC2371a0 = this._layoutCoordinates;
        if (interfaceC2371a0 == null || !interfaceC2371a0.d()) {
            return null;
        }
        return interfaceC2371a0;
    }

    public final y5 n() {
        return this.layoutResultState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float o() {
        return ((l6.i) this.minHeightForSingleLineField.getValue()).getValue();
    }

    public final l<t, j0> p() {
        return this.onImeActionPerformed;
    }

    public final l<t, Boolean> q() {
        return this.onImeActionPerformedWithResult;
    }

    public final l<TextFieldValue, j0> r() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final c6.m getProcessor() {
        return this.processor;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getSelectionBackgroundColor() {
        return this.selectionBackgroundColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long u() {
        return ((z3) this.selectionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return ((Boolean) this.showFloatingToolbar.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x() {
        return ((Boolean) this.showSelectionHandleEnd.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y() {
        return ((Boolean) this.showSelectionHandleStart.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final e4 getTextDelegate() {
        return this.textDelegate;
    }
}
