package s;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f66713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f66714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f66715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f66717e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f66718f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f66719g = new f();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<n.c> f66720h = new ArrayList<>();

    @NonNull
    public ArrayList<n.c> a() {
        return this.f66720h;
    }

    public String toString() {
        return "OTConsentPreferencesUIProperty{show='" + this.f66713a + "', backgroundColor='" + ((String) null) + "', titleTextProperty=" + this.f66717e.toString() + ", descriptionTextProperty=" + this.f66718f.toString() + ", showOTLogo=" + this.f66716d + ", saveChoicesButtonProperty=" + this.f66719g.toString() + ", otConsentPreferencesPurposeModelHashSet=" + this.f66720h + '}';
    }
}
