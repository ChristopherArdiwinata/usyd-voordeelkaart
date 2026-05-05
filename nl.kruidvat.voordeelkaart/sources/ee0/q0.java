package ee0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.adyen.threeds2.R;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: shareFile.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljava/io/File;", "file", "Landroid/content/Context;", "context", "Ll30/j0;", "a", "(Ljava/io/File;Landroid/content/Context;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {
    public static final void a(File file, Context context) {
        kotlin.jvm.internal.s.i(file, "file");
        kotlin.jvm.internal.s.i(context, "context");
        File fileA = p.f26263a.a(context, file, "receipt_" + file.getName());
        if (fileA == null) {
            return;
        }
        Uri uriH = FileProvider.h(context, context.getPackageName() + ".provider", fileA);
        kotlin.jvm.internal.s.h(uriH, "getUriForFile(...)");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.STREAM", uriH);
        intent.addFlags(1);
        context.startActivity(Intent.createChooser(intent, "Share File"));
    }
}
