package y10;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes5.dex */
class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final EnumC1307a f88559d = EnumC1307a.STRING;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final EnumC1307a f88560e = EnumC1307a.NAME;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final EnumC1307a f88561f = EnumC1307a.LITERAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final EnumC1307a f88562g = EnumC1307a.REAL;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final EnumC1307a f88563h = EnumC1307a.INTEGER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final EnumC1307a f88564i = EnumC1307a.START_ARRAY;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final EnumC1307a f88565j = EnumC1307a.END_ARRAY;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final EnumC1307a f88566k = EnumC1307a.START_PROC;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final EnumC1307a f88567l = EnumC1307a.END_PROC;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final EnumC1307a f88568m = EnumC1307a.CHARSTRING;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final EnumC1307a f88569n = EnumC1307a.START_DICT;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final EnumC1307a f88570o = EnumC1307a.END_DICT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f88572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1307a f88573c;

    /* JADX INFO: renamed from: y10.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Token.java */
    enum EnumC1307a {
        NONE,
        STRING,
        NAME,
        LITERAL,
        REAL,
        INTEGER,
        START_ARRAY,
        END_ARRAY,
        START_PROC,
        END_PROC,
        START_DICT,
        END_DICT,
        CHARSTRING
    }

    a(String str, EnumC1307a enumC1307a) {
        this.f88571a = str;
        this.f88573c = enumC1307a;
    }

    public boolean a() {
        return this.f88571a.equals("true");
    }

    public float b() {
        return Float.parseFloat(this.f88571a);
    }

    public byte[] c() {
        return this.f88572b;
    }

    public EnumC1307a d() {
        return this.f88573c;
    }

    public String e() {
        return this.f88571a;
    }

    public int f() {
        return (int) Float.parseFloat(this.f88571a);
    }

    public String toString() {
        if (this.f88573c == f88568m) {
            return "Token[kind=CHARSTRING, data=" + this.f88572b.length + " bytes]";
        }
        return "Token[kind=" + this.f88573c + ", text=" + this.f88571a + "]";
    }

    a(char c11, EnumC1307a enumC1307a) {
        this.f88571a = Character.toString(c11);
        this.f88573c = enumC1307a;
    }

    a(byte[] bArr, EnumC1307a enumC1307a) {
        this.f88572b = bArr;
        this.f88573c = enumC1307a;
    }
}
