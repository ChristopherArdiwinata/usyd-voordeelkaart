package ee0;

import android.content.Context;
import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: shareFile.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lee0/p;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "receivedFile", "", "fileName", "a", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f26263a = new p();

    private p() {
    }

    public final File a(Context context, File receivedFile, String fileName) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(receivedFile, "receivedFile");
        kotlin.jvm.internal.s.i(fileName, "fileName");
        File file = new File(context.getCacheDir(), fileName);
        try {
            FileInputStream fileInputStream = new FileInputStream(receivedFile);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    v30.a.b(fileInputStream, fileOutputStream, 0, 2, null);
                    v30.b.a(fileOutputStream, null);
                    v30.b.a(fileInputStream, null);
                    return file;
                } finally {
                }
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
