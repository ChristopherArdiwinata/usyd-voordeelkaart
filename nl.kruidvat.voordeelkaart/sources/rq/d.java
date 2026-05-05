package rq;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f66210b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f66211a = null;

    @NonNull
    public static c a(@NonNull Context context) {
        return f66210b.b(context);
    }

    @NonNull
    public final synchronized c b(@NonNull Context context) {
        try {
            if (this.f66211a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f66211a = new c(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f66211a;
    }
}
