package m00;

import android.content.Context;
import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import ea.a;
import ea.b;
import ea.c;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Storage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001b"}, d2 = {"Lm00/b;", "", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "Lp00/c;", "cryptoUtils", "", "prefix", "Lp00/b;", "b", "(Lp00/c;Ljava/lang/String;)Lp00/b;", "", "buildVersion", "a", "(ILp00/c;Ljava/lang/String;)Lp00/b;", "configuration", "Ll30/j0;", "c", "(Lp00/b;I)V", "Lea/b;", "Lea/b;", "masterKeyAlias", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ea.b masterKeyAlias;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences sharedPreferences;

    public b(Context applicationContext) throws GeneralSecurityException, IOException {
        s.i(applicationContext, "applicationContext");
        ea.b bVarB = c.b(applicationContext, null, b.EnumC0365b.AES256_GCM, false, 0, false, 58, null);
        this.masterKeyAlias = bVarB;
        SharedPreferences sharedPreferencesA = ea.a.a(applicationContext, "EncryptedConfig", bVarB, a.c.AES256_SIV, a.d.AES256_GCM);
        s.h(sharedPreferencesA, "create(...)");
        this.sharedPreferences = sharedPreferencesA;
    }

    private final p00.b b(p00.c cryptoUtils, String prefix) {
        String string = this.sharedPreferences.getString("ARG_REMOTE_CONFIG", null);
        if (string != null) {
            return new p00.b(string, cryptoUtils, prefix);
        }
        return null;
    }

    public final p00.b a(int buildVersion, p00.c cryptoUtils, String prefix) {
        s.i(cryptoUtils, "cryptoUtils");
        if (buildVersion == this.sharedPreferences.getInt("ARG_LAST_VERSION", -1)) {
            return b(cryptoUtils, prefix);
        }
        this.sharedPreferences.edit().remove("ARG_REMOTE_CONFIG").apply();
        return null;
    }

    public final void c(p00.b configuration, int buildVersion) {
        s.i(configuration, "configuration");
        this.sharedPreferences.edit().putString("ARG_REMOTE_CONFIG", new Gson().toJson(configuration.f())).putInt("ARG_LAST_VERSION", buildVersion).apply();
    }
}
