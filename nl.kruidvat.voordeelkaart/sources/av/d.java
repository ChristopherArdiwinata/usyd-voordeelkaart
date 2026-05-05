package av;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f9269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f9273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f9274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9275h;

    /* JADX INFO: compiled from: Settings.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f9276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f9278c;

        public a(boolean z11, boolean z12, boolean z13) {
            this.f9276a = z11;
            this.f9277b = z12;
            this.f9278c = z13;
        }
    }

    /* JADX INFO: compiled from: Settings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9280b;

        public b(int i11, int i12) {
            this.f9279a = i11;
            this.f9280b = i12;
        }
    }

    public d(long j11, b bVar, a aVar, int i11, int i12, double d11, double d12, int i13) {
        this.f9270c = j11;
        this.f9268a = bVar;
        this.f9269b = aVar;
        this.f9271d = i11;
        this.f9272e = i12;
        this.f9273f = d11;
        this.f9274g = d12;
        this.f9275h = i13;
    }

    public boolean a(long j11) {
        return this.f9270c < j11;
    }
}
