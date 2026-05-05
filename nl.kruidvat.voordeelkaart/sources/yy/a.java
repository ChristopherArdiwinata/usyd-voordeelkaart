package yy;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.ovolab.aswgandalf.repository.CacheEntry;
import com.ovolab.aswgandalf.repository.f;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import v30.b;
import v30.c;
import v30.h;
import x60.d;

/* JADX INFO: compiled from: GandalfLocalDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lyy/a;", "Lcom/ovolab/aswgandalf/repository/f;", "", "<init>", "()V", "key", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/google/gson/Gson;", "gson", "Lcom/ovolab/aswgandalf/repository/a;", "d", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/ovolab/aswgandalf/repository/a;", "", "value", "Ll30/j0;", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;Lcom/google/gson/Gson;)V", "a", "Ljava/lang/String;", "gandalfDirectory", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements f<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String gandalfDirectory = "ASWGandalf/";

    private final String c(String key) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = key.getBytes(d.UTF_8);
        s.h(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        String string = new BigInteger(1, messageDigest.digest()).toString(16);
        s.h(string, "toString(...)");
        return string;
    }

    @Override // com.ovolab.aswgandalf.repository.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public CacheEntry a(Context context, String key, Gson gson) {
        s.i(context, "context");
        s.i(key, "key");
        s.i(gson, "gson");
        try {
            File file = new File(context.getFilesDir(), this.gandalfDirectory + c(key));
            if (!file.exists()) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), d.UTF_8), 8192);
            try {
                String strC = h.c(bufferedReader);
                b.a(bufferedReader, null);
                return (CacheEntry) gson.fromJson(strC, CacheEntry.class);
            } finally {
            }
        } catch (JsonParseException e11) {
            e11.printStackTrace();
            return null;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    @Override // com.ovolab.aswgandalf.repository.f
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void b(Context context, String key, Object value, Gson gson) throws IOException {
        s.i(context, "context");
        s.i(key, "key");
        s.i(value, "value");
        s.i(gson, "gson");
        String json = gson.toJson(value);
        File file = new File(context.getFilesDir(), this.gandalfDirectory + c(key));
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        file.createNewFile();
        s.f(json);
        c.d(file, json, null, 2, null);
    }
}
