package g6;

import a6.j;
import android.text.Spannable;
import androidx.emoji2.text.i;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l6.w;
import l6.y;
import x5.Placeholder;
import x5.e;
import x5.g0;

/* JADX INFO: compiled from: PlaceholderExtensions.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroid/text/Spannable;", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Ll6/e;", "density", "Ll30/j0;", "d", "(Landroid/text/Spannable;Ljava/util/List;Ll6/e;)V", "placeholder", "", "start", "end", "c", "(Landroid/text/Spannable;Lx5/f0;IILl6/e;)V", "Ll6/w;", "a", "(J)I", "getSpanUnit--R2X_6o$annotations", "(J)V", "spanUnit", "Lx5/g0;", "b", "(I)I", "getSpanVerticalAlign-do9X-Gg$annotations", "(I)V", "spanVerticalAlign", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final int a(long j11) {
        long jG = w.g(j11);
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            return 0;
        }
        return y.g(jG, companion.a()) ? 1 : 2;
    }

    private static final int b(int i11) {
        g0.Companion companion = g0.INSTANCE;
        if (g0.i(i11, companion.a())) {
            return 0;
        }
        if (g0.i(i11, companion.g())) {
            return 1;
        }
        if (g0.i(i11, companion.b())) {
            return 2;
        }
        if (g0.i(i11, companion.c())) {
            return 3;
        }
        if (g0.i(i11, companion.f())) {
            return 4;
        }
        if (g0.i(i11, companion.d())) {
            return 5;
        }
        if (g0.i(i11, companion.e())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    private static final void c(Spannable spannable, Placeholder placeholder, int i11, int i12, l6.e eVar) {
        for (Object obj : spannable.getSpans(i11, i12, i.class)) {
            spannable.removeSpan((i) obj);
        }
        d.y(spannable, new j(w.h(placeholder.getWidth()), a(placeholder.getWidth()), w.h(placeholder.getHeight()), a(placeholder.getHeight()), eVar, b(placeholder.getPlaceholderVerticalAlign())), i11, i12);
    }

    public static final void d(Spannable spannable, List<e.Range<Placeholder>> list, l6.e eVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<Placeholder> range = list.get(i11);
            c(spannable, range.a(), range.getStart(), range.getEnd(), eVar);
        }
    }
}
