package kq;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f45444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45445b;

    public t(@NonNull Context context) {
        q.l(context);
        Resources resources = context.getResources();
        this.f45444a = resources;
        this.f45445b = resources.getResourcePackageName(hq.e.f35641a);
    }

    public String a(@NonNull String str) {
        String str2 = this.f45445b;
        Resources resources = this.f45444a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
