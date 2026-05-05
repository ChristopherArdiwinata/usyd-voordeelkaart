package s2;

import android.content.ClipData;
import android.content.ClipDescription;
import androidx.compose.ui.platform.y0;
import androidx.compose.ui.platform.z0;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ls2/a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/y0;", "clipEntry", "Lx5/e;", "b", "(Landroidx/compose/ui/platform/y0;)Lx5/e;", "annotatedString", "c", "(Lx5/e;)Landroidx/compose/ui/platform/y0;", "Landroidx/compose/ui/platform/z0;", "clipboard", "", "a", "(Landroidx/compose/ui/platform/z0;)Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f67015a = new a();

    private a() {
    }

    public static final boolean a(z0 clipboard) {
        ClipDescription primaryClipDescription = clipboard.c().getPrimaryClipDescription();
        return primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*");
    }

    public static final x5.e b(y0 clipEntry) {
        CharSequence text;
        ClipData.Item itemAt = clipEntry.getClipData().getItemAt(0);
        if (itemAt == null || (text = itemAt.getText()) == null) {
            return null;
        }
        return b.a(text);
    }

    public static final y0 c(x5.e annotatedString) {
        if (annotatedString == null) {
            return null;
        }
        return new y0(ClipData.newPlainText("plain text", b.b(annotatedString)));
    }
}
