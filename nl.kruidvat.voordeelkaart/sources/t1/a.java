package t1;

import t1.e;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f70318d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f70319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f70321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f70322d;

        b() {
        }

        @Override // t1.e.a
        public e a() {
            String str = "";
            if (this.f70319a == null) {
                str = " glVersion";
            }
            if (this.f70320b == null) {
                str = str + " eglVersion";
            }
            if (this.f70321c == null) {
                str = str + " glExtensions";
            }
            if (this.f70322d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f70319a, this.f70320b, this.f70321c, this.f70322d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // t1.e.a
        public e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f70322d = str;
            return this;
        }

        @Override // t1.e.a
        public e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f70320b = str;
            return this;
        }

        @Override // t1.e.a
        public e.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f70321c = str;
            return this;
        }

        @Override // t1.e.a
        public e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f70319a = str;
            return this;
        }
    }

    @Override // t1.e
    public String b() {
        return this.f70318d;
    }

    @Override // t1.e
    public String c() {
        return this.f70316b;
    }

    @Override // t1.e
    public String d() {
        return this.f70317c;
    }

    @Override // t1.e
    public String e() {
        return this.f70315a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f70315a.equals(eVar.e()) && this.f70316b.equals(eVar.c()) && this.f70317c.equals(eVar.d()) && this.f70318d.equals(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f70315a.hashCode() ^ 1000003) * 1000003) ^ this.f70316b.hashCode()) * 1000003) ^ this.f70317c.hashCode()) * 1000003) ^ this.f70318d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f70315a + ", eglVersion=" + this.f70316b + ", glExtensions=" + this.f70317c + ", eglExtensions=" + this.f70318d + "}";
    }

    private a(String str, String str2, String str3, String str4) {
        this.f70315a = str;
        this.f70316b = str2;
        this.f70317c = str3;
        this.f70318d = str4;
    }
}
