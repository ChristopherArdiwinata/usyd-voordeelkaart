package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import q8.TextStyle;

/* JADX INFO: compiled from: Emittables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ld8/q;", "Ld8/k;", "<init>", "()V", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "text", "Lq8/i;", "b", "Lq8/i;", "()Lq8/i;", "g", "(Lq8/i;)V", "style", "", "I", "()I", "f", "(I)V", "maxLines", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class q implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String text = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxLines = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final void f(int i11) {
        this.maxLines = i11;
    }

    public final void g(TextStyle textStyle) {
        this.style = textStyle;
    }

    public final void h(String str) {
        this.text = str;
    }
}
