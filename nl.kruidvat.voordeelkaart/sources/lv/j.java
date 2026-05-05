package lv;

/* JADX INFO: compiled from: User.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f48859b = new j(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48860a;

    public j(String str) {
        this.f48860a = str;
    }

    public String a() {
        return this.f48860a;
    }

    public boolean b() {
        return this.f48860a != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            String str = this.f48860a;
            String str2 = ((j) obj).f48860a;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f48860a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "User(uid:" + this.f48860a + ")";
    }
}
