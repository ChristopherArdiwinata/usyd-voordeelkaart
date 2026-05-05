package bv;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f11415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f11416c;

    public a(int i11, d... dVarArr) {
        this.f11414a = i11;
        this.f11415b = dVarArr;
        this.f11416c = new b(i11);
    }

    @Override // bv.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f11414a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f11415b) {
            if (stackTraceElementArrA.length <= this.f11414a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f11414a ? this.f11416c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
