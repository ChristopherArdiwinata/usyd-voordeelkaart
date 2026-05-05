package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40743b;

    public /* synthetic */ m(int i11, int i12) {
        this.f40742a = i12;
        this.f40743b = i11;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        switch (this.f40742a) {
            case 0:
                int iH = temporal.h(a.DAY_OF_WEEK);
                int i11 = this.f40743b;
                if (iH == i11) {
                    return temporal;
                }
                return temporal.b(iH - i11 >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int iH2 = temporal.h(a.DAY_OF_WEEK);
                int i12 = this.f40743b;
                if (iH2 == i12) {
                    return temporal;
                }
                return temporal.c(i12 - iH2 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}
