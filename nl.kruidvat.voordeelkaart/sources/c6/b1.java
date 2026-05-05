package c6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.k3;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: TextInputService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u0006&"}, d2 = {"Lc6/b1;", "", "Lc6/v0;", "textInputService", "Lc6/m0;", "platformTextInputService", "<init>", "(Lc6/v0;Lc6/m0;)V", "Ll30/j0;", "a", "()V", "Lu4/g;", "rect", "", "c", "(Lu4/g;)Z", "Lc6/t0;", "textFieldValue", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "Lkotlin/Function1;", "Lv4/k3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "e", "(Lc6/t0;Lc6/i0;Lx5/s3;Lz30/l;Lu4/g;Lu4/g;)Z", "oldValue", "newValue", "d", "(Lc6/t0;Lc6/t0;)Z", "Lc6/v0;", "b", "Lc6/m0;", "()Z", "isOpen", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v0 textInputService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m0 platformTextInputService;

    public b1(v0 v0Var, m0 m0Var) {
        this.textInputService = v0Var;
        this.platformTextInputService = m0Var;
    }

    public final void a() {
        this.textInputService.g(this);
    }

    public final boolean b() {
        return kotlin.jvm.internal.s.e(this.textInputService.a(), this);
    }

    public final boolean c(u4.g rect) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.b(rect);
        }
        return zB;
    }

    public final boolean d(TextFieldValue oldValue, TextFieldValue newValue) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.f(oldValue, newValue);
        }
        return zB;
    }

    public final boolean e(TextFieldValue textFieldValue, i0 offsetMapping, TextLayoutResult textLayoutResult, z30.l<? super k3, l30.j0> textFieldToRootTransform, u4.g innerTextFieldBounds, u4.g decorationBoxBounds) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.h(textFieldValue, offsetMapping, textLayoutResult, textFieldToRootTransform, innerTextFieldBounds, decorationBoxBounds);
        }
        return zB;
    }
}
