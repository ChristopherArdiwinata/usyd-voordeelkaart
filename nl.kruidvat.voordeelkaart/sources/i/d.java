package i;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import f.x;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f35758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f35759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f35761d;

    public d(@NonNull Context context, @NonNull String str) {
        this.f35761d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f35758a = sharedPreferences;
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f35760c = true;
            this.f35759b = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }

    @NonNull
    public SharedPreferences a() {
        return this.f35760c ? this.f35759b : this.f35758a;
    }

    public d(@NonNull Context context, @NonNull String str, boolean z11) {
        this.f35761d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f35758a = sharedPreferences;
        if (z11 && x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f35760c = z11;
            this.f35759b = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }
}
