package om;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f58285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f58286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f58287c;

    public h(String str, float f11, float f12) {
        this.f58285a = str;
        this.f58287c = f12;
        this.f58286b = f11;
    }

    public boolean a(String str) {
        if (this.f58285a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f58285a.endsWith("\r")) {
            String str2 = this.f58285a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
