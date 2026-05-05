package kotlin.jvm.internal;

/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes5.dex */
public class o extends f implements n, g40.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45124a;

    public o(int i11, Object obj, Class cls, String str, String str2, int i12) {
        super(obj, cls, str, str2, (i12 & 1) == 1);
        this.f45124a = i11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g40.g getReflected() {
        return (g40.g) super.getReflected();
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return getName().equals(oVar.getName()) && getSignature().equals(oVar.getSignature()) && s.e(getBoundReceiver(), oVar.getBoundReceiver()) && s.e(getOwner(), oVar.getOwner());
        }
        if (obj instanceof g40.g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.n
    public int getArity() {
        return this.f45124a;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.jvm.internal.f, g40.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        g40.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
