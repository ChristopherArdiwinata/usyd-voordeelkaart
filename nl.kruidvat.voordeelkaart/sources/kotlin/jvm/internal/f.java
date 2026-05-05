package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements g40.c, Serializable {
    public static final Object NO_RECEIVER = a.f45111a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient g40.c reflected;
    private final String signature;

    /* JADX INFO: compiled from: CallableReference.java */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f45111a = new a();

        private a() {
        }
    }

    public f() {
        this(NO_RECEIVER);
    }

    @Override // g40.c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // g40.c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public g40.c compute() {
        g40.c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        g40.c cVarComputeReflected = computeReflected();
        this.reflected = cVarComputeReflected;
        return cVarComputeReflected;
    }

    protected abstract g40.c computeReflected();

    @Override // g40.b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // g40.c
    public String getName() {
        return this.name;
    }

    public g40.f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? o0.d(cls) : o0.c(cls);
    }

    @Override // g40.c
    public List<g40.k> getParameters() {
        return getReflected().getParameters();
    }

    protected g40.c getReflected() {
        g40.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute;
        }
        throw new y30.c();
    }

    @Override // g40.c
    public g40.p getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // g40.c
    public List<g40.q> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // g40.c
    public g40.t getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // g40.c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // g40.c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // g40.c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // g40.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected f(Object obj) {
        this(obj, null, null, null, false);
    }

    protected f(Object obj, Class cls, String str, String str2, boolean z11) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z11;
    }
}
