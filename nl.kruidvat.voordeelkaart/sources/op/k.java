package op;

import java.util.List;
import op.u;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes4.dex */
final class k extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f58460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f58462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f58463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f58464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t> f58465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f58466g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f58467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f58468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f58469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f58470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f58471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<t> f58472f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private x f58473g;

        b() {
        }

        @Override // op.u.a
        public u a() {
            String str = "";
            if (this.f58467a == null) {
                str = " requestTimeMs";
            }
            if (this.f58468b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new k(this.f58467a.longValue(), this.f58468b.longValue(), this.f58469c, this.f58470d, this.f58471e, this.f58472f, this.f58473g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // op.u.a
        public u.a b(o oVar) {
            this.f58469c = oVar;
            return this;
        }

        @Override // op.u.a
        public u.a c(List<t> list) {
            this.f58472f = list;
            return this;
        }

        @Override // op.u.a
        u.a d(Integer num) {
            this.f58470d = num;
            return this;
        }

        @Override // op.u.a
        u.a e(String str) {
            this.f58471e = str;
            return this;
        }

        @Override // op.u.a
        public u.a f(x xVar) {
            this.f58473g = xVar;
            return this;
        }

        @Override // op.u.a
        public u.a g(long j11) {
            this.f58467a = Long.valueOf(j11);
            return this;
        }

        @Override // op.u.a
        public u.a h(long j11) {
            this.f58468b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // op.u
    public o b() {
        return this.f58462c;
    }

    @Override // op.u
    public List<t> c() {
        return this.f58465f;
    }

    @Override // op.u
    public Integer d() {
        return this.f58463d;
    }

    @Override // op.u
    public String e() {
        return this.f58464e;
    }

    public boolean equals(Object obj) {
        o oVar;
        Integer num;
        String str;
        List<t> list;
        x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f58460a == uVar.g() && this.f58461b == uVar.h() && ((oVar = this.f58462c) != null ? oVar.equals(uVar.b()) : uVar.b() == null) && ((num = this.f58463d) != null ? num.equals(uVar.d()) : uVar.d() == null) && ((str = this.f58464e) != null ? str.equals(uVar.e()) : uVar.e() == null) && ((list = this.f58465f) != null ? list.equals(uVar.c()) : uVar.c() == null) && ((xVar = this.f58466g) != null ? xVar.equals(uVar.f()) : uVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // op.u
    public x f() {
        return this.f58466g;
    }

    @Override // op.u
    public long g() {
        return this.f58460a;
    }

    @Override // op.u
    public long h() {
        return this.f58461b;
    }

    public int hashCode() {
        long j11 = this.f58460a;
        long j12 = this.f58461b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f58462c;
        int iHashCode = (i11 ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        Integer num = this.f58463d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f58464e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<t> list = this.f58465f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        x xVar = this.f58466g;
        return iHashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f58460a + ", requestUptimeMs=" + this.f58461b + ", clientInfo=" + this.f58462c + ", logSource=" + this.f58463d + ", logSourceName=" + this.f58464e + ", logEvents=" + this.f58465f + ", qosTier=" + this.f58466g + "}";
    }

    private k(long j11, long j12, o oVar, Integer num, String str, List<t> list, x xVar) {
        this.f58460a = j11;
        this.f58461b = j12;
        this.f58462c = oVar;
        this.f58463d = num;
        this.f58464e = str;
        this.f58465f = list;
        this.f58466g = xVar;
    }
}
