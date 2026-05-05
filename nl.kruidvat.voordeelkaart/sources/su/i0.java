package su;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import su.j0;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 implements j0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f69503g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f69504h = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f69505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f69506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zv.e f69508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f69509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j0.a f69510f;

    public i0(Context context, String str, zv.e eVar, d0 d0Var) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f69506b = context;
        this.f69507c = str;
        this.f69508d = eVar;
        this.f69509e = d0Var;
        this.f69505a = new k0();
    }

    @NonNull
    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        pu.g.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    @NonNull
    private static String e(@NonNull String str) {
        return f69503g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(f69504h, "");
    }

    private boolean n() {
        j0.a aVar = this.f69510f;
        if (aVar != null) {
            return aVar.e() == null && this.f69509e.d();
        }
        return true;
    }

    @Override // su.j0
    @NonNull
    public synchronized j0.a a() {
        if (!n()) {
            return this.f69510f;
        }
        pu.g.f().i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesQ = i.q(this.f69506b);
        String string = sharedPreferencesQ.getString("firebase.installation.id", null);
        pu.g.f().i("Cached Firebase Installation ID: " + string);
        if (this.f69509e.d()) {
            FirebaseInstallationId firebaseInstallationIdD = d(false);
            pu.g.f().i("Fetched Firebase Installation ID: " + firebaseInstallationIdD.getFid());
            if (firebaseInstallationIdD.getFid() == null) {
                firebaseInstallationIdD = new FirebaseInstallationId(string == null ? c() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdD.getFid(), string)) {
                this.f69510f = j0.a.a(l(sharedPreferencesQ), firebaseInstallationIdD);
            } else {
                this.f69510f = j0.a.a(b(firebaseInstallationIdD.getFid(), sharedPreferencesQ), firebaseInstallationIdD);
            }
        } else if (k(string)) {
            this.f69510f = j0.a.b(l(sharedPreferencesQ));
        } else {
            this.f69510f = j0.a.b(b(c(), sharedPreferencesQ));
        }
        pu.g.f().i("Install IDs: " + this.f69510f);
        return this.f69510f;
    }

    @NonNull
    public FirebaseInstallationId d(boolean z11) {
        String strB;
        tu.i.e();
        String str = null;
        if (z11) {
            try {
                strB = ((com.google.firebase.installations.f) sr.m.b(this.f69508d.a(false), 10000L, TimeUnit.MILLISECONDS)).b();
            } catch (Exception e11) {
                pu.g.f().l("Error getting Firebase authentication token.", e11);
                strB = null;
            }
        } else {
            strB = null;
        }
        try {
            str = (String) sr.m.b(this.f69508d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e12) {
            pu.g.f().l("Error getting Firebase installation id.", e12);
        }
        return new FirebaseInstallationId(str, strB);
    }

    public String f() {
        return this.f69507c;
    }

    public String g() {
        return this.f69505a.a(this.f69506b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
