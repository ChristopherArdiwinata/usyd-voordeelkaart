package c30;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;

/* JADX INFO: compiled from: InternalChannelz.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f12259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f12261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f12262e;

    /* JADX INFO: compiled from: InternalChannelz.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f12263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f12264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f12265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e0 f12266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e0 f12267e;

        public y a() {
            ct.o.o(this.f12263a, OTUXParamsKeys.OT_UX_DESCRIPTION);
            ct.o.o(this.f12264b, "severity");
            ct.o.o(this.f12265c, "timestampNanos");
            ct.o.u(this.f12266d == null || this.f12267e == null, "at least one of channelRef and subchannelRef must be null");
            return new y(this.f12263a, this.f12264b, this.f12265c.longValue(), this.f12266d, this.f12267e);
        }

        public a b(String str) {
            this.f12263a = str;
            return this;
        }

        public a c(b bVar) {
            this.f12264b = bVar;
            return this;
        }

        public a d(e0 e0Var) {
            this.f12267e = e0Var;
            return this;
        }

        public a e(long j11) {
            this.f12265c = Long.valueOf(j11);
            return this;
        }
    }

    /* JADX INFO: compiled from: InternalChannelz.java */
    public enum b {
        CT_UNKNOWN,
        CT_INFO,
        CT_WARNING,
        CT_ERROR
    }

    public boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (ct.k.a(this.f12258a, yVar.f12258a) && ct.k.a(this.f12259b, yVar.f12259b) && this.f12260c == yVar.f12260c && ct.k.a(this.f12261d, yVar.f12261d) && ct.k.a(this.f12262e, yVar.f12262e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ct.k.b(this.f12258a, this.f12259b, Long.valueOf(this.f12260c), this.f12261d, this.f12262e);
    }

    public String toString() {
        return ct.i.c(this).d(OTUXParamsKeys.OT_UX_DESCRIPTION, this.f12258a).d("severity", this.f12259b).c("timestampNanos", this.f12260c).d("channelRef", this.f12261d).d("subchannelRef", this.f12262e).toString();
    }

    private y(String str, b bVar, long j11, e0 e0Var, e0 e0Var2) {
        this.f12258a = str;
        this.f12259b = (b) ct.o.o(bVar, "severity");
        this.f12260c = j11;
        this.f12261d = e0Var;
        this.f12262e = e0Var2;
    }
}
