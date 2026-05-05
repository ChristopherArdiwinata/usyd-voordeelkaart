package s2;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.platform.y0;
import androidx.compose.ui.platform.z0;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import x5.SpanStyle;
import x5.e;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/y0;", "Lx5/e;", "e", "(Landroidx/compose/ui/platform/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lx5/e;)Landroidx/compose/ui/platform/y0;", "Landroidx/compose/ui/platform/z0;", "", "c", "(Landroidx/compose/ui/platform/z0;)Z", "d", "", "b", "(Lx5/e;)Ljava/lang/CharSequence;", "a", "(Ljava/lang/CharSequence;)Lx5/e;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final x5.e a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new x5.e(charSequence.toString(), null, 2, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i11 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int iR0 = n.r0(annotationArr);
        if (iR0 >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i11];
                if (s.e(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new e.Range(new c(annotation.getValue()).k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i11 == iR0) {
                    break;
                }
                i11++;
            }
        }
        return new x5.e(charSequence.toString(), arrayList, null, 4, null);
    }

    public static final CharSequence b(x5.e eVar) {
        if (eVar.g().isEmpty()) {
            return eVar.getText();
        }
        SpannableString spannableString = new SpannableString(eVar.getText());
        d dVar = new d();
        List<e.Range<SpanStyle>> listG = eVar.g();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<SpanStyle> range = listG.get(i11);
            SpanStyle spanStyleA = range.a();
            int start = range.getStart();
            int end = range.getEnd();
            dVar.q();
            dVar.i(spanStyleA);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", dVar.p()), start, end, 33);
        }
        return spannableString;
    }

    public static final boolean c(z0 z0Var) {
        return true;
    }

    public static final boolean d(z0 z0Var) {
        return true;
    }

    public static final Object e(y0 y0Var, Continuation<? super x5.e> continuation) {
        return a.b(y0Var);
    }

    public static final y0 f(x5.e eVar) {
        return a.c(eVar);
    }
}
