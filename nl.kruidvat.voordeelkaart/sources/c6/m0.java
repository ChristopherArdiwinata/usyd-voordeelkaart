package c6;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import v4.k3;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: TextInputService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001JM\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0010J!\u0010\u0016\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010%\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006'À\u0006\u0001"}, d2 = {"Lc6/m0;", "", "Lc6/t0;", "value", "Lc6/u;", "imeOptions", "Lkotlin/Function1;", "", "Lc6/j;", "Ll30/j0;", "onEditCommand", "Lc6/t;", "onImeActionPerformed", "c", "(Lc6/t0;Lc6/u;Lz30/l;Lz30/l;)V", "a", "()V", "d", "g", "e", "oldValue", "newValue", "f", "(Lc6/t0;Lc6/t0;)V", "Lu4/g;", "rect", "b", "(Lu4/g;)V", "textFieldValue", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "Lv4/k3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "h", "(Lc6/t0;Lc6/i0;Lx5/s3;Lz30/l;Lu4/g;Lu4/g;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public interface m0 {
    void c(TextFieldValue value, ImeOptions imeOptions, z30.l<? super List<? extends j>, l30.j0> onEditCommand, z30.l<? super t, l30.j0> onImeActionPerformed);

    void d();

    void e();

    void f(TextFieldValue oldValue, TextFieldValue newValue);

    void g();

    default void a() {
    }

    default void b(u4.g rect) {
    }

    default void h(TextFieldValue textFieldValue, i0 offsetMapping, TextLayoutResult textLayoutResult, z30.l<? super k3, l30.j0> textFieldToRootTransform, u4.g innerTextFieldBounds, u4.g decorationBoxBounds) {
    }
}
