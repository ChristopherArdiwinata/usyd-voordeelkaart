package m3;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.o2;
import c6.ImeOptions;
import c6.TextFieldValue;
import com.adyen.threeds2.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.n3;
import m3.k1;
import o3.g2;
import v4.k3;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJU\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J5\u0010/\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010J\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bT\u0010UR$\u0010]\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010_¨\u0006a"}, d2 = {"Lm3/p1;", "Landroidx/compose/ui/platform/o2;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Lv4/k3;", "Ll30/j0;", "localToScreen", "Lm3/c1;", "inputMethodManager", "<init>", "(Landroid/view/View;Lz30/l;Lm3/c1;)V", "p", "()V", "Lc6/t0;", "value", "Lm3/k1$a;", "textInputNode", "Lc6/u;", "imeOptions", "", "Lc6/j;", "onEditCommand", "Lc6/t;", "onImeActionPerformed", "q", "(Lc6/t0;Lm3/k1$a;Lc6/u;Lz30/l;Lz30/l;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttributes", "Lm3/s1;", "k", "(Landroid/view/inputmethod/EditorInfo;)Lm3/s1;", "oldValue", "newValue", "r", "(Lc6/t0;Lc6/t0;)V", "Lu4/g;", "rect", "m", "(Lu4/g;)V", "textFieldValue", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "innerTextFieldBounds", "decorationBoxBounds", "s", "(Lc6/t0;Lc6/i0;Lx5/s3;Lu4/g;Lu4/g;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Lm3/c1;", "c", "Lz30/l;", "d", "Lc3/n3;", "e", "Lc3/n3;", "legacyTextFieldState", "Lo3/g2;", "f", "Lo3/g2;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/h3;", "g", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "h", "Lc6/t0;", "getState", "()Lc6/t0;", "state", "i", "Lc6/u;", "", "Ljava/lang/ref/WeakReference;", "j", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "Ll30/m;", "l", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "getFocusedRect$foundation", "()Landroid/graphics/Rect;", "setFocusedRect$foundation", "(Landroid/graphics/Rect;)V", "focusedRect", "Lm3/j1;", "Lm3/j1;", "cursorAnchorInfoController", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1 implements o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c1 inputMethodManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private n3 legacyTextFieldState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g2 textFieldSelectionManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h3 viewConfiguration;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Rect focusedRect;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final j1 cursorAnchorInfoController;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super List<? extends c6.j>, l30.j0> onEditCommand = new z30.l() { // from class: m3.m1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return p1.n((List) obj);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super c6.t, l30.j0> onImeActionPerformed = new z30.l() { // from class: m3.n1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return p1.o((c6.t) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue state = new TextFieldValue("", z3.INSTANCE.a(), (z3) null, 4, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImeOptions imeOptions = ImeOptions.INSTANCE.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private List<WeakReference<s1>> ics = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m baseInputConnection = l30.n.a(l30.q.NONE, new z30.a() { // from class: m3.o1
        @Override // z30.a
        public final Object invoke() {
            return p1.j(this.f49089a);
        }
    });

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"m3/p1$a", "Lm3/b1;", "", "Lc6/j;", "editCommands", "Ll30/j0;", "d", "(Ljava/util/List;)V", "Lc6/t;", "imeAction", "c", "(I)V", "Landroid/view/KeyEvent;", "event", "a", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Lm3/s1;", "inputConnection", "e", "(Lm3/s1;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b1 {
        a() {
        }

        @Override // m3.b1
        public void a(KeyEvent event) {
            p1.this.l().sendKeyEvent(event);
        }

        @Override // m3.b1
        public void b(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
            p1.this.cursorAnchorInfoController.b(immediate, monitor, includeInsertionMarker, includeCharacterBounds, includeEditorBounds, includeLineBounds);
        }

        @Override // m3.b1
        public void c(int imeAction) {
            p1.this.onImeActionPerformed.invoke(c6.t.j(imeAction));
        }

        @Override // m3.b1
        public void d(List<? extends c6.j> editCommands) {
            p1.this.onEditCommand.invoke(editCommands);
        }

        @Override // m3.b1
        public void e(s1 inputConnection) {
            int size = p1.this.ics.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (kotlin.jvm.internal.s.e(((WeakReference) p1.this.ics.get(i11)).get(), inputConnection)) {
                    p1.this.ics.remove(i11);
                    return;
                }
            }
        }
    }

    public p1(View view, z30.l<? super k3, l30.j0> lVar, c1 c1Var) {
        this.view = view;
        this.inputMethodManager = c1Var;
        this.cursorAnchorInfoController = new j1(lVar, c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseInputConnection j(p1 p1Var) {
        return new BaseInputConnection(p1Var.view, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection l() {
        return (BaseInputConnection) this.baseInputConnection.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(List list) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(c6.t tVar) {
        return l30.j0.f45804a;
    }

    private final void p() {
        this.inputMethodManager.g();
    }

    @Override // androidx.compose.ui.platform.o2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s1 a(EditorInfo outAttributes) {
        i0.c(outAttributes, this.state.l(), this.state.getSelection(), this.imeOptions, null, 8, null);
        l1.d(outAttributes);
        s1 s1Var = new s1(this.state, new a(), this.imeOptions.getAutoCorrect(), this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
        this.ics.add(new WeakReference<>(s1Var));
        return s1Var;
    }

    public final void m(u4.g rect) {
        Rect rect2;
        this.focusedRect = new Rect(b40.a.e(rect.getLeft()), b40.a.e(rect.getTop()), b40.a.e(rect.getRight()), b40.a.e(rect.getBottom()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    public final void q(TextFieldValue value, k1.a textInputNode, ImeOptions imeOptions, z30.l<? super List<? extends c6.j>, l30.j0> onEditCommand, z30.l<? super c6.t, l30.j0> onImeActionPerformed) {
        this.state = value;
        this.imeOptions = imeOptions;
        this.onEditCommand = onEditCommand;
        this.onImeActionPerformed = onImeActionPerformed;
        this.legacyTextFieldState = textInputNode != null ? textInputNode.getLegacyTextFieldState() : null;
        this.textFieldSelectionManager = textInputNode != null ? textInputNode.getTextFieldSelectionManager() : null;
        this.viewConfiguration = textInputNode != null ? textInputNode.getViewConfiguration() : null;
    }

    public final void r(TextFieldValue oldValue, TextFieldValue newValue) {
        boolean z11 = (z3.g(this.state.getSelection(), newValue.getSelection()) && kotlin.jvm.internal.s.e(this.state.getComposition(), newValue.getComposition())) ? false : true;
        this.state = newValue;
        int size = this.ics.size();
        for (int i11 = 0; i11 < size; i11++) {
            s1 s1Var = this.ics.get(i11).get();
            if (s1Var != null) {
                s1Var.h(newValue);
            }
        }
        this.cursorAnchorInfoController.a();
        if (kotlin.jvm.internal.s.e(oldValue, newValue)) {
            if (z11) {
                c1 c1Var = this.inputMethodManager;
                int iL = z3.l(newValue.getSelection());
                int iK = z3.k(newValue.getSelection());
                z3 composition = this.state.getComposition();
                int iL2 = composition != null ? z3.l(composition.getPackedValue()) : -1;
                z3 composition2 = this.state.getComposition();
                c1Var.f(iL, iK, iL2, composition2 != null ? z3.k(composition2.getPackedValue()) : -1);
                return;
            }
            return;
        }
        if (oldValue != null && (!kotlin.jvm.internal.s.e(oldValue.l(), newValue.l()) || (z3.g(oldValue.getSelection(), newValue.getSelection()) && !kotlin.jvm.internal.s.e(oldValue.getComposition(), newValue.getComposition())))) {
            p();
            return;
        }
        int size2 = this.ics.size();
        for (int i12 = 0; i12 < size2; i12++) {
            s1 s1Var2 = this.ics.get(i12).get();
            if (s1Var2 != null) {
                s1Var2.i(this.state, this.inputMethodManager);
            }
        }
    }

    public final void s(TextFieldValue textFieldValue, c6.i0 offsetMapping, TextLayoutResult textLayoutResult, u4.g innerTextFieldBounds, u4.g decorationBoxBounds) {
        this.cursorAnchorInfoController.d(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
    }
}
