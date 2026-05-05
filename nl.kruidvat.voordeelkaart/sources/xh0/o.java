package xh0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f87514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87516d;

    protected static abstract class a<T extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f87517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f87518b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f87519c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f87520d = 0;

        protected a(int i11) {
            this.f87517a = i11;
        }

        protected abstract T e();

        protected T f(int i11) {
            this.f87520d = i11;
            return (T) e();
        }

        protected T g(int i11) {
            this.f87518b = i11;
            return (T) e();
        }

        protected T h(long j11) {
            this.f87519c = j11;
            return (T) e();
        }
    }

    protected o(a aVar) {
        this.f87513a = aVar.f87518b;
        this.f87514b = aVar.f87519c;
        this.f87515c = aVar.f87517a;
        this.f87516d = aVar.f87520d;
    }

    public final int a() {
        return this.f87516d;
    }

    protected final int b() {
        return this.f87513a;
    }

    protected final long c() {
        return this.f87514b;
    }

    protected byte[] d() {
        byte[] bArr = new byte[32];
        ti0.g.c(this.f87513a, bArr, 0);
        ti0.g.h(this.f87514b, bArr, 4);
        ti0.g.c(this.f87515c, bArr, 12);
        ti0.g.c(this.f87516d, bArr, 28);
        return bArr;
    }
}
