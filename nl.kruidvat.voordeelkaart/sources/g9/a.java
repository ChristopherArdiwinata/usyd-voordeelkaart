package g9;

import androidx.view.d1;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lg9/a;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "handle", "<init>", "(Landroidx/lifecycle/s0;)V", "Ll30/j0;", "s", "()V", "", "b", "Ljava/lang/String;", "IdKey", "c", "t", "()Ljava/lang/String;", "id", "Lh9/c;", "Lk4/g;", "d", "Lh9/c;", "u", "()Lh9/c;", "v", "(Lh9/c;)V", "saveableStateHolderRef", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String IdKey = "SaveableStateHolder_BackStackEntryKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public h9.c<k4.g> saveableStateHolderRef;

    public a(androidx.view.s0 s0Var) {
        String strD = (String) s0Var.a("SaveableStateHolder_BackStackEntryKey");
        if (strD == null) {
            strD = h9.b.d();
            s0Var.c("SaveableStateHolder_BackStackEntryKey", strD);
        }
        this.id = strD;
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        k4.g gVarB = u().b();
        if (gVarB != null) {
            gVarB.c(this.id);
        }
        u().a();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final h9.c<k4.g> u() {
        h9.c<k4.g> cVar = this.saveableStateHolderRef;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.s.y("saveableStateHolderRef");
        return null;
    }

    public final void v(h9.c<k4.g> cVar) {
        this.saveableStateHolderRef = cVar;
    }
}
