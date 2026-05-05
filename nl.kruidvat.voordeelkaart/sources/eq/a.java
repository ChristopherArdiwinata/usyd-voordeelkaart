package eq;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kq.q;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f26697c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f26698d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f26699a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f26700b;

    a(Context context) {
        this.f26700b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @NonNull
    public static a a(@NonNull Context context) {
        q.l(context);
        Lock lock = f26697c;
        lock.lock();
        try {
            if (f26698d == null) {
                f26698d = new a(context.getApplicationContext());
            }
            a aVar = f26698d;
            lock.unlock();
            return aVar;
        } catch (Throwable th2) {
            f26697c.unlock();
            throw th2;
        }
    }

    private static final String d(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(":");
        sb2.append(str2);
        return sb2.toString();
    }

    public GoogleSignInAccount b() {
        String strC;
        String strC2 = c("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strC2) && (strC = c(d("googleSignInAccount", strC2))) != null) {
            try {
                return GoogleSignInAccount.J(strC);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    protected final String c(@NonNull String str) {
        this.f26699a.lock();
        try {
            return this.f26700b.getString(str, null);
        } finally {
            this.f26699a.unlock();
        }
    }
}
