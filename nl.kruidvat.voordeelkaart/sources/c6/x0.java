package c6;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.adyen.threeds2.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.k3;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001-B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 JM\u0010+\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\u0004\u0012\u00020\u00100%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010\u0014J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u0014J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0014J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010\u0014J!\u00103\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010!2\u0006\u00102\u001a\u00020!H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0017¢\u0006\u0004\b7\u00108JK\u0010B\u001a\u00020\u00102\u0006\u00109\u001a\u00020!2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00100%2\u0006\u0010@\u001a\u0002052\u0006\u0010A\u001a\u000205H\u0016¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010HR\u0016\u0010J\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010IR(\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010KR\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010KR$\u0010O\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b/\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010PR\"\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000e0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lc6/x0;", "Lc6/m0;", "Landroid/view/View;", "view", "Lh5/h;", "rootPositionCalculator", "Lc6/w;", "inputMethodManager", "Ljava/util/concurrent/Executor;", "inputCommandProcessorExecutor", "<init>", "(Landroid/view/View;Lh5/h;Lc6/w;Ljava/util/concurrent/Executor;)V", "positionCalculator", "(Landroid/view/View;Lh5/h;)V", "Lc6/x0$a;", "command", "Ll30/j0;", "v", "(Lc6/x0$a;)V", "s", "()V", "u", "", "visible", "x", "(Z)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "o", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "r", "()Z", "Lc6/t0;", "value", "Lc6/u;", "imeOptions", "Lkotlin/Function1;", "", "Lc6/j;", "onEditCommand", "Lc6/t;", "onImeActionPerformed", "c", "(Lc6/t0;Lc6/u;Lz30/l;Lz30/l;)V", "a", "d", "g", "e", "oldValue", "newValue", "f", "(Lc6/t0;Lc6/t0;)V", "Lu4/g;", "rect", "b", "(Lu4/g;)V", "textFieldValue", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "Lv4/k3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "h", "(Lc6/t0;Lc6/i0;Lx5/s3;Lz30/l;Lu4/g;Lu4/g;)V", "Landroid/view/View;", "q", "()Landroid/view/View;", "Lc6/w;", "Ljava/util/concurrent/Executor;", "Z", "editorHasFocus", "Lz30/l;", "Lc6/t0;", "getState$ui", "()Lc6/t0;", "state", "Lc6/u;", "", "Ljava/lang/ref/WeakReference;", "Lc6/n0;", "i", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "j", "Ll30/m;", "p", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "k", "Landroid/graphics/Rect;", "focusedRect", "Lc6/f;", "l", "Lc6/f;", "cursorAnchorInfoController", "Lb4/c;", "m", "Lb4/c;", "textInputCommandQueue", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "frameCallback", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class x0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final w inputMethodManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Executor inputCommandProcessorExecutor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean editorHasFocus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super List<? extends j>, l30.j0> onEditCommand;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super t, l30.j0> onImeActionPerformed;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue state;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ImeOptions imeOptions;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<WeakReference<n0>> ics;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m baseInputConnection;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Rect focusedRect;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c6.f cursorAnchorInfoController;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b4.c<a> textInputCommandQueue;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Runnable frameCallback;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lc6/x0$a;", "", "<init>", "(Ljava/lang/String;I)V", "StartInput", "StopInput", "ShowKeyboard", "HideKeyboard", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a StartInput = new a("StartInput", 0);
        public static final a StopInput = new a("StopInput", 1);
        public static final a ShowKeyboard = new a("ShowKeyboard", 2);
        public static final a HideKeyboard = new a("HideKeyboard", 3);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{StartInput, StopInput, ShowKeyboard, HideKeyboard};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12451a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12451a = iArr;
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/inputmethod/BaseInputConnection;", "a", "()Landroid/view/inputmethod/BaseInputConnection;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<BaseInputConnection> {
        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(x0.this.getView(), false);
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"c6/x0$d", "Lc6/v;", "", "Lc6/j;", "editCommands", "Ll30/j0;", "d", "(Ljava/util/List;)V", "Lc6/t;", "imeAction", "c", "(I)V", "Landroid/view/KeyEvent;", "event", "a", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Lc6/n0;", "inputConnection", "e", "(Lc6/n0;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements v {
        d() {
        }

        @Override // c6.v
        public void a(KeyEvent event) {
            x0.this.p().sendKeyEvent(event);
        }

        @Override // c6.v
        public void b(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
            x0.this.cursorAnchorInfoController.b(immediate, monitor, includeInsertionMarker, includeCharacterBounds, includeEditorBounds, includeLineBounds);
        }

        @Override // c6.v
        public void c(int imeAction) {
            x0.this.onImeActionPerformed.invoke(t.j(imeAction));
        }

        @Override // c6.v
        public void d(List<? extends j> editCommands) {
            x0.this.onEditCommand.invoke(editCommands);
        }

        @Override // c6.v
        public void e(n0 inputConnection) {
            int size = x0.this.ics.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (kotlin.jvm.internal.s.e(((WeakReference) x0.this.ics.get(i11)).get(), inputConnection)) {
                    x0.this.ics.remove(i11);
                    return;
                }
            }
        }
    }

    public x0(View view, h5.h hVar, w wVar, Executor executor) {
        this.view = view;
        this.inputMethodManager = wVar;
        this.inputCommandProcessorExecutor = executor;
        this.onEditCommand = e.f12454b;
        this.onImeActionPerformed = f.f12455b;
        this.state = new TextFieldValue("", z3.INSTANCE.a(), (z3) null, 4, (DefaultConstructorMarker) null);
        this.imeOptions = ImeOptions.INSTANCE.a();
        this.ics = new ArrayList();
        this.baseInputConnection = l30.n.a(l30.q.NONE, new c());
        this.cursorAnchorInfoController = new c6.f(hVar, wVar);
        this.textInputCommandQueue = new b4.c<>(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection p() {
        return (BaseInputConnection) this.baseInputConnection.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s() {
        View viewFindFocus;
        if (!this.view.isFocused() && (viewFindFocus = this.view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
            this.textInputCommandQueue.h();
            return;
        }
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        kotlin.jvm.internal.n0 n0Var2 = new kotlin.jvm.internal.n0();
        b4.c<a> cVar = this.textInputCommandQueue;
        a[] aVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            t(aVarArr[i11], n0Var, n0Var2);
        }
        this.textInputCommandQueue.h();
        if (kotlin.jvm.internal.s.e(n0Var.f45123a, Boolean.TRUE)) {
            u();
        }
        Boolean bool = (Boolean) n0Var2.f45123a;
        if (bool != null) {
            x(bool.booleanValue());
        }
        if (kotlin.jvm.internal.s.e(n0Var.f45123a, Boolean.FALSE)) {
            u();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    private static final void t(a aVar, kotlin.jvm.internal.n0<Boolean> n0Var, kotlin.jvm.internal.n0<Boolean> n0Var2) {
        int i11 = b.f12451a[aVar.ordinal()];
        if (i11 == 1) {
            ?? r32 = Boolean.TRUE;
            n0Var.f45123a = r32;
            n0Var2.f45123a = r32;
        } else if (i11 == 2) {
            ?? r33 = Boolean.FALSE;
            n0Var.f45123a = r33;
            n0Var2.f45123a = r33;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (kotlin.jvm.internal.s.e(n0Var.f45123a, Boolean.FALSE)) {
                return;
            }
            n0Var2.f45123a = Boolean.valueOf(aVar == a.ShowKeyboard);
        }
    }

    private final void u() {
        this.inputMethodManager.g();
    }

    private final void v(a command) {
        this.textInputCommandQueue.b(command);
        if (this.frameCallback == null) {
            Runnable runnable = new Runnable() { // from class: c6.w0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.w(this.f12432a);
                }
            };
            this.inputCommandProcessorExecutor.execute(runnable);
            this.frameCallback = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(x0 x0Var) {
        x0Var.frameCallback = null;
        x0Var.s();
    }

    private final void x(boolean visible) {
        if (visible) {
            this.inputMethodManager.h();
        } else {
            this.inputMethodManager.i();
        }
    }

    @Override // c6.m0
    public void a() {
        v(a.StartInput);
    }

    @Override // c6.m0
    @l30.e
    public void b(u4.g rect) {
        Rect rect2;
        this.focusedRect = new Rect(b40.a.e(rect.getLeft()), b40.a.e(rect.getTop()), b40.a.e(rect.getRight()), b40.a.e(rect.getBottom()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    @Override // c6.m0
    public void c(TextFieldValue value, ImeOptions imeOptions, z30.l<? super List<? extends j>, l30.j0> onEditCommand, z30.l<? super t, l30.j0> onImeActionPerformed) {
        this.editorHasFocus = true;
        this.state = value;
        this.imeOptions = imeOptions;
        this.onEditCommand = onEditCommand;
        this.onImeActionPerformed = onImeActionPerformed;
        v(a.StartInput);
    }

    @Override // c6.m0
    public void d() {
        this.editorHasFocus = false;
        this.onEditCommand = g.f12456b;
        this.onImeActionPerformed = h.f12457b;
        this.focusedRect = null;
        v(a.StopInput);
    }

    @Override // c6.m0
    public void e() {
        v(a.HideKeyboard);
    }

    @Override // c6.m0
    public void f(TextFieldValue oldValue, TextFieldValue newValue) {
        boolean z11 = (z3.g(this.state.getSelection(), newValue.getSelection()) && kotlin.jvm.internal.s.e(this.state.getComposition(), newValue.getComposition())) ? false : true;
        this.state = newValue;
        int size = this.ics.size();
        for (int i11 = 0; i11 < size; i11++) {
            n0 n0Var = this.ics.get(i11).get();
            if (n0Var != null) {
                n0Var.f(newValue);
            }
        }
        this.cursorAnchorInfoController.a();
        if (kotlin.jvm.internal.s.e(oldValue, newValue)) {
            if (z11) {
                w wVar = this.inputMethodManager;
                int iL = z3.l(newValue.getSelection());
                int iK = z3.k(newValue.getSelection());
                z3 composition = this.state.getComposition();
                int iL2 = composition != null ? z3.l(composition.getPackedValue()) : -1;
                z3 composition2 = this.state.getComposition();
                wVar.f(iL, iK, iL2, composition2 != null ? z3.k(composition2.getPackedValue()) : -1);
                return;
            }
            return;
        }
        if (oldValue != null && (!kotlin.jvm.internal.s.e(oldValue.l(), newValue.l()) || (z3.g(oldValue.getSelection(), newValue.getSelection()) && !kotlin.jvm.internal.s.e(oldValue.getComposition(), newValue.getComposition())))) {
            u();
            return;
        }
        int size2 = this.ics.size();
        for (int i12 = 0; i12 < size2; i12++) {
            n0 n0Var2 = this.ics.get(i12).get();
            if (n0Var2 != null) {
                n0Var2.g(this.state, this.inputMethodManager);
            }
        }
    }

    @Override // c6.m0
    public void g() {
        v(a.ShowKeyboard);
    }

    @Override // c6.m0
    public void h(TextFieldValue textFieldValue, i0 offsetMapping, TextLayoutResult textLayoutResult, z30.l<? super k3, l30.j0> textFieldToRootTransform, u4.g innerTextFieldBounds, u4.g decorationBoxBounds) {
        this.cursorAnchorInfoController.d(textFieldValue, offsetMapping, textLayoutResult, textFieldToRootTransform, innerTextFieldBounds, decorationBoxBounds);
    }

    public final InputConnection o(EditorInfo outAttrs) {
        if (!this.editorHasFocus) {
            return null;
        }
        a1.h(outAttrs, this.imeOptions, this.state);
        a1.i(outAttrs);
        n0 n0Var = new n0(this.state, new d(), this.imeOptions.getAutoCorrect());
        this.ics.add(new WeakReference<>(n0Var));
        return n0Var;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getEditorHasFocus() {
        return this.editorHasFocus;
    }

    public /* synthetic */ x0(View view, h5.h hVar, w wVar, Executor executor, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, hVar, wVar, (i11 & 8) != 0 ? a1.d(Choreographer.getInstance()) : executor);
    }

    public x0(View view, h5.h hVar) {
        this(view, hVar, new x(view), null, 8, null);
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lc6/j;", "it", "Ll30/j0;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<List<? extends j>, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f12454b = new e();

        e() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(List<? extends j> list) {
            a(list);
            return l30.j0.f45804a;
        }

        public final void a(List<? extends j> list) {
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc6/t;", "it", "Ll30/j0;", "a", "(I)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<t, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f12455b = new f();

        f() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(t tVar) {
            a(tVar.getValue());
            return l30.j0.f45804a;
        }

        public final void a(int i11) {
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lc6/j;", "it", "Ll30/j0;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<List<? extends j>, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f12456b = new g();

        g() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(List<? extends j> list) {
            a(list);
            return l30.j0.f45804a;
        }

        public final void a(List<? extends j> list) {
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc6/t;", "it", "Ll30/j0;", "a", "(I)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<t, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f12457b = new h();

        h() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(t tVar) {
            a(tVar.getValue());
            return l30.j0.f45804a;
        }

        public final void a(int i11) {
        }
    }
}
