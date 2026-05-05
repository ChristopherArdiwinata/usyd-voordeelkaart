package rx;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final mu.c<?> f66409b = mu.c.c(n.class).b(mu.q.k(i.class)).b(mu.q.k(Context.class)).f(new mu.g() { // from class: rx.f0
        @Override // mu.g
        public final Object a(mu.d dVar) {
            return new n((Context) dVar.a(Context.class));
        }
    }).d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final Context f66410a;

    public n(@NonNull Context context) {
        this.f66410a = context;
    }

    @NonNull
    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    @NonNull
    protected final SharedPreferences b() {
        return this.f66410a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
