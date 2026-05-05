package qt;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;
import jt.q;
import wt.c0;
import wt.t;
import xt.k;

/* JADX INFO: compiled from: SharedPrefKeysetWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences.Editor f63777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f63778b;

    public d(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f63778b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f63777a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f63777a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // jt.q
    public void a(c0 c0Var) throws IOException {
        if (!this.f63777a.putString(this.f63778b, k.b(c0Var.toByteArray())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // jt.q
    public void b(t tVar) throws IOException {
        if (!this.f63777a.putString(this.f63778b, k.b(tVar.toByteArray())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
