package q6;

/* JADX INFO: compiled from: CustomVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f62525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f62528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f62529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f62530f;

    public a(a aVar) {
        this.f62527c = Integer.MIN_VALUE;
        this.f62528d = Float.NaN;
        this.f62529e = null;
        this.f62525a = aVar.f62525a;
        this.f62526b = aVar.f62526b;
        this.f62527c = aVar.f62527c;
        this.f62528d = aVar.f62528d;
        this.f62529e = aVar.f62529e;
        this.f62530f = aVar.f62530f;
    }

    public static String a(int i11) {
        return "#" + ("00000000" + Integer.toHexString(i11)).substring(r2.length() - 8);
    }

    public a b() {
        return new a(this);
    }

    public boolean c() {
        return this.f62530f;
    }

    public float d() {
        return this.f62528d;
    }

    public int e() {
        return this.f62527c;
    }

    public String f() {
        return this.f62525a;
    }

    public String g() {
        return this.f62529e;
    }

    public int h() {
        return this.f62526b;
    }

    public void i(float f11) {
        this.f62528d = f11;
    }

    public void j(int i11) {
        this.f62527c = i11;
    }

    public String toString() {
        String str = this.f62525a + ':';
        switch (this.f62526b) {
            case EDITION_LEGACY_VALUE:
                return str + this.f62527c;
            case 901:
                return str + this.f62528d;
            case 902:
                return str + a(this.f62527c);
            case 903:
                return str + this.f62529e;
            case 904:
                return str + Boolean.valueOf(this.f62530f);
            case 905:
                return str + this.f62528d;
            default:
                return str + "????";
        }
    }

    public a(String str, int i11, int i12) {
        this.f62527c = Integer.MIN_VALUE;
        this.f62528d = Float.NaN;
        this.f62529e = null;
        this.f62525a = str;
        this.f62526b = i11;
        if (i11 == 901) {
            this.f62528d = i12;
        } else {
            this.f62527c = i12;
        }
    }

    public a(String str, int i11, float f11) {
        this.f62527c = Integer.MIN_VALUE;
        this.f62529e = null;
        this.f62525a = str;
        this.f62526b = i11;
        this.f62528d = f11;
    }
}
