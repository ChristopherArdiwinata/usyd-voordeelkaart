package pp;

import java.util.Arrays;
import java.util.Map;
import pp.i;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f61801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f61802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f61803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f61804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f61805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f61806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f61807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f61808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f61809j;

    /* JADX INFO: renamed from: pp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class C0960b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f61810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f61811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f61812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f61813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f61814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f61815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f61816g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f61817h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f61818i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f61819j;

        C0960b() {
        }

        @Override // pp.i.a
        public i d() {
            String str = "";
            if (this.f61810a == null) {
                str = " transportName";
            }
            if (this.f61812c == null) {
                str = str + " encodedPayload";
            }
            if (this.f61813d == null) {
                str = str + " eventMillis";
            }
            if (this.f61814e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f61815f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f61810a, this.f61811b, this.f61812c, this.f61813d.longValue(), this.f61814e.longValue(), this.f61815f, this.f61816g, this.f61817h, this.f61818i, this.f61819j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pp.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f61815f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // pp.i.a
        protected i.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f61815f = map;
            return this;
        }

        @Override // pp.i.a
        public i.a g(Integer num) {
            this.f61811b = num;
            return this;
        }

        @Override // pp.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f61812c = hVar;
            return this;
        }

        @Override // pp.i.a
        public i.a i(long j11) {
            this.f61813d = Long.valueOf(j11);
            return this;
        }

        @Override // pp.i.a
        public i.a j(byte[] bArr) {
            this.f61818i = bArr;
            return this;
        }

        @Override // pp.i.a
        public i.a k(byte[] bArr) {
            this.f61819j = bArr;
            return this;
        }

        @Override // pp.i.a
        public i.a l(Integer num) {
            this.f61816g = num;
            return this;
        }

        @Override // pp.i.a
        public i.a m(String str) {
            this.f61817h = str;
            return this;
        }

        @Override // pp.i.a
        public i.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f61810a = str;
            return this;
        }

        @Override // pp.i.a
        public i.a o(long j11) {
            this.f61814e = Long.valueOf(j11);
            return this;
        }
    }

    @Override // pp.i
    protected Map<String, String> c() {
        return this.f61805f;
    }

    @Override // pp.i
    public Integer d() {
        return this.f61801b;
    }

    @Override // pp.i
    public h e() {
        return this.f61802c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f61800a.equals(iVar.n()) && ((num = this.f61801b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f61802c.equals(iVar.e()) && this.f61803d == iVar.f() && this.f61804e == iVar.o() && this.f61805f.equals(iVar.c()) && ((num2 = this.f61806g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f61807h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z11 = iVar instanceof b;
                if (Arrays.equals(this.f61808i, z11 ? ((b) iVar).f61808i : iVar.g())) {
                    if (Arrays.equals(this.f61809j, z11 ? ((b) iVar).f61809j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // pp.i
    public long f() {
        return this.f61803d;
    }

    @Override // pp.i
    public byte[] g() {
        return this.f61808i;
    }

    @Override // pp.i
    public byte[] h() {
        return this.f61809j;
    }

    public int hashCode() {
        int iHashCode = (this.f61800a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f61801b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f61802c.hashCode()) * 1000003;
        long j11 = this.f61803d;
        int i11 = (iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f61804e;
        int iHashCode3 = (((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f61805f.hashCode()) * 1000003;
        Integer num2 = this.f61806g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f61807h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f61808i)) * 1000003) ^ Arrays.hashCode(this.f61809j);
    }

    @Override // pp.i
    public Integer l() {
        return this.f61806g;
    }

    @Override // pp.i
    public String m() {
        return this.f61807h;
    }

    @Override // pp.i
    public String n() {
        return this.f61800a;
    }

    @Override // pp.i
    public long o() {
        return this.f61804e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f61800a + ", code=" + this.f61801b + ", encodedPayload=" + this.f61802c + ", eventMillis=" + this.f61803d + ", uptimeMillis=" + this.f61804e + ", autoMetadata=" + this.f61805f + ", productId=" + this.f61806g + ", pseudonymousId=" + this.f61807h + ", experimentIdsClear=" + Arrays.toString(this.f61808i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f61809j) + "}";
    }

    private b(String str, Integer num, h hVar, long j11, long j12, Map<String, String> map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f61800a = str;
        this.f61801b = num;
        this.f61802c = hVar;
        this.f61803d = j11;
        this.f61804e = j12;
        this.f61805f = map;
        this.f61806g = num2;
        this.f61807h = str2;
        this.f61808i = bArr;
        this.f61809j = bArr2;
    }
}
