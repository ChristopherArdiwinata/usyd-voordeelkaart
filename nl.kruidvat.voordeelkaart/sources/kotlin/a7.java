package kotlin;

import c6.TransformedText;
import c6.e1;
import c6.i0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: ValidatingOffsetMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lc6/e1;", "Lx5/e;", "text", "Lc6/c1;", "c", "(Lc6/e1;Lx5/e;)Lc6/c1;", "", "originalLength", "limit", "Ll30/j0;", "e", "(Lc6/c1;II)V", "originalOffset", "offset", "h", "(III)V", "transformedOffset", "transformedLength", "g", "Lc6/i0;", "a", "Lc6/i0;", "d", "()Lc6/i0;", "ValidatingEmptyOffsetMappingIdentity", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i0 f11546a = new z6(i0.INSTANCE.a(), 0, 0);

    public static final TransformedText c(e1 e1Var, e eVar) {
        TransformedText transformedTextA = e1Var.a(eVar);
        f(transformedTextA, eVar.length(), 0, 2, null);
        return new TransformedText(transformedTextA.getText(), new z6(transformedTextA.getOffsetMapping(), eVar.length(), transformedTextA.getText().length()));
    }

    public static final i0 d() {
        return f11546a;
    }

    public static final void e(TransformedText transformedText, int i11, int i12) {
        int length = transformedText.getText().length();
        int iMin = Math.min(i11, i12);
        for (int i13 = 0; i13 < iMin; i13++) {
            g(transformedText.getOffsetMapping().b(i13), length, i13);
        }
        g(transformedText.getOffsetMapping().b(i11), length, i11);
        int iMin2 = Math.min(length, i12);
        for (int i14 = 0; i14 < iMin2; i14++) {
            h(transformedText.getOffsetMapping().a(i14), i11, i14);
        }
        h(transformedText.getOffsetMapping().a(length), i11, length);
    }

    public static /* synthetic */ void f(TransformedText transformedText, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 100;
        }
        e(transformedText, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(int i11, int i12, int i13) {
        boolean z11 = false;
        if (i11 >= 0 && i11 <= i12) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        s2.e.c("OffsetMapping.originalToTransformed returned invalid mapping: " + i13 + " -> " + i11 + " is not in range of transformed text [0, " + i12 + ']');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(int i11, int i12, int i13) {
        boolean z11 = false;
        if (i11 >= 0 && i11 <= i12) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        s2.e.c("OffsetMapping.transformedToOriginal returned invalid mapping: " + i13 + " -> " + i11 + " is not in range of original text [0, " + i12 + ']');
    }
}
