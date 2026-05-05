package qx;

import androidx.annotation.NonNull;
import ar.y;
import ar.z;
import java.util.EnumMap;
import java.util.Map;
import kq.p;
import rx.l;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f63836d = new EnumMap(sx.a.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final Map f63837e = new EnumMap(sx.a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final sx.a f63839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f63840c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p.a(this.f63838a, bVar.f63838a) && p.a(this.f63839b, bVar.f63839b) && p.a(this.f63840c, bVar.f63840c);
    }

    public int hashCode() {
        return p.b(this.f63838a, this.f63839b, this.f63840c);
    }

    @NonNull
    public String toString() {
        y yVarA = z.a("RemoteModel");
        yVarA.a("modelName", this.f63838a);
        yVarA.a("baseModel", this.f63839b);
        yVarA.a("modelType", this.f63840c);
        return yVarA.toString();
    }
}
